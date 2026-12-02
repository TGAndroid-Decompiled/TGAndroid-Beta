package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;
public final class ds3 implements as7 {
    public final int a;
    public final File b;
    public t87 c;
    public final bs3 d;
    public final cs3 e;
    public final as3 f;

    public ds3(int i, wdb wdbVar, File file, bs3 bs3Var, cs3 cs3Var, as3 as3Var) {
        this.a = i;
        this.b = file;
        this.d = bs3Var;
        this.e = cs3Var;
        this.f = as3Var;
        if (this.c != null) {
            return;
        }
        es7.f(i).a(this, es7.a2);
        es7.f(i).a(this, es7.b2);
        es7.f(i).a(this, es7.c2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new t87(i, tL_message, null, false, false);
        wdbVar.s(new wl3(this, (byte) 4));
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
            MediaController.y().d(this.c);
        }
        this.c = null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.a2) {
            t87 t87Var = (t87) objArr[0];
        } else if (i == es7.b2) {
            if (((t87) objArr[0]) == this.c) {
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
        } else if (i == es7.c2 && ((t87) objArr[0]) == this.c) {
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
