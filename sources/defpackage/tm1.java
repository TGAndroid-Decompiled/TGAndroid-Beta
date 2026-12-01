package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class tm1 implements Runnable {
    public final byte a;
    public final ov1 b;
    public final z77 c;

    public tm1(ov1 ov1Var, z77 z77Var, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = z77Var;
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
        z77 z77Var = this.c;
        switch (b) {
            case 0:
                z77 z77Var2 = this.c;
                TLRPC.MessageMedia messageMedia = z77Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    g02 g02Var = ov1Var.c4;
                    if (g02Var != null) {
                        String str = webPage.url;
                        jc4 jc4Var = g02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(jc4Var.a) || uptimeMillis - jc4Var.b >= 1000) {
                            jc4Var.a = str;
                            jc4Var.b = uptimeMillis;
                            g02Var.a(z77Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(z77Var2) == null) {
                        ov1Var.createArticleViewer(false).L(z77Var2, null, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ov1 ov1Var2 = this.b;
                ov1Var2.getClass();
                ov1Var2.tb(z77Var.e1(), 0, true, 0, true, 0, null, null, new un1(ov1Var2, (byte) 6));
                if (ov1Var2.z6.isEmpty()) {
                    ov1Var2.mc(false);
                    return;
                }
                return;
            case 2:
                ov1Var.getMessagesController().L3(ov1Var.e, ov1Var.f, z77Var.e1(), true, false, false);
                ov1Var.P3 = null;
                return;
            case 3:
                int N1 = z77Var.N1();
                TLRPC.Message message = z77Var.k;
                int i5 = message.id;
                long B0 = z77.B0(message);
                ov1 ov1Var3 = this.b;
                if (B0 == ov1Var3.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                ov1Var3.tb(N1, i5, true, i, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) z77Var.k.action).answer.option, null);
                return;
            case 4:
                int N12 = z77Var.N1();
                TLRPC.Message message2 = z77Var.k;
                int i6 = message2.id;
                long B02 = z77.B0(message2);
                ov1 ov1Var4 = this.b;
                if (B02 == ov1Var4.d7) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                ov1Var4.tb(N12, i6, true, i2, false, 0, null, null, null);
                return;
            case 5:
                int N13 = z77Var.N1();
                TLRPC.Message message3 = z77Var.k;
                int i7 = message3.id;
                long B03 = z77.B0(message3);
                ov1 ov1Var5 = this.b;
                if (B03 != ov1Var5.d7) {
                    i4 = 0;
                }
                ov1Var5.K(N13, i7, i4, 0, true, false);
                return;
            case 6:
                if (z77.K4(z77Var.k)) {
                    ov1Var.wa(null, z77Var);
                    return;
                } else {
                    MediaController.z().V(z77Var);
                    return;
                }
            case 7:
                TLRPC.Message message4 = z77Var.k;
                int i8 = message4.ttl;
                if (i8 != Integer.MAX_VALUE) {
                    i3 = i8;
                    z = true;
                } else {
                    i3 = 0;
                    z = false;
                }
                message4.destroyTime = ov1Var.getConnectionsManager().getCurrentTime() + i3;
                z77Var.k.destroyTimeMillis = ov1Var.getConnectionsManager().getCurrentTimeMillis() + (i3 * 1000);
                if (ov1Var.h != null) {
                    ov1Var.getMessagesController().x3(ov1Var.l6, i3, z77Var.k.random_id);
                    return;
                } else {
                    ov1Var.getMessagesController().y3(ov1Var.l6, z77Var.e1(), null, i3, 0L, z);
                    return;
                }
            default:
                p31.b0(ov1Var).c(ue6.M0(2131754481, null)).j();
                ov1Var.ab(z77Var);
                ov1Var.cb(z77Var);
                return;
        }
    }
}
