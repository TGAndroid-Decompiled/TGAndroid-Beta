package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class nn1 implements Runnable {
    public final byte a;
    public final gw1 b;
    public final xa7 c;

    public nn1(gw1 gw1Var, xa7 xa7Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = xa7Var;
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
        xa7 xa7Var = this.c;
        switch (b) {
            case 0:
                xa7 xa7Var2 = this.c;
                TLRPC.MessageMedia messageMedia = xa7Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    z02 z02Var = gw1Var.c4;
                    if (z02Var != null) {
                        String str = webPage.url;
                        je4 je4Var = z02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(je4Var.a) || uptimeMillis - je4Var.b >= 1000) {
                            je4Var.a = str;
                            je4Var.b = uptimeMillis;
                            z02Var.a(xa7Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.I1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(xa7Var2) == null) {
                        gw1Var.createArticleViewer(false).L(xa7Var2, null, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                gw1 gw1Var2 = this.b;
                gw1Var2.getClass();
                gw1Var2.qb(xa7Var.f1(), 0, true, 0, true, 0, null, null, new oo1(gw1Var2, (byte) 0));
                if (gw1Var2.z6.isEmpty()) {
                    gw1Var2.mc(false);
                    return;
                }
                return;
            case 2:
                gw1Var.getMessagesController().M3(gw1Var.e, gw1Var.f, xa7Var.f1(), true, false, false);
                gw1Var.P3 = null;
                return;
            case 3:
                if (xa7.N4(xa7Var.k)) {
                    gw1Var.ta(null, xa7Var);
                    return;
                } else {
                    MediaController.y().Q(xa7Var);
                    return;
                }
            case 4:
                int O1 = xa7Var.O1();
                TLRPC.Message message = xa7Var.k;
                int i5 = message.id;
                long B0 = xa7.B0(message);
                gw1 gw1Var3 = this.b;
                if (B0 == gw1Var3.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                gw1Var3.qb(O1, i5, true, i, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) xa7Var.k.action).answer.option, null);
                return;
            case 5:
                int O12 = xa7Var.O1();
                TLRPC.Message message2 = xa7Var.k;
                int i6 = message2.id;
                long B02 = xa7.B0(message2);
                gw1 gw1Var4 = this.b;
                if (B02 == gw1Var4.d7) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                gw1Var4.qb(O12, i6, true, i2, false, 0, null, null, null);
                return;
            case 6:
                int O13 = xa7Var.O1();
                TLRPC.Message message3 = xa7Var.k;
                int i7 = message3.id;
                long B03 = xa7.B0(message3);
                gw1 gw1Var5 = this.b;
                if (B03 != gw1Var5.d7) {
                    i4 = 0;
                }
                gw1Var5.k(O13, i7, true, i4, false, 0);
                return;
            case 7:
                TLRPC.Message message4 = xa7Var.k;
                int i8 = message4.ttl;
                if (i8 != Integer.MAX_VALUE) {
                    i3 = i8;
                    z = true;
                } else {
                    i3 = 0;
                    z = false;
                }
                message4.destroyTime = gw1Var.getConnectionsManager().getCurrentTime() + i3;
                xa7Var.k.destroyTimeMillis = gw1Var.getConnectionsManager().getCurrentTimeMillis() + (i3 * 1000);
                if (gw1Var.h != null) {
                    gw1Var.getMessagesController().x3(gw1Var.l6, i3, xa7Var.k.random_id);
                    return;
                } else {
                    gw1Var.getMessagesController().y3(gw1Var.l6, xa7Var.f1(), null, i3, 0L, z);
                    return;
                }
            default:
                m41.b0(gw1Var).c(fi6.M0(2131754481, null)).j();
                gw1Var.Xa(xa7Var);
                gw1Var.Za(xa7Var);
                return;
        }
    }
}
