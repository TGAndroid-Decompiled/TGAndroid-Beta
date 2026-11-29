package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class fn1 implements Runnable {
    public final byte a;
    public final zv1 b;
    public final s67 c;

    public fn1(zv1 zv1Var, s67 s67Var, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = s67Var;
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
        zv1 zv1Var = this.b;
        s67 s67Var = this.c;
        switch (b) {
            case 0:
                s67 s67Var2 = this.c;
                TLRPC.MessageMedia messageMedia = s67Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    r02 r02Var = zv1Var.c4;
                    if (r02Var != null) {
                        String str = webPage.url;
                        pb4 pb4Var = r02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(pb4Var.a) || uptimeMillis - pb4Var.b >= 1000) {
                            pb4Var.a = str;
                            pb4Var.b = uptimeMillis;
                            r02Var.a(s67Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(s67Var2) == null) {
                        zv1Var.createArticleViewer(false).L(s67Var2, null, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                zv1 zv1Var2 = this.b;
                zv1Var2.getClass();
                zv1Var2.tb(s67Var.e1(), 0, true, 0, true, 0, null, null, new go1(zv1Var2, (byte) 6));
                if (zv1Var2.z6.isEmpty()) {
                    zv1Var2.oc(false);
                    return;
                }
                return;
            case 2:
                zv1Var.getMessagesController().M3(zv1Var.e, zv1Var.f, s67Var.e1(), true, false, false);
                zv1Var.P3 = null;
                return;
            case 3:
                int N1 = s67Var.N1();
                TLRPC.Message message = s67Var.k;
                int i5 = message.id;
                long B0 = s67.B0(message);
                zv1 zv1Var3 = this.b;
                if (B0 == zv1Var3.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                zv1Var3.tb(N1, i5, true, i, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) s67Var.k.action).answer.option, null);
                return;
            case 4:
                int N12 = s67Var.N1();
                TLRPC.Message message2 = s67Var.k;
                int i6 = message2.id;
                long B02 = s67.B0(message2);
                zv1 zv1Var4 = this.b;
                if (B02 == zv1Var4.d7) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                zv1Var4.tb(N12, i6, true, i2, false, 0, null, null, null);
                return;
            case 5:
                int N13 = s67Var.N1();
                TLRPC.Message message3 = s67Var.k;
                int i7 = message3.id;
                long B03 = s67.B0(message3);
                zv1 zv1Var5 = this.b;
                if (B03 != zv1Var5.d7) {
                    i4 = 0;
                }
                zv1Var5.J(N13, i7, i4, 0, true, false);
                return;
            case 6:
                if (s67.K4(s67Var.k)) {
                    zv1Var.xa(null, s67Var);
                    return;
                } else {
                    MediaController.z().V(s67Var);
                    return;
                }
            case 7:
                TLRPC.Message message4 = s67Var.k;
                int i8 = message4.ttl;
                if (i8 != Integer.MAX_VALUE) {
                    i3 = i8;
                    z = true;
                } else {
                    i3 = 0;
                    z = false;
                }
                message4.destroyTime = zv1Var.getConnectionsManager().getCurrentTime() + i3;
                s67Var.k.destroyTimeMillis = zv1Var.getConnectionsManager().getCurrentTimeMillis() + (i3 * 1000);
                if (zv1Var.h != null) {
                    zv1Var.getMessagesController().y3(zv1Var.l6, i3, s67Var.k.random_id);
                    return;
                } else {
                    zv1Var.getMessagesController().z3(zv1Var.l6, s67Var.e1(), null, i3, 0L, z);
                    return;
                }
            default:
                d41.b0(zv1Var).c(nd6.M0(2131754481, null)).j();
                zv1Var.ab(s67Var);
                zv1Var.cb(s67Var);
                return;
        }
    }
}
