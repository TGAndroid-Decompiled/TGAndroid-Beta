package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class kn1 implements Runnable {
    public final byte a;
    public final zv1 b;
    public final fc7 c;

    public kn1(zv1 zv1Var, fc7 fc7Var, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = fc7Var;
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
        zv1 zv1Var = this.b;
        fc7 fc7Var = this.c;
        switch (b) {
            case 0:
                fc7 fc7Var2 = this.c;
                TLRPC.MessageMedia messageMedia = fc7Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    s02 s02Var = zv1Var.d4;
                    if (s02Var != null) {
                        String str = webPage.url;
                        je4 je4Var = s02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(je4Var.a) || uptimeMillis - je4Var.b >= 1000) {
                            je4Var.a = str;
                            je4Var.b = uptimeMillis;
                            s02Var.a(fc7Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.L1;
                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.L1.P().k(fc7Var2) == null) {
                        zv1Var.createArticleViewer(false).L(fc7Var2, null, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                zv1 zv1Var2 = this.b;
                zv1Var2.getClass();
                zv1Var2.sb(fc7Var.i1(), 0, true, 0, true, 0, null, null, new ko1(zv1Var2, (byte) 1));
                if (zv1Var2.A6.isEmpty()) {
                    zv1Var2.pc(false);
                    return;
                }
                return;
            case 2:
                zv1Var.getMessagesController().O3(zv1Var.e, zv1Var.f, fc7Var.i1(), true, false, false);
                zv1Var.Q3 = null;
                return;
            case 3:
                if (fc7.V4(fc7Var.k)) {
                    zv1Var.va(null, fc7Var);
                    return;
                } else {
                    MediaController.y().Q(fc7Var);
                    return;
                }
            case 4:
                int R1 = fc7Var.R1();
                TLRPC.Message message = fc7Var.k;
                int i5 = message.id;
                long E0 = fc7.E0(message);
                zv1 zv1Var3 = this.b;
                if (E0 == zv1Var3.e7) {
                    i = 1;
                } else {
                    i = 0;
                }
                zv1Var3.sb(R1, i5, true, i, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) fc7Var.k.action).answer.option, null);
                return;
            case 5:
                int R12 = fc7Var.R1();
                TLRPC.Message message2 = fc7Var.k;
                int i6 = message2.id;
                long E02 = fc7.E0(message2);
                zv1 zv1Var4 = this.b;
                if (E02 == zv1Var4.e7) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                zv1Var4.sb(R12, i6, true, i2, false, 0, null, null, null);
                return;
            case 6:
                int R13 = fc7Var.R1();
                TLRPC.Message message3 = fc7Var.k;
                int i7 = message3.id;
                long E03 = fc7.E0(message3);
                zv1 zv1Var5 = this.b;
                if (E03 == zv1Var5.e7) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                zv1Var5.k(R13, i7, true, i3, false, 0);
                return;
            case 7:
                TLRPC.Message message4 = fc7Var.k;
                int i8 = message4.ttl;
                if (i8 != Integer.MAX_VALUE) {
                    i4 = i8;
                    z = true;
                } else {
                    i4 = 0;
                    z = false;
                }
                message4.destroyTime = zv1Var.getConnectionsManager().getCurrentTime() + i4;
                fc7Var.k.destroyTimeMillis = zv1Var.getConnectionsManager().getCurrentTimeMillis() + (i4 * 1000);
                if (zv1Var.h != null) {
                    zv1Var.getMessagesController().z3(zv1Var.m6, i4, fc7Var.k.random_id);
                    return;
                } else {
                    zv1Var.getMessagesController().A3(zv1Var.m6, fc7Var.i1(), null, i4, 0L, z);
                    return;
                }
            default:
                j41.b0(zv1Var).c(wi6.M0(2131754481, null)).j();
                zv1Var.Za(fc7Var);
                zv1Var.bb(fc7Var);
                return;
        }
    }
}
