package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;
public final class jr3 implements kp7 {
    public final int a;
    public final File b;
    public s67 c;
    public final hr3 d;
    public final ir3 e;
    public final gr3 f;

    public jr3(int i, zab zabVar, File file, hr3 hr3Var, ir3 ir3Var, gr3 gr3Var) {
        this.a = i;
        this.b = file;
        this.d = hr3Var;
        this.e = ir3Var;
        this.f = gr3Var;
        if (this.c != null) {
            return;
        }
        op7.f(i).a(this, op7.a2);
        op7.f(i).a(this, op7.b2);
        op7.f(i).a(this, op7.c2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new s67(i, tL_message, null, false, false);
        zabVar.s(new gl3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        op7.f(i).n(this, op7.a2);
        op7.f(i).n(this, op7.b2);
        op7.f(i).n(this, op7.c2);
        if (z) {
            MediaController.z().d(this.c);
        }
        this.c = null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.a2) {
            s67 s67Var = (s67) objArr[0];
        } else if (i == op7.b2) {
            if (((s67) objArr[0]) == this.c) {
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
        } else if (i == op7.c2 && ((s67) objArr[0]) == this.c) {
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
