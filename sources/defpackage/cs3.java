package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
public final class cs3 implements ss7 {
    public final int a;
    public final File b;
    public z77 c;
    public final as3 d;
    public final bs3 e;
    public final zr3 f;

    public cs3(int i, bbb bbbVar, File file, as3 as3Var, bs3 bs3Var, zr3 zr3Var) {
        this.a = i;
        this.b = file;
        this.d = as3Var;
        this.e = bs3Var;
        this.f = zr3Var;
        if (this.c != null) {
            return;
        }
        ws7.f(i).a(this, ws7.c2);
        ws7.f(i).a(this, ws7.d2);
        ws7.f(i).a(this, ws7.e2);
        fac facVar = new fac();
        facVar.id = 1;
        facVar.attachPath = file.getAbsolutePath();
        this.c = new z77(i, facVar, null, false, false);
        bbbVar.s(new ol3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        ws7.f(i).n(this, ws7.c2);
        ws7.f(i).n(this, ws7.d2);
        ws7.f(i).n(this, ws7.e2);
        if (z) {
            MediaController.x().c(this.c);
        }
        this.c = null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.c2) {
            z77 z77Var = (z77) objArr[0];
        } else if (i == ws7.d2) {
            if (((z77) objArr[0]) == this.c) {
                String str = (String) objArr[1];
                ((Long) objArr[2]).getClass();
                long longValue = ((Long) objArr[3]).longValue();
                Float f = (Float) objArr[4];
                f.getClass();
                this.e.a(f);
                if (longValue > 0) {
                    this.d.run();
                    VideoEncodingService videoEncodingService = VideoEncodingService.e;
                    if (videoEncodingService != null) {
                        videoEncodingService.stopSelf();
                    }
                    a(false);
                }
            }
        } else if (i == ws7.e2 && ((z77) objArr[0]) == this.c) {
            a(false);
            try {
                File file = this.b;
                if (file != null) {
                    file.delete();
                }
            } catch (Exception unused) {
            }
            this.f.run();
        }
    }
}
