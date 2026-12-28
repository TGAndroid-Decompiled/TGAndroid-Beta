package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class qn1 implements Runnable {
    public final byte a;
    public final yv1 b;
    public final xa7 c;

    public qn1(yv1 yv1Var, xa7 xa7Var, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = xa7Var;
    }

    @Override
    public final void run() {
        j2d j2dVar;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        byte b = this.a;
        yv1 yv1Var = this.b;
        xa7 xa7Var = this.c;
        switch (b) {
            case 0:
                xa7 xa7Var2 = this.c;
                TLRPC.MessageMedia messageMedia = xa7Var2.k.media;
                if (messageMedia != null && (j2dVar = messageMedia.webpage) != null && j2dVar.cached_page != null) {
                    w02 w02Var = yv1Var.g4;
                    if (w02Var != null) {
                        String str = j2dVar.url;
                        df4 df4Var = w02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(df4Var.a) || uptimeMillis - df4Var.b >= 1000) {
                            df4Var.a = str;
                            df4Var.b = uptimeMillis;
                            w02Var.a(xa7Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(xa7Var2) == null) {
                        yv1Var.createArticleViewer(false).L(xa7Var2, null, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                yv1 yv1Var2 = this.b;
                yv1Var2.getClass();
                yv1Var2.Eb(xa7Var.j1(), 0, true, 0, true, 0, null, null, new qo1(yv1Var2, (byte) 1));
                if (yv1Var2.E6.isEmpty()) {
                    yv1Var2.Cc(false);
                    return;
                }
                return;
            case 2:
                yv1Var.getMessagesController().S3(yv1Var.e, yv1Var.f, xa7Var.j1(), true, false, false);
                yv1Var.T3 = null;
                return;
            case 3:
                if (xa7.Y4(xa7Var.k)) {
                    yv1Var.Ha(null, xa7Var);
                    return;
                } else {
                    MediaController.x().Q(xa7Var);
                    return;
                }
            case 4:
                int S1 = xa7Var.S1();
                TLRPC.Message message = xa7Var.k;
                int i5 = message.id;
                long E0 = xa7.E0(message);
                yv1 yv1Var3 = this.b;
                if (E0 == yv1Var3.i7) {
                    i = 1;
                } else {
                    i = 0;
                }
                yv1Var3.Eb(S1, i5, true, i, false, 0, null, ((qdc) xa7Var.k.action).answer.option, null);
                return;
            case 5:
                int S12 = xa7Var.S1();
                TLRPC.Message message2 = xa7Var.k;
                int i6 = message2.id;
                long E02 = xa7.E0(message2);
                yv1 yv1Var4 = this.b;
                if (E02 == yv1Var4.i7) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                yv1Var4.Eb(S12, i6, true, i2, false, 0, null, null, null);
                return;
            case 6:
                int S13 = xa7Var.S1();
                TLRPC.Message message3 = xa7Var.k;
                int i7 = message3.id;
                long E03 = xa7.E0(message3);
                yv1 yv1Var5 = this.b;
                if (E03 == yv1Var5.i7) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                yv1Var5.l(S13, i7, true, i3, false, 0);
                return;
            case 7:
                TLRPC.Message message4 = xa7Var.k;
                int i8 = message4.ttl;
                if (i8 != Integer.MAX_VALUE) {
                    i4 = i8;
                    z = true;
                } else {
                    i4 = 0;
                    z = false;
                }
                message4.destroyTime = yv1Var.getConnectionsManager().getCurrentTime() + i4;
                xa7Var.k.destroyTimeMillis = yv1Var.getConnectionsManager().getCurrentTimeMillis() + (i4 * 1000);
                if (yv1Var.h != null) {
                    yv1Var.getMessagesController().C3(yv1Var.q6, i4, xa7Var.k.random_id);
                    return;
                } else {
                    yv1Var.getMessagesController().D3(yv1Var.q6, xa7Var.j1(), null, i4, 0L, z);
                    return;
                }
            default:
                u41.b0(yv1Var).c(ki6.M0(2131754481, null)).j();
                yv1Var.lb(xa7Var);
                yv1Var.nb(xa7Var);
                return;
        }
    }
}
