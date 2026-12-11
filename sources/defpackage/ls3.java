package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;
public final class ls3 implements nu7 {
    public final int a;
    public final File b;
    public ca7 c;
    public final js3 d;
    public final ks3 e;
    public final is3 f;

    public ls3(int i, kgb kgbVar, File file, js3 js3Var, ks3 ks3Var, is3 is3Var) {
        this.a = i;
        this.b = file;
        this.d = js3Var;
        this.e = ks3Var;
        this.f = is3Var;
        if (this.c != null) {
            return;
        }
        ru7.f(i).a(this, ru7.c2);
        ru7.f(i).a(this, ru7.d2);
        ru7.f(i).a(this, ru7.e2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new ca7(i, tL_message, null, false, false);
        kgbVar.s(new fm3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        ru7.f(i).n(this, ru7.c2);
        ru7.f(i).n(this, ru7.d2);
        ru7.f(i).n(this, ru7.e2);
        if (z) {
            MediaController.y().c(this.c);
        }
        this.c = null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.c2) {
            ca7 ca7Var = (ca7) objArr[0];
        } else if (i == ru7.d2) {
            if (((ca7) objArr[0]) == this.c) {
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
        } else if (i == ru7.e2 && ((ca7) objArr[0]) == this.c) {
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
