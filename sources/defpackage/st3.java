package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;
public final class st3 implements ax7 {
    public final int a;
    public final File b;
    public dc7 c;
    public final qt3 d;
    public final rt3 e;
    public final pt3 f;

    public st3(int i, fib fibVar, File file, qt3 qt3Var, rt3 rt3Var, pt3 pt3Var) {
        this.a = i;
        this.b = file;
        this.d = qt3Var;
        this.e = rt3Var;
        this.f = pt3Var;
        if (this.c != null) {
            return;
        }
        ex7.f(i).a(this, ex7.c2);
        ex7.f(i).a(this, ex7.d2);
        ex7.f(i).a(this, ex7.e2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new dc7(i, tL_message, null, false, false);
        fibVar.s(new fn3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        ex7.f(i).n(this, ex7.c2);
        ex7.f(i).n(this, ex7.d2);
        ex7.f(i).n(this, ex7.e2);
        if (z) {
            MediaController.x().c(this.c);
        }
        this.c = null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.c2) {
            dc7 dc7Var = (dc7) objArr[0];
        } else if (i == ex7.d2) {
            if (((dc7) objArr[0]) == this.c) {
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
        } else if (i == ex7.e2 && ((dc7) objArr[0]) == this.c) {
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
