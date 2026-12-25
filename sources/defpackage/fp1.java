package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class fp1 implements Runnable {
    public final byte a;
    public final wx1 b;
    public final qh7 c;

    public fp1(wx1 wx1Var, qh7 qh7Var, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = qh7Var;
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
        wx1 wx1Var = this.b;
        qh7 qh7Var = this.c;
        switch (b) {
            case 0:
                qh7 qh7Var2 = this.c;
                TLRPC.MessageMedia messageMedia = qh7Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    w22 w22Var = wx1Var.g4;
                    if (w22Var != null) {
                        String str = webPage.url;
                        bj4 bj4Var = w22Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(bj4Var.a) || uptimeMillis - bj4Var.b >= 1000) {
                            bj4Var.a = str;
                            bj4Var.b = uptimeMillis;
                            w22Var.a(qh7Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(qh7Var2) == null) {
                        wx1Var.createArticleViewer(false).L(qh7Var2, null, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                wx1 wx1Var2 = this.b;
                wx1Var2.getClass();
                wx1Var2.Bb(qh7Var.i1(), 0, true, 0, true, 0, null, null, new fq1(wx1Var2, (byte) 1));
                if (wx1Var2.D6.isEmpty()) {
                    wx1Var2.zc(false);
                    return;
                }
                return;
            case 2:
                wx1Var.getMessagesController().R3(wx1Var.e, wx1Var.f, qh7Var.i1(), true, false, false);
                wx1Var.T3 = null;
                return;
            case 3:
                if (qh7.X4(qh7Var.k)) {
                    wx1Var.Ea(null, qh7Var);
                    return;
                } else {
                    MediaController.x().Q(qh7Var);
                    return;
                }
            case 4:
                int R1 = qh7Var.R1();
                TLRPC.Message message = qh7Var.k;
                int i5 = message.id;
                long E0 = qh7.E0(message);
                wx1 wx1Var3 = this.b;
                if (E0 == wx1Var3.h7) {
                    i = 1;
                } else {
                    i = 0;
                }
                wx1Var3.Bb(R1, i5, true, i, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) qh7Var.k.action).answer.option, null);
                return;
            case 5:
                int R12 = qh7Var.R1();
                TLRPC.Message message2 = qh7Var.k;
                int i6 = message2.id;
                long E02 = qh7.E0(message2);
                wx1 wx1Var4 = this.b;
                if (E02 == wx1Var4.h7) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                wx1Var4.Bb(R12, i6, true, i2, false, 0, null, null, null);
                return;
            case 6:
                int R13 = qh7Var.R1();
                TLRPC.Message message3 = qh7Var.k;
                int i7 = message3.id;
                long E03 = qh7.E0(message3);
                wx1 wx1Var5 = this.b;
                if (E03 == wx1Var5.h7) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                wx1Var5.l(R13, i7, true, i3, false, 0);
                return;
            case 7:
                TLRPC.Message message4 = qh7Var.k;
                int i8 = message4.ttl;
                if (i8 != Integer.MAX_VALUE) {
                    i4 = i8;
                    z = true;
                } else {
                    i4 = 0;
                    z = false;
                }
                message4.destroyTime = wx1Var.getConnectionsManager().getCurrentTime() + i4;
                qh7Var.k.destroyTimeMillis = wx1Var.getConnectionsManager().getCurrentTimeMillis() + (i4 * 1000);
                if (wx1Var.h != null) {
                    wx1Var.getMessagesController().C3(wx1Var.p6, i4, qh7Var.k.random_id);
                    return;
                } else {
                    wx1Var.getMessagesController().D3(wx1Var.p6, qh7Var.i1(), null, i4, 0L, z);
                    return;
                }
            default:
                b61.b0(wx1Var).c(uo6.M0(2131754481, null)).j();
                wx1Var.ib(qh7Var);
                wx1Var.kb(qh7Var);
                return;
        }
    }
}
