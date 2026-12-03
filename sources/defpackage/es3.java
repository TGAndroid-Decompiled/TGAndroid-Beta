package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;
public final class es3 implements as7 {
    public final int a;
    public final File b;
    public u87 c;
    public final cs3 d;
    public final ds3 e;
    public final bs3 f;

    public es3(int i, wdb wdbVar, File file, cs3 cs3Var, ds3 ds3Var, bs3 bs3Var) {
        this.a = i;
        this.b = file;
        this.d = cs3Var;
        this.e = ds3Var;
        this.f = bs3Var;
        if (this.c != null) {
            return;
        }
        es7.f(i).a(this, es7.a2);
        es7.f(i).a(this, es7.b2);
        es7.f(i).a(this, es7.c2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new u87(i, tL_message, null, false, false);
        wdbVar.s(new xl3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        es7.f(i).n(this, es7.a2);
        es7.f(i).n(this, es7.b2);
        es7.f(i).n(this, es7.c2);
        if (z) {
            MediaController.z().d(this.c);
        }
        this.c = null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.a2) {
            u87 u87Var = (u87) objArr[0];
        } else if (i == es7.b2) {
            if (((u87) objArr[0]) == this.c) {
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
        } else if (i == es7.c2 && ((u87) objArr[0]) == this.c) {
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
