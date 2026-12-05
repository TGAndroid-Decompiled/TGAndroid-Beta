package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class gn1 implements Runnable {
    public final byte a;
    public final bw1 b;
    public final e97 c;

    public gn1(bw1 bw1Var, e97 e97Var, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = e97Var;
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
        bw1 bw1Var = this.b;
        e97 e97Var = this.c;
        switch (b) {
            case 0:
                e97 e97Var2 = this.c;
                TLRPC.MessageMedia messageMedia = e97Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    t02 t02Var = bw1Var.c4;
                    if (t02Var != null) {
                        String str = webPage.url;
                        od4 od4Var = t02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(od4Var.a) || uptimeMillis - od4Var.b >= 1000) {
                            od4Var.a = str;
                            od4Var.b = uptimeMillis;
                            t02Var.a(e97Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(e97Var2) == null) {
                        bw1Var.createArticleViewer(false).L(e97Var2, null, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                bw1 bw1Var2 = this.b;
                bw1Var2.getClass();
                bw1Var2.tb(e97Var.f1(), 0, true, 0, true, 0, null, null, new ho1(bw1Var2, (byte) 0));
                if (bw1Var2.z6.isEmpty()) {
                    bw1Var2.nc(false);
                    return;
                }
                return;
            case 2:
                bw1Var.getMessagesController().M3(bw1Var.e, bw1Var.f, e97Var.f1(), true, false, false);
                bw1Var.P3 = null;
                return;
            case 3:
                if (e97.L4(e97Var.k)) {
                    bw1Var.wa(null, e97Var);
                    return;
                } else {
                    MediaController.z().V(e97Var);
                    return;
                }
            case 4:
                int O1 = e97Var.O1();
                TLRPC.Message message = e97Var.k;
                int i5 = message.id;
                long B0 = e97.B0(message);
                bw1 bw1Var3 = this.b;
                if (B0 == bw1Var3.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                bw1Var3.tb(O1, i5, true, i, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) e97Var.k.action).answer.option, null);
                return;
            case 5:
                int O12 = e97Var.O1();
                TLRPC.Message message2 = e97Var.k;
                int i6 = message2.id;
                long B02 = e97.B0(message2);
                bw1 bw1Var4 = this.b;
                if (B02 == bw1Var4.d7) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                bw1Var4.tb(O12, i6, true, i2, false, 0, null, null, null);
                return;
            case 6:
                int O13 = e97Var.O1();
                TLRPC.Message message3 = e97Var.k;
                int i7 = message3.id;
                long B03 = e97.B0(message3);
                bw1 bw1Var5 = this.b;
                if (B03 != bw1Var5.d7) {
                    i4 = 0;
                }
                bw1Var5.k(O13, i7, true, i4, false, 0);
                return;
            case 7:
                TLRPC.Message message4 = e97Var.k;
                int i8 = message4.ttl;
                if (i8 != Integer.MAX_VALUE) {
                    i3 = i8;
                    z = true;
                } else {
                    i3 = 0;
                    z = false;
                }
                message4.destroyTime = bw1Var.getConnectionsManager().getCurrentTime() + i3;
                e97Var.k.destroyTimeMillis = bw1Var.getConnectionsManager().getCurrentTimeMillis() + (i3 * 1000);
                if (bw1Var.h != null) {
                    bw1Var.getMessagesController().x3(bw1Var.l6, i3, e97Var.k.random_id);
                    return;
                } else {
                    bw1Var.getMessagesController().y3(bw1Var.l6, e97Var.f1(), null, i3, 0L, z);
                    return;
                }
            default:
                c41.b0(bw1Var).c(ag6.M0(2131754481, null)).j();
                bw1Var.ab(e97Var);
                bw1Var.cb(e97Var);
                return;
        }
    }
}
