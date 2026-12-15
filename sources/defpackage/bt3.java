package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;
public final class bt3 implements nv7 {
    public final int a;
    public final File b;
    public ab7 c;
    public final zs3 d;
    public final at3 e;
    public final ys3 f;

    public bt3(int i, dib dibVar, File file, zs3 zs3Var, at3 at3Var, ys3 ys3Var) {
        this.a = i;
        this.b = file;
        this.d = zs3Var;
        this.e = at3Var;
        this.f = ys3Var;
        if (this.c != null) {
            return;
        }
        rv7.f(i).a(this, rv7.c2);
        rv7.f(i).a(this, rv7.d2);
        rv7.f(i).a(this, rv7.e2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new ab7(i, tL_message, null, false, false);
        dibVar.s(new bi3(this, (byte) 5));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        rv7.f(i).n(this, rv7.c2);
        rv7.f(i).n(this, rv7.d2);
        rv7.f(i).n(this, rv7.e2);
        if (z) {
            MediaController.y().c(this.c);
        }
        this.c = null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.c2) {
            ab7 ab7Var = (ab7) objArr[0];
        } else if (i == rv7.d2) {
            if (((ab7) objArr[0]) == this.c) {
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
        } else if (i == rv7.e2 && ((ab7) objArr[0]) == this.c) {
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
