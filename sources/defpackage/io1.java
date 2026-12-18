package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class io1 implements Runnable {
    public final byte a;
    public final zw1 b;
    public final ug7 c;

    public io1(zw1 zw1Var, ug7 ug7Var, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = ug7Var;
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
        zw1 zw1Var = this.b;
        ug7 ug7Var = this.c;
        switch (b) {
            case 0:
                ug7 ug7Var2 = this.c;
                TLRPC.MessageMedia messageMedia = ug7Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    b22 b22Var = zw1Var.f4;
                    if (b22Var != null) {
                        String str = webPage.url;
                        yh4 yh4Var = b22Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(yh4Var.a) || uptimeMillis - yh4Var.b >= 1000) {
                            yh4Var.a = str;
                            yh4Var.b = uptimeMillis;
                            b22Var.a(ug7Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.L1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.L1.O().k(ug7Var2) == null) {
                        zw1Var.createArticleViewer(false).L(ug7Var2, null, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                zw1 zw1Var2 = this.b;
                zw1Var2.getClass();
                zw1Var2.xb(ug7Var.f1(), 0, true, 0, true, 0, null, null, new jp1(zw1Var2, (byte) 0));
                if (zw1Var2.C6.isEmpty()) {
                    zw1Var2.tc(false);
                    return;
                }
                return;
            case 2:
                zw1Var.getMessagesController().M3(zw1Var.e, zw1Var.f, ug7Var.f1(), true, false, false);
                zw1Var.S3 = null;
                return;
            case 3:
                if (ug7.Q4(ug7Var.k)) {
                    zw1Var.Aa(null, ug7Var);
                    return;
                } else {
                    MediaController.x().Q(ug7Var);
                    return;
                }
            case 4:
                int O1 = ug7Var.O1();
                TLRPC.Message message = ug7Var.k;
                int i5 = message.id;
                long B0 = ug7.B0(message);
                zw1 zw1Var3 = this.b;
                if (B0 == zw1Var3.g7) {
                    i = 1;
                } else {
                    i = 0;
                }
                zw1Var3.xb(O1, i5, true, i, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) ug7Var.k.action).answer.option, null);
                return;
            case 5:
                int O12 = ug7Var.O1();
                TLRPC.Message message2 = ug7Var.k;
                int i6 = message2.id;
                long B02 = ug7.B0(message2);
                zw1 zw1Var4 = this.b;
                if (B02 == zw1Var4.g7) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                zw1Var4.xb(O12, i6, true, i2, false, 0, null, null, null);
                return;
            case 6:
                int O13 = ug7Var.O1();
                TLRPC.Message message3 = ug7Var.k;
                int i7 = message3.id;
                long B03 = ug7.B0(message3);
                zw1 zw1Var5 = this.b;
                if (B03 != zw1Var5.g7) {
                    i4 = 0;
                }
                zw1Var5.l(O13, i7, true, i4, false, 0);
                return;
            case 7:
                TLRPC.Message message4 = ug7Var.k;
                int i8 = message4.ttl;
                if (i8 != Integer.MAX_VALUE) {
                    i3 = i8;
                    z = true;
                } else {
                    i3 = 0;
                    z = false;
                }
                message4.destroyTime = zw1Var.getConnectionsManager().getCurrentTime() + i3;
                ug7Var.k.destroyTimeMillis = zw1Var.getConnectionsManager().getCurrentTimeMillis() + (i3 * 1000);
                if (zw1Var.h != null) {
                    zw1Var.getMessagesController().x3(zw1Var.o6, i3, ug7Var.k.random_id);
                    return;
                } else {
                    zw1Var.getMessagesController().y3(zw1Var.o6, ug7Var.f1(), null, i3, 0L, z);
                    return;
                }
            default:
                d51.b0(zw1Var).c(on6.M0(2131754481, null)).j();
                zw1Var.eb(ug7Var);
                zw1Var.gb(ug7Var);
                return;
        }
    }
}
