package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;
public final class sv3 implements r18 {
    public final int a;
    public final File b;
    public ug7 c;
    public final qv3 d;
    public final rv3 e;
    public final pv3 f;

    public sv3(int i, aqb aqbVar, File file, qv3 qv3Var, rv3 rv3Var, pv3 pv3Var) {
        this.a = i;
        this.b = file;
        this.d = qv3Var;
        this.e = rv3Var;
        this.f = pv3Var;
        if (this.c != null) {
            return;
        }
        v18.f(i).a(this, v18.c2);
        v18.f(i).a(this, v18.d2);
        v18.f(i).a(this, v18.e2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new ug7(i, tL_message, null, false, false);
        aqbVar.s(new gp3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        v18.f(i).n(this, v18.c2);
        v18.f(i).n(this, v18.d2);
        v18.f(i).n(this, v18.e2);
        if (z) {
            MediaController.x().c(this.c);
        }
        this.c = null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.c2) {
            ug7 ug7Var = (ug7) objArr[0];
        } else if (i == v18.d2) {
            if (((ug7) objArr[0]) == this.c) {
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
        } else if (i == v18.e2 && ((ug7) objArr[0]) == this.c) {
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
