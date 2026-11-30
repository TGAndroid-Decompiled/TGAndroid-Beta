package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class hm1 implements Runnable {
    public final byte a;
    public final cv1 b;
    public final y57 c;

    public hm1(cv1 cv1Var, y57 y57Var, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = y57Var;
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
        cv1 cv1Var = this.b;
        y57 y57Var = this.c;
        switch (b) {
            case 0:
                y57 y57Var2 = this.c;
                TLRPC.MessageMedia messageMedia = y57Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    vz1 vz1Var = cv1Var.c4;
                    if (vz1Var != null) {
                        String str = webPage.url;
                        hh2 hh2Var = vz1Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals((String) hh2Var.c) || uptimeMillis - hh2Var.b >= 1000) {
                            hh2Var.c = str;
                            hh2Var.b = uptimeMillis;
                            vz1Var.a(y57Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(y57Var2) == null) {
                        cv1Var.createArticleViewer(false).L(y57Var2, null, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                cv1 cv1Var2 = this.b;
                cv1Var2.getClass();
                cv1Var2.sb(y57Var.e1(), 0, true, 0, true, 0, null, null, new in1(cv1Var2, (byte) 6));
                if (cv1Var2.z6.isEmpty()) {
                    cv1Var2.mc(false);
                    return;
                }
                return;
            case 2:
                cv1Var.getMessagesController().L3(cv1Var.e, cv1Var.f, y57Var.e1(), true, false, false);
                cv1Var.P3 = null;
                return;
            case 3:
                int N1 = y57Var.N1();
                TLRPC.Message message = y57Var.k;
                int i5 = message.id;
                long B0 = y57.B0(message);
                cv1 cv1Var3 = this.b;
                if (B0 == cv1Var3.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                cv1Var3.sb(N1, i5, true, i, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) y57Var.k.action).answer.option, null);
                return;
            case 4:
                int N12 = y57Var.N1();
                TLRPC.Message message2 = y57Var.k;
                int i6 = message2.id;
                long B02 = y57.B0(message2);
                cv1 cv1Var4 = this.b;
                if (B02 == cv1Var4.d7) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                cv1Var4.sb(N12, i6, true, i2, false, 0, null, null, null);
                return;
            case 5:
                int N13 = y57Var.N1();
                TLRPC.Message message3 = y57Var.k;
                int i7 = message3.id;
                long B03 = y57.B0(message3);
                cv1 cv1Var5 = this.b;
                if (B03 != cv1Var5.d7) {
                    i4 = 0;
                }
                cv1Var5.I(N13, i7, i4, 0, true, false);
                return;
            case 6:
                if (y57.K4(y57Var.k)) {
                    cv1Var.wa(null, y57Var);
                    return;
                } else {
                    MediaController.z().W(y57Var);
                    return;
                }
            case 7:
                TLRPC.Message message4 = y57Var.k;
                int i8 = message4.ttl;
                if (i8 != Integer.MAX_VALUE) {
                    i3 = i8;
                    z = true;
                } else {
                    i3 = 0;
                    z = false;
                }
                message4.destroyTime = cv1Var.getConnectionsManager().getCurrentTime() + i3;
                y57Var.k.destroyTimeMillis = cv1Var.getConnectionsManager().getCurrentTimeMillis() + (i3 * 1000);
                if (cv1Var.h != null) {
                    cv1Var.getMessagesController().x3(cv1Var.l6, i3, y57Var.k.random_id);
                    return;
                } else {
                    cv1Var.getMessagesController().y3(cv1Var.l6, y57Var.e1(), null, i3, 0L, z);
                    return;
                }
            default:
                e31.b0(cv1Var).c(sc6.M0(2131754481, null)).j();
                cv1Var.Za(y57Var);
                cv1Var.bb(y57Var);
                return;
        }
    }
}
