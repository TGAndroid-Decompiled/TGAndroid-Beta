package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class rn1 implements Runnable {
    public final byte a;
    public final kw1 b;
    public final pa7 c;

    public rn1(kw1 kw1Var, pa7 pa7Var, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = pa7Var;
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
        kw1 kw1Var = this.b;
        pa7 pa7Var = this.c;
        switch (b) {
            case 0:
                pa7 pa7Var2 = this.c;
                TLRPC.MessageMedia messageMedia = pa7Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    c12 c12Var = kw1Var.c4;
                    if (c12Var != null) {
                        String str = webPage.url;
                        wd4 wd4Var = c12Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(wd4Var.a) || uptimeMillis - wd4Var.b >= 1000) {
                            wd4Var.a = str;
                            wd4Var.b = uptimeMillis;
                            c12Var.a(pa7Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(pa7Var2) == null) {
                        kw1Var.createArticleViewer(false).L(pa7Var2, null, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                kw1 kw1Var2 = this.b;
                kw1Var2.getClass();
                kw1Var2.tb(pa7Var.f1(), 0, true, 0, true, 0, null, null, new so1(kw1Var2, (byte) 0));
                if (kw1Var2.z6.isEmpty()) {
                    kw1Var2.oc(false);
                    return;
                }
                return;
            case 2:
                kw1Var.getMessagesController().M3(kw1Var.e, kw1Var.f, pa7Var.f1(), true, false, false);
                kw1Var.P3 = null;
                return;
            case 3:
                if (pa7.L4(pa7Var.k)) {
                    kw1Var.wa(null, pa7Var);
                    return;
                } else {
                    MediaController.z().V(pa7Var);
                    return;
                }
            case 4:
                int O1 = pa7Var.O1();
                TLRPC.Message message = pa7Var.k;
                int i5 = message.id;
                long B0 = pa7.B0(message);
                kw1 kw1Var3 = this.b;
                if (B0 == kw1Var3.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                kw1Var3.tb(O1, i5, true, i, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) pa7Var.k.action).answer.option, null);
                return;
            case 5:
                int O12 = pa7Var.O1();
                TLRPC.Message message2 = pa7Var.k;
                int i6 = message2.id;
                long B02 = pa7.B0(message2);
                kw1 kw1Var4 = this.b;
                if (B02 == kw1Var4.d7) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                kw1Var4.tb(O12, i6, true, i2, false, 0, null, null, null);
                return;
            case 6:
                int O13 = pa7Var.O1();
                TLRPC.Message message3 = pa7Var.k;
                int i7 = message3.id;
                long B03 = pa7.B0(message3);
                kw1 kw1Var5 = this.b;
                if (B03 != kw1Var5.d7) {
                    i4 = 0;
                }
                kw1Var5.k(O13, i7, true, i4, false, 0);
                return;
            case 7:
                TLRPC.Message message4 = pa7Var.k;
                int i8 = message4.ttl;
                if (i8 != Integer.MAX_VALUE) {
                    i3 = i8;
                    z = true;
                } else {
                    i3 = 0;
                    z = false;
                }
                message4.destroyTime = kw1Var.getConnectionsManager().getCurrentTime() + i3;
                pa7Var.k.destroyTimeMillis = kw1Var.getConnectionsManager().getCurrentTimeMillis() + (i3 * 1000);
                if (kw1Var.h != null) {
                    kw1Var.getMessagesController().x3(kw1Var.l6, i3, pa7Var.k.random_id);
                    return;
                } else {
                    kw1Var.getMessagesController().y3(kw1Var.l6, pa7Var.f1(), null, i3, 0L, z);
                    return;
                }
            default:
                m41.b0(kw1Var).c(kh6.M0(2131754481, null)).j();
                kw1Var.ab(pa7Var);
                kw1Var.cb(pa7Var);
                return;
        }
    }
}
