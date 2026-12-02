package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class gn1 implements Runnable {
    public final byte a;
    public final bw1 b;
    public final t87 c;

    public gn1(bw1 bw1Var, t87 t87Var, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = t87Var;
    }

    @Override
    public final void run() {
        TLRPC.WebPage webPage;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        byte b = this.a;
        bw1 bw1Var = this.b;
        t87 t87Var = this.c;
        switch (b) {
            case 0:
                t87 t87Var2 = this.c;
                TLRPC.MessageMedia messageMedia = t87Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    t02 t02Var = bw1Var.c4;
                    if (t02Var != null) {
                        String str = webPage.url;
                        ed4 ed4Var = t02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(ed4Var.a) || uptimeMillis - ed4Var.b >= 1000) {
                            ed4Var.a = str;
                            ed4Var.b = uptimeMillis;
                            t02Var.a(t87Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(t87Var2) == null) {
                        bw1Var.createArticleViewer(false).L(t87Var2, null, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                bw1 bw1Var2 = this.b;
                bw1Var2.getClass();
                bw1Var2.tb(t87Var.e1(), 0, true, 0, true, 0, null, null, new ho1(bw1Var2, (byte) 6));
                if (bw1Var2.z6.isEmpty()) {
                    bw1Var2.nc(false);
                    return;
                }
                return;
            case 2:
                bw1Var.getMessagesController().K3(bw1Var.e, bw1Var.f, t87Var.e1(), true, false, false);
                bw1Var.P3 = null;
                return;
            case 3:
                int N1 = t87Var.N1();
                TLRPC.Message message = t87Var.k;
                int i5 = message.id;
                long B0 = t87.B0(message);
                bw1 bw1Var3 = this.b;
                if (B0 == bw1Var3.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                bw1Var3.tb(N1, i5, true, i, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) t87Var.k.action).answer.option, null);
                return;
            case 4:
                int N12 = t87Var.N1();
                TLRPC.Message message2 = t87Var.k;
                int i6 = message2.id;
                long B02 = t87.B0(message2);
                bw1 bw1Var4 = this.b;
                if (B02 == bw1Var4.d7) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                bw1Var4.tb(N12, i6, true, i2, false, 0, null, null, null);
                return;
            case 5:
                int N13 = t87Var.N1();
                TLRPC.Message message3 = t87Var.k;
                int i7 = message3.id;
                long B03 = t87.B0(message3);
                bw1 bw1Var5 = this.b;
                if (B03 == bw1Var5.d7) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                bw1Var5.k(N13, i7, true, i3, false, 0);
                return;
            case 6:
                if (t87.K4(t87Var.k)) {
                    bw1Var.wa(null, t87Var);
                    return;
                } else {
                    MediaController.y().U(t87Var);
                    return;
                }
            case 7:
                TLRPC.Message message4 = t87Var.k;
                int i8 = message4.ttl;
                if (i8 != Integer.MAX_VALUE) {
                    i4 = i8;
                    z = true;
                } else {
                    i4 = 0;
                    z = false;
                }
                message4.destroyTime = bw1Var.getConnectionsManager().getCurrentTime() + i4;
                t87Var.k.destroyTimeMillis = bw1Var.getConnectionsManager().getCurrentTimeMillis() + (i4 * 1000);
                if (bw1Var.h != null) {
                    bw1Var.getMessagesController().w3(bw1Var.l6, i4, t87Var.k.random_id);
                    return;
                } else {
                    bw1Var.getMessagesController().x3(bw1Var.l6, t87Var.e1(), null, i4, 0L, z);
                    return;
                }
            default:
                b41.b0(bw1Var).c(pf6.M0(2131754481, null)).j();
                bw1Var.ab(t87Var);
                bw1Var.cb(t87Var);
                return;
        }
    }
}
