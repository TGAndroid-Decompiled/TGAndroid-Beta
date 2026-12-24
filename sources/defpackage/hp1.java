package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class hp1 implements Runnable {
    public final byte a;
    public final yx1 b;
    public final fi7 c;

    public hp1(yx1 yx1Var, fi7 fi7Var, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = fi7Var;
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
        yx1 yx1Var = this.b;
        fi7 fi7Var = this.c;
        switch (b) {
            case 0:
                fi7 fi7Var2 = this.c;
                TLRPC.MessageMedia messageMedia = fi7Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    y22 y22Var = yx1Var.g4;
                    if (y22Var != null) {
                        String str = webPage.url;
                        dj4 dj4Var = y22Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(dj4Var.a) || uptimeMillis - dj4Var.b >= 1000) {
                            dj4Var.a = str;
                            dj4Var.b = uptimeMillis;
                            y22Var.a(fi7Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.O1;
                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.O1.P().k(fi7Var2) == null) {
                        yx1Var.createArticleViewer(false).L(fi7Var2, null, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                yx1 yx1Var2 = this.b;
                yx1Var2.getClass();
                yx1Var2.Ab(fi7Var.i1(), 0, true, 0, true, 0, null, null, new hq1(yx1Var2, (byte) 1));
                if (yx1Var2.D6.isEmpty()) {
                    yx1Var2.yc(false);
                    return;
                }
                return;
            case 2:
                yx1Var.getMessagesController().Q3(yx1Var.e, yx1Var.f, fi7Var.i1(), true, false, false);
                yx1Var.T3 = null;
                return;
            case 3:
                if (fi7.X4(fi7Var.k)) {
                    yx1Var.Da(null, fi7Var);
                    return;
                } else {
                    MediaController.x().Q(fi7Var);
                    return;
                }
            case 4:
                int R1 = fi7Var.R1();
                TLRPC.Message message = fi7Var.k;
                int i5 = message.id;
                long E0 = fi7.E0(message);
                yx1 yx1Var3 = this.b;
                if (E0 == yx1Var3.h7) {
                    i = 1;
                } else {
                    i = 0;
                }
                yx1Var3.Ab(R1, i5, true, i, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) fi7Var.k.action).answer.option, null);
                return;
            case 5:
                int R12 = fi7Var.R1();
                TLRPC.Message message2 = fi7Var.k;
                int i6 = message2.id;
                long E02 = fi7.E0(message2);
                yx1 yx1Var4 = this.b;
                if (E02 == yx1Var4.h7) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                yx1Var4.Ab(R12, i6, true, i2, false, 0, null, null, null);
                return;
            case 6:
                int R13 = fi7Var.R1();
                TLRPC.Message message3 = fi7Var.k;
                int i7 = message3.id;
                long E03 = fi7.E0(message3);
                yx1 yx1Var5 = this.b;
                if (E03 == yx1Var5.h7) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                yx1Var5.l(R13, i7, true, i3, false, 0);
                return;
            case 7:
                TLRPC.Message message4 = fi7Var.k;
                int i8 = message4.ttl;
                if (i8 != Integer.MAX_VALUE) {
                    i4 = i8;
                    z = true;
                } else {
                    i4 = 0;
                    z = false;
                }
                message4.destroyTime = yx1Var.getConnectionsManager().getCurrentTime() + i4;
                fi7Var.k.destroyTimeMillis = yx1Var.getConnectionsManager().getCurrentTimeMillis() + (i4 * 1000);
                if (yx1Var.h != null) {
                    yx1Var.getMessagesController().B3(yx1Var.p6, i4, fi7Var.k.random_id);
                    return;
                } else {
                    yx1Var.getMessagesController().C3(yx1Var.p6, fi7Var.i1(), null, i4, 0L, z);
                    return;
                }
            default:
                d61.b0(yx1Var).c(xo6.M0(2131754481, null)).j();
                yx1Var.hb(fi7Var);
                yx1Var.jb(fi7Var);
                return;
        }
    }
}
