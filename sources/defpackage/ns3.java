package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;
public final class ns3 implements zu7 {
    public final int a;
    public final File b;
    public pa7 c;
    public final ls3 d;
    public final ms3 e;
    public final ks3 f;

    public ns3(int i, pgb pgbVar, File file, ls3 ls3Var, ms3 ms3Var, ks3 ks3Var) {
        this.a = i;
        this.b = file;
        this.d = ls3Var;
        this.e = ms3Var;
        this.f = ks3Var;
        if (this.c != null) {
            return;
        }
        dv7.f(i).a(this, dv7.c2);
        dv7.f(i).a(this, dv7.d2);
        dv7.f(i).a(this, dv7.e2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new pa7(i, tL_message, null, false, false);
        pgbVar.s(new gm3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        dv7.f(i).n(this, dv7.c2);
        dv7.f(i).n(this, dv7.d2);
        dv7.f(i).n(this, dv7.e2);
        if (z) {
            MediaController.z().d(this.c);
        }
        this.c = null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.c2) {
            pa7 pa7Var = (pa7) objArr[0];
        } else if (i == dv7.d2) {
            if (((pa7) objArr[0]) == this.c) {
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
        } else if (i == dv7.e2 && ((pa7) objArr[0]) == this.c) {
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
