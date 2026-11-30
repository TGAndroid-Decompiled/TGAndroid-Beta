package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;
public final class mq3 implements ap7 {
    public final int a;
    public final File b;
    public y57 c;
    public final kq3 d;
    public final lq3 e;
    public final jq3 f;

    public mq3(int i, rab rabVar, File file, kq3 kq3Var, lq3 lq3Var, jq3 jq3Var) {
        this.a = i;
        this.b = file;
        this.d = kq3Var;
        this.e = lq3Var;
        this.f = jq3Var;
        if (this.c != null) {
            return;
        }
        ep7.f(i).a(this, ep7.a2);
        ep7.f(i).a(this, ep7.b2);
        ep7.f(i).a(this, ep7.c2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new y57(i, tL_message, null, false, false);
        rabVar.s(new ik3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        ep7.f(i).n(this, ep7.a2);
        ep7.f(i).n(this, ep7.b2);
        ep7.f(i).n(this, ep7.c2);
        if (z) {
            MediaController.z().d(this.c);
        }
        this.c = null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.a2) {
            y57 y57Var = (y57) objArr[0];
        } else if (i == ep7.b2) {
            if (((y57) objArr[0]) == this.c) {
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
        } else if (i == ep7.c2 && ((y57) objArr[0]) == this.c) {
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
