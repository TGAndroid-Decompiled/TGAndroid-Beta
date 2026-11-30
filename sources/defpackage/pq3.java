package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;
public final class pq3 implements hq7 {
    public final int a;
    public final File b;
    public a77 c;
    public final nq3 d;
    public final oq3 e;
    public final mq3 f;

    public pq3(int i, zbb zbbVar, File file, nq3 nq3Var, oq3 oq3Var, mq3 mq3Var) {
        this.a = i;
        this.b = file;
        this.d = nq3Var;
        this.e = oq3Var;
        this.f = mq3Var;
        if (this.c != null) {
            return;
        }
        lq7.f(i).a(this, lq7.a2);
        lq7.f(i).a(this, lq7.b2);
        lq7.f(i).a(this, lq7.c2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new a77(i, tL_message, null, false, false);
        zbbVar.s(new lk3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        lq7.f(i).n(this, lq7.a2);
        lq7.f(i).n(this, lq7.b2);
        lq7.f(i).n(this, lq7.c2);
        if (z) {
            MediaController.z().d(this.c);
        }
        this.c = null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.a2) {
            a77 a77Var = (a77) objArr[0];
        } else if (i == lq7.b2) {
            if (((a77) objArr[0]) == this.c) {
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
        } else if (i == lq7.c2 && ((a77) objArr[0]) == this.c) {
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
