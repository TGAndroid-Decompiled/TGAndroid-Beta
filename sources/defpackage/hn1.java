package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class hn1 implements Runnable {
    public final byte a;
    public final cw1 b;
    public final u87 c;

    public hn1(cw1 cw1Var, u87 u87Var, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = u87Var;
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
        cw1 cw1Var = this.b;
        u87 u87Var = this.c;
        switch (b) {
            case 0:
                u87 u87Var2 = this.c;
                TLRPC.MessageMedia messageMedia = u87Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    u02 u02Var = cw1Var.c4;
                    if (u02Var != null) {
                        String str = webPage.url;
                        ed4 ed4Var = u02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(ed4Var.a) || uptimeMillis - ed4Var.b >= 1000) {
                            ed4Var.a = str;
                            ed4Var.b = uptimeMillis;
                            u02Var.a(u87Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(u87Var2) == null) {
                        cw1Var.createArticleViewer(false).L(u87Var2, null, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                cw1 cw1Var2 = this.b;
                cw1Var2.getClass();
                cw1Var2.tb(u87Var.f1(), 0, true, 0, true, 0, null, null, new no1(cw1Var2, (byte) 4));
                if (cw1Var2.z6.isEmpty()) {
                    cw1Var2.mc(false);
                    return;
                }
                return;
            case 2:
                cw1Var.getMessagesController().M3(cw1Var.e, cw1Var.f, u87Var.f1(), true, false, false);
                cw1Var.P3 = null;
                return;
            case 3:
                int O1 = u87Var.O1();
                TLRPC.Message message = u87Var.k;
                int i5 = message.id;
                long B0 = u87.B0(message);
                cw1 cw1Var3 = this.b;
                if (B0 == cw1Var3.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                cw1Var3.tb(O1, i5, true, i, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) u87Var.k.action).answer.option, null);
                return;
            case 4:
                int O12 = u87Var.O1();
                TLRPC.Message message2 = u87Var.k;
                int i6 = message2.id;
                long B02 = u87.B0(message2);
                cw1 cw1Var4 = this.b;
                if (B02 == cw1Var4.d7) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                cw1Var4.tb(O12, i6, true, i2, false, 0, null, null, null);
                return;
            case 5:
                int O13 = u87Var.O1();
                TLRPC.Message message3 = u87Var.k;
                int i7 = message3.id;
                long B03 = u87.B0(message3);
                cw1 cw1Var5 = this.b;
                if (B03 == cw1Var5.d7) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                cw1Var5.k(O13, i7, true, i3, false, 0);
                return;
            case 6:
                if (u87.L4(u87Var.k)) {
                    cw1Var.wa(null, u87Var);
                    return;
                } else {
                    MediaController.z().V(u87Var);
                    return;
                }
            case 7:
                TLRPC.Message message4 = u87Var.k;
                int i8 = message4.ttl;
                if (i8 != Integer.MAX_VALUE) {
                    i4 = i8;
                    z = true;
                } else {
                    i4 = 0;
                    z = false;
                }
                message4.destroyTime = cw1Var.getConnectionsManager().getCurrentTime() + i4;
                u87Var.k.destroyTimeMillis = cw1Var.getConnectionsManager().getCurrentTimeMillis() + (i4 * 1000);
                if (cw1Var.h != null) {
                    cw1Var.getMessagesController().x3(cw1Var.l6, i4, u87Var.k.random_id);
                    return;
                } else {
                    cw1Var.getMessagesController().y3(cw1Var.l6, u87Var.f1(), null, i4, 0L, z);
                    return;
                }
            default:
                c41.b0(cw1Var).c(qf6.M0(2131754481, null)).j();
                cw1Var.ab(u87Var);
                cw1Var.cb(u87Var);
                return;
        }
    }
}
