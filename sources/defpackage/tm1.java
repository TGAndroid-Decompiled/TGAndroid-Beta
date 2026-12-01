package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class tm1 implements Runnable {
    public final byte a;
    public final ov1 b;
    public final a87 c;

    public tm1(ov1 ov1Var, a87 a87Var, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = a87Var;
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
        ov1 ov1Var = this.b;
        a87 a87Var = this.c;
        switch (b) {
            case 0:
                a87 a87Var2 = this.c;
                TLRPC.MessageMedia messageMedia = a87Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    g02 g02Var = ov1Var.c4;
                    if (g02Var != null) {
                        String str = webPage.url;
                        kc4 kc4Var = g02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(kc4Var.a) || uptimeMillis - kc4Var.b >= 1000) {
                            kc4Var.a = str;
                            kc4Var.b = uptimeMillis;
                            g02Var.a(a87Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(a87Var2) == null) {
                        ov1Var.createArticleViewer(false).L(a87Var2, null, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ov1 ov1Var2 = this.b;
                ov1Var2.getClass();
                ov1Var2.sb(a87Var.e1(), 0, true, 0, true, 0, null, null, new un1(ov1Var2, (byte) 6));
                if (ov1Var2.z6.isEmpty()) {
                    ov1Var2.lc(false);
                    return;
                }
                return;
            case 2:
                ov1Var.getMessagesController().L3(ov1Var.e, ov1Var.f, a87Var.e1(), true, false, false);
                ov1Var.P3 = null;
                return;
            case 3:
                int N1 = a87Var.N1();
                TLRPC.Message message = a87Var.k;
                int i5 = message.id;
                long B0 = a87.B0(message);
                ov1 ov1Var3 = this.b;
                if (B0 == ov1Var3.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                ov1Var3.sb(N1, i5, true, i, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) a87Var.k.action).answer.option, null);
                return;
            case 4:
                int N12 = a87Var.N1();
                TLRPC.Message message2 = a87Var.k;
                int i6 = message2.id;
                long B02 = a87.B0(message2);
                ov1 ov1Var4 = this.b;
                if (B02 == ov1Var4.d7) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                ov1Var4.sb(N12, i6, true, i2, false, 0, null, null, null);
                return;
            case 5:
                int N13 = a87Var.N1();
                TLRPC.Message message3 = a87Var.k;
                int i7 = message3.id;
                long B03 = a87.B0(message3);
                ov1 ov1Var5 = this.b;
                if (B03 != ov1Var5.d7) {
                    i4 = 0;
                }
                ov1Var5.J(N13, i7, i4, 0, true, false);
                return;
            case 6:
                if (a87.K4(a87Var.k)) {
                    ov1Var.va(null, a87Var);
                    return;
                } else {
                    MediaController.z().V(a87Var);
                    return;
                }
            case 7:
                TLRPC.Message message4 = a87Var.k;
                int i8 = message4.ttl;
                if (i8 != Integer.MAX_VALUE) {
                    i3 = i8;
                    z = true;
                } else {
                    i3 = 0;
                    z = false;
                }
                message4.destroyTime = ov1Var.getConnectionsManager().getCurrentTime() + i3;
                a87Var.k.destroyTimeMillis = ov1Var.getConnectionsManager().getCurrentTimeMillis() + (i3 * 1000);
                if (ov1Var.h != null) {
                    ov1Var.getMessagesController().x3(ov1Var.l6, i3, a87Var.k.random_id);
                    return;
                } else {
                    ov1Var.getMessagesController().y3(ov1Var.l6, a87Var.e1(), null, i3, 0L, z);
                    return;
                }
            default:
                p31.b0(ov1Var).c(ve6.M0(2131754481, null)).j();
                ov1Var.Za(a87Var);
                ov1Var.bb(a87Var);
                return;
        }
    }
}
