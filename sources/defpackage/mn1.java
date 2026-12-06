package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class mn1 implements Runnable {
    public final byte a;
    public final gw1 b;
    public final k97 c;

    public mn1(gw1 gw1Var, k97 k97Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = k97Var;
    }

    @Override
    public final void run() {
        TLRPC.WebPage webPage;
        int i;
        int i2;
        int i3;
        boolean z;
        byte b = this.a;
        int i4 = 1;
        gw1 gw1Var = this.b;
        k97 k97Var = this.c;
        switch (b) {
            case 0:
                k97 k97Var2 = this.c;
                TLRPC.MessageMedia messageMedia = k97Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    y02 y02Var = gw1Var.c4;
                    if (y02Var != null) {
                        String str = webPage.url;
                        sd4 sd4Var = y02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(sd4Var.a) || uptimeMillis - sd4Var.b >= 1000) {
                            sd4Var.a = str;
                            sd4Var.b = uptimeMillis;
                            y02Var.a(k97Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(k97Var2) == null) {
                        gw1Var.createArticleViewer(false).L(k97Var2, null, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                gw1 gw1Var2 = this.b;
                gw1Var2.getClass();
                gw1Var2.tb(k97Var.f1(), 0, true, 0, true, 0, null, null, new no1(gw1Var2, (byte) 0));
                if (gw1Var2.z6.isEmpty()) {
                    gw1Var2.oc(false);
                    return;
                }
                return;
            case 2:
                gw1Var.getMessagesController().M3(gw1Var.e, gw1Var.f, k97Var.f1(), true, false, false);
                gw1Var.P3 = null;
                return;
            case 3:
                if (k97.L4(k97Var.k)) {
                    gw1Var.wa(null, k97Var);
                    return;
                } else {
                    MediaController.z().V(k97Var);
                    return;
                }
            case 4:
                int O1 = k97Var.O1();
                TLRPC.Message message = k97Var.k;
                int i5 = message.id;
                long B0 = k97.B0(message);
                gw1 gw1Var3 = this.b;
                if (B0 == gw1Var3.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                gw1Var3.tb(O1, i5, true, i, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) k97Var.k.action).answer.option, null);
                return;
            case 5:
                int O12 = k97Var.O1();
                TLRPC.Message message2 = k97Var.k;
                int i6 = message2.id;
                long B02 = k97.B0(message2);
                gw1 gw1Var4 = this.b;
                if (B02 == gw1Var4.d7) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                gw1Var4.tb(O12, i6, true, i2, false, 0, null, null, null);
                return;
            case 6:
                int O13 = k97Var.O1();
                TLRPC.Message message3 = k97Var.k;
                int i7 = message3.id;
                long B03 = k97.B0(message3);
                gw1 gw1Var5 = this.b;
                if (B03 != gw1Var5.d7) {
                    i4 = 0;
                }
                gw1Var5.k(O13, i7, true, i4, false, 0);
                return;
            case 7:
                TLRPC.Message message4 = k97Var.k;
                int i8 = message4.ttl;
                if (i8 != Integer.MAX_VALUE) {
                    i3 = i8;
                    z = true;
                } else {
                    i3 = 0;
                    z = false;
                }
                message4.destroyTime = gw1Var.getConnectionsManager().getCurrentTime() + i3;
                k97Var.k.destroyTimeMillis = gw1Var.getConnectionsManager().getCurrentTimeMillis() + (i3 * 1000);
                if (gw1Var.h != null) {
                    gw1Var.getMessagesController().x3(gw1Var.l6, i3, k97Var.k.random_id);
                    return;
                } else {
                    gw1Var.getMessagesController().y3(gw1Var.l6, k97Var.f1(), null, i3, 0L, z);
                    return;
                }
            default:
                h41.b0(gw1Var).c(fg6.M0(2131754481, null)).j();
                gw1Var.ab(k97Var);
                gw1Var.cb(k97Var);
                return;
        }
    }
}
