package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class bp1 implements Runnable {
    public final byte a;
    public final rx1 b;
    public final vh7 c;

    public bp1(rx1 rx1Var, vh7 vh7Var, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = vh7Var;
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
        rx1 rx1Var = this.b;
        vh7 vh7Var = this.c;
        switch (b) {
            case 0:
                vh7 vh7Var2 = this.c;
                TLRPC.MessageMedia messageMedia = vh7Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    r22 r22Var = rx1Var.g4;
                    if (r22Var != null) {
                        String str = webPage.url;
                        wi4 wi4Var = r22Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(wi4Var.a) || uptimeMillis - wi4Var.b >= 1000) {
                            wi4Var.a = str;
                            wi4Var.b = uptimeMillis;
                            r22Var.a(vh7Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(vh7Var2) == null) {
                        rx1Var.createArticleViewer(false).L(vh7Var2, null, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                rx1 rx1Var2 = this.b;
                rx1Var2.getClass();
                rx1Var2.Eb(vh7Var.i1(), 0, true, 0, true, 0, null, null, new bq1(rx1Var2, (byte) 1));
                if (rx1Var2.E6.isEmpty()) {
                    rx1Var2.Cc(false);
                    return;
                }
                return;
            case 2:
                rx1Var.getMessagesController().S3(rx1Var.e, rx1Var.f, vh7Var.i1(), true, false, false);
                rx1Var.T3 = null;
                return;
            case 3:
                if (vh7.X4(vh7Var.k)) {
                    rx1Var.Ha(null, vh7Var);
                    return;
                } else {
                    MediaController.x().Q(vh7Var);
                    return;
                }
            case 4:
                int R1 = vh7Var.R1();
                TLRPC.Message message = vh7Var.k;
                int i5 = message.id;
                long E0 = vh7.E0(message);
                rx1 rx1Var3 = this.b;
                if (E0 == rx1Var3.i7) {
                    i = 1;
                } else {
                    i = 0;
                }
                rx1Var3.Eb(R1, i5, true, i, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) vh7Var.k.action).answer.option, null);
                return;
            case 5:
                int R12 = vh7Var.R1();
                TLRPC.Message message2 = vh7Var.k;
                int i6 = message2.id;
                long E02 = vh7.E0(message2);
                rx1 rx1Var4 = this.b;
                if (E02 == rx1Var4.i7) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                rx1Var4.Eb(R12, i6, true, i2, false, 0, null, null, null);
                return;
            case 6:
                int R13 = vh7Var.R1();
                TLRPC.Message message3 = vh7Var.k;
                int i7 = message3.id;
                long E03 = vh7.E0(message3);
                rx1 rx1Var5 = this.b;
                if (E03 == rx1Var5.i7) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                rx1Var5.l(R13, i7, true, i3, false, 0);
                return;
            case 7:
                TLRPC.Message message4 = vh7Var.k;
                int i8 = message4.ttl;
                if (i8 != Integer.MAX_VALUE) {
                    i4 = i8;
                    z = true;
                } else {
                    i4 = 0;
                    z = false;
                }
                message4.destroyTime = rx1Var.getConnectionsManager().getCurrentTime() + i4;
                vh7Var.k.destroyTimeMillis = rx1Var.getConnectionsManager().getCurrentTimeMillis() + (i4 * 1000);
                if (rx1Var.h != null) {
                    rx1Var.getMessagesController().C3(rx1Var.q6, i4, vh7Var.k.random_id);
                    return;
                } else {
                    rx1Var.getMessagesController().D3(rx1Var.q6, vh7Var.i1(), null, i4, 0L, z);
                    return;
                }
            default:
                x51.b0(rx1Var).c(qo6.M0(2131754481, null)).j();
                rx1Var.lb(vh7Var);
                rx1Var.nb(vh7Var);
                return;
        }
    }
}
