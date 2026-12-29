package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class rn1 implements Runnable {
    public final byte a;
    public final yv1 b;
    public final dc7 c;

    public rn1(yv1 yv1Var, dc7 dc7Var, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = dc7Var;
    }

    @Override
    public final void run() {
        d5d d5dVar;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        byte b = this.a;
        yv1 yv1Var = this.b;
        dc7 dc7Var = this.c;
        switch (b) {
            case 0:
                dc7 dc7Var2 = this.c;
                TLRPC.MessageMedia messageMedia = dc7Var2.k.media;
                if (messageMedia != null && (d5dVar = messageMedia.webpage) != null && d5dVar.cached_page != null) {
                    x02 x02Var = yv1Var.g4;
                    if (x02Var != null) {
                        String str = d5dVar.url;
                        ef4 ef4Var = x02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(ef4Var.a) || uptimeMillis - ef4Var.b >= 1000) {
                            ef4Var.a = str;
                            ef4Var.b = uptimeMillis;
                            x02Var.a(dc7Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(dc7Var2) == null) {
                        yv1Var.createArticleViewer(false).L(dc7Var2, null, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                yv1 yv1Var2 = this.b;
                yv1Var2.getClass();
                yv1Var2.Eb(dc7Var.j1(), 0, true, 0, true, 0, null, null, new so1(yv1Var2, (byte) 1));
                if (yv1Var2.E6.isEmpty()) {
                    yv1Var2.Ec(false);
                    return;
                }
                return;
            case 2:
                yv1Var.getMessagesController().Q3(yv1Var.e, yv1Var.f, dc7Var.j1(), true, false, false);
                yv1Var.T3 = null;
                return;
            case 3:
                if (dc7.Z4(dc7Var.k)) {
                    yv1Var.Ha(null, dc7Var);
                    return;
                } else {
                    MediaController.x().Q(dc7Var);
                    return;
                }
            case 4:
                int S1 = dc7Var.S1();
                TLRPC.Message message = dc7Var.k;
                int i5 = message.id;
                long E0 = dc7.E0(message);
                yv1 yv1Var3 = this.b;
                if (E0 == yv1Var3.i7) {
                    i = 1;
                } else {
                    i = 0;
                }
                yv1Var3.Eb(S1, i5, true, i, false, 0, null, ((igc) dc7Var.k.action).answer.option, null);
                return;
            case 5:
                int S12 = dc7Var.S1();
                TLRPC.Message message2 = dc7Var.k;
                int i6 = message2.id;
                long E02 = dc7.E0(message2);
                yv1 yv1Var4 = this.b;
                if (E02 == yv1Var4.i7) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                yv1Var4.Eb(S12, i6, true, i2, false, 0, null, null, null);
                return;
            case 6:
                int S13 = dc7Var.S1();
                TLRPC.Message message3 = dc7Var.k;
                int i7 = message3.id;
                long E03 = dc7.E0(message3);
                yv1 yv1Var5 = this.b;
                if (E03 == yv1Var5.i7) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                yv1Var5.l(S13, i7, true, i3, false, 0);
                return;
            case 7:
                TLRPC.Message message4 = dc7Var.k;
                int i8 = message4.ttl;
                if (i8 != Integer.MAX_VALUE) {
                    i4 = i8;
                    z = true;
                } else {
                    i4 = 0;
                    z = false;
                }
                message4.destroyTime = yv1Var.getConnectionsManager().getCurrentTime() + i4;
                dc7Var.k.destroyTimeMillis = yv1Var.getConnectionsManager().getCurrentTimeMillis() + (i4 * 1000);
                if (yv1Var.h != null) {
                    yv1Var.getMessagesController().A3(yv1Var.q6, i4, dc7Var.k.random_id);
                    return;
                } else {
                    yv1Var.getMessagesController().B3(yv1Var.q6, dc7Var.j1(), null, i4, 0L, z);
                    return;
                }
            default:
                v41.b0(yv1Var).c(fj6.M0(2131754481, null)).j();
                yv1Var.lb(dc7Var);
                yv1Var.nb(dc7Var);
                return;
        }
    }
}
