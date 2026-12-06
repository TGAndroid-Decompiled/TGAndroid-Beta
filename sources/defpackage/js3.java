package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;
public final class js3 implements ut7 {
    public final int a;
    public final File b;
    public k97 c;
    public final hs3 d;
    public final is3 e;
    public final gs3 f;

    public js3(int i, ufb ufbVar, File file, hs3 hs3Var, is3 is3Var, gs3 gs3Var) {
        this.a = i;
        this.b = file;
        this.d = hs3Var;
        this.e = is3Var;
        this.f = gs3Var;
        if (this.c != null) {
            return;
        }
        yt7.f(i).a(this, yt7.c2);
        yt7.f(i).a(this, yt7.d2);
        yt7.f(i).a(this, yt7.e2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new k97(i, tL_message, null, false, false);
        ufbVar.s(new cm3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        yt7.f(i).n(this, yt7.c2);
        yt7.f(i).n(this, yt7.d2);
        yt7.f(i).n(this, yt7.e2);
        if (z) {
            MediaController.z().d(this.c);
        }
        this.c = null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.c2) {
            k97 k97Var = (k97) objArr[0];
        } else if (i == yt7.d2) {
            if (((k97) objArr[0]) == this.c) {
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
        } else if (i == yt7.e2 && ((k97) objArr[0]) == this.c) {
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
