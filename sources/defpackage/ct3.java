package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;
public final class ct3 implements ov7 {
    public final int a;
    public final File b;
    public bb7 c;
    public final at3 d;
    public final bt3 e;
    public final zs3 f;

    public ct3(int i, gib gibVar, File file, at3 at3Var, bt3 bt3Var, zs3 zs3Var) {
        this.a = i;
        this.b = file;
        this.d = at3Var;
        this.e = bt3Var;
        this.f = zs3Var;
        if (this.c != null) {
            return;
        }
        sv7.f(i).a(this, sv7.c2);
        sv7.f(i).a(this, sv7.d2);
        sv7.f(i).a(this, sv7.e2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new bb7(i, tL_message, null, false, false);
        gibVar.s(new bi3(this, (byte) 5));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        sv7.f(i).n(this, sv7.c2);
        sv7.f(i).n(this, sv7.d2);
        sv7.f(i).n(this, sv7.e2);
        if (z) {
            MediaController.y().c(this.c);
        }
        this.c = null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.c2) {
            bb7 bb7Var = (bb7) objArr[0];
        } else if (i == sv7.d2) {
            if (((bb7) objArr[0]) == this.c) {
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
        } else if (i == sv7.e2 && ((bb7) objArr[0]) == this.c) {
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
