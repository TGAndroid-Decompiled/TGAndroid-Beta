package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class on1 implements Runnable {
    public final byte a;
    public final hw1 b;
    public final ca7 c;

    public on1(hw1 hw1Var, ca7 ca7Var, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = ca7Var;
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
        hw1 hw1Var = this.b;
        ca7 ca7Var = this.c;
        switch (b) {
            case 0:
                ca7 ca7Var2 = this.c;
                TLRPC.MessageMedia messageMedia = ca7Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    z02 z02Var = hw1Var.c4;
                    if (z02Var != null) {
                        String str = webPage.url;
                        vd4 vd4Var = z02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(vd4Var.a) || uptimeMillis - vd4Var.b >= 1000) {
                            vd4Var.a = str;
                            vd4Var.b = uptimeMillis;
                            z02Var.a(ca7Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.I1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(ca7Var2) == null) {
                        hw1Var.createArticleViewer(false).L(ca7Var2, null, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                hw1 hw1Var2 = this.b;
                hw1Var2.getClass();
                hw1Var2.ub(ca7Var.f1(), 0, true, 0, true, 0, null, null, new po1(hw1Var2, (byte) 0));
                if (hw1Var2.z6.isEmpty()) {
                    hw1Var2.pc(false);
                    return;
                }
                return;
            case 2:
                hw1Var.getMessagesController().M3(hw1Var.e, hw1Var.f, ca7Var.f1(), true, false, false);
                hw1Var.P3 = null;
                return;
            case 3:
                if (ca7.L4(ca7Var.k)) {
                    hw1Var.xa(null, ca7Var);
                    return;
                } else {
                    MediaController.y().R(ca7Var);
                    return;
                }
            case 4:
                int O1 = ca7Var.O1();
                TLRPC.Message message = ca7Var.k;
                int i5 = message.id;
                long B0 = ca7.B0(message);
                hw1 hw1Var3 = this.b;
                if (B0 == hw1Var3.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                hw1Var3.ub(O1, i5, true, i, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) ca7Var.k.action).answer.option, null);
                return;
            case 5:
                int O12 = ca7Var.O1();
                TLRPC.Message message2 = ca7Var.k;
                int i6 = message2.id;
                long B02 = ca7.B0(message2);
                hw1 hw1Var4 = this.b;
                if (B02 == hw1Var4.d7) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                hw1Var4.ub(O12, i6, true, i2, false, 0, null, null, null);
                return;
            case 6:
                int O13 = ca7Var.O1();
                TLRPC.Message message3 = ca7Var.k;
                int i7 = message3.id;
                long B03 = ca7.B0(message3);
                hw1 hw1Var5 = this.b;
                if (B03 != hw1Var5.d7) {
                    i4 = 0;
                }
                hw1Var5.k(O13, i7, true, i4, false, 0);
                return;
            case 7:
                TLRPC.Message message4 = ca7Var.k;
                int i8 = message4.ttl;
                if (i8 != Integer.MAX_VALUE) {
                    i3 = i8;
                    z = true;
                } else {
                    i3 = 0;
                    z = false;
                }
                message4.destroyTime = hw1Var.getConnectionsManager().getCurrentTime() + i3;
                ca7Var.k.destroyTimeMillis = hw1Var.getConnectionsManager().getCurrentTimeMillis() + (i3 * 1000);
                if (hw1Var.h != null) {
                    hw1Var.getMessagesController().x3(hw1Var.l6, i3, ca7Var.k.random_id);
                    return;
                } else {
                    hw1Var.getMessagesController().y3(hw1Var.l6, ca7Var.f1(), null, i3, 0L, z);
                    return;
                }
            default:
                m41.b0(hw1Var).c(jh6.M0(2131754481, null)).j();
                hw1Var.bb(ca7Var);
                hw1Var.db(ca7Var);
                return;
        }
    }
}
