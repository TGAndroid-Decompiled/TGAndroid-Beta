package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;
public final class tw3 implements a38 {
    public final int a;
    public final File b;
    public vh7 c;
    public final rw3 d;
    public final sw3 e;
    public final qw3 f;

    public tw3(int i, urb urbVar, File file, rw3 rw3Var, sw3 sw3Var, qw3 qw3Var) {
        this.a = i;
        this.b = file;
        this.d = rw3Var;
        this.e = sw3Var;
        this.f = qw3Var;
        if (this.c != null) {
            return;
        }
        e38.f(i).a(this, e38.c2);
        e38.f(i).a(this, e38.d2);
        e38.f(i).a(this, e38.e2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new vh7(i, tL_message, null, false, false);
        urbVar.s(new eq3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        e38.f(i).n(this, e38.c2);
        e38.f(i).n(this, e38.d2);
        e38.f(i).n(this, e38.e2);
        if (z) {
            MediaController.x().c(this.c);
        }
        this.c = null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.c2) {
            vh7 vh7Var = (vh7) objArr[0];
        } else if (i == e38.d2) {
            if (((vh7) objArr[0]) == this.c) {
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
        } else if (i == e38.e2 && ((vh7) objArr[0]) == this.c) {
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
