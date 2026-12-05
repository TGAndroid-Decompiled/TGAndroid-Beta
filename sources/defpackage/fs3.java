package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;
public final class fs3 implements nt7 {
    public final int a;
    public final File b;
    public e97 c;
    public final ds3 d;
    public final es3 e;
    public final cs3 f;

    public fs3(int i, lfb lfbVar, File file, ds3 ds3Var, es3 es3Var, cs3 cs3Var) {
        this.a = i;
        this.b = file;
        this.d = ds3Var;
        this.e = es3Var;
        this.f = cs3Var;
        if (this.c != null) {
            return;
        }
        rt7.f(i).a(this, rt7.c2);
        rt7.f(i).a(this, rt7.d2);
        rt7.f(i).a(this, rt7.e2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new e97(i, tL_message, null, false, false);
        lfbVar.s(new wl3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        rt7.f(i).n(this, rt7.c2);
        rt7.f(i).n(this, rt7.d2);
        rt7.f(i).n(this, rt7.e2);
        if (z) {
            MediaController.z().d(this.c);
        }
        this.c = null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.c2) {
            e97 e97Var = (e97) objArr[0];
        } else if (i == rt7.d2) {
            if (((e97) objArr[0]) == this.c) {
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
        } else if (i == rt7.e2 && ((e97) objArr[0]) == this.c) {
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
