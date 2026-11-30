package defpackage;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class qt0 implements ngc {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public qt0(int i, long j, ngc ngcVar, TLRPC.WallPaper wallPaper) {
        this.d = ngcVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    @Override
    public final void a(Object obj) {
        String str;
        TLRPC.User user;
        int i;
        byte b = this.a;
        int i2 = this.b;
        long j = this.c;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                r3c r3cVar = (r3c) obj3;
                gk3 gk3Var = (gk3) obj2;
                Boolean bool = (Boolean) obj;
                if (r3cVar != null) {
                    r3cVar.finishFragment();
                    gk3Var.removeSelfFromStack();
                } else {
                    gk3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(j));
                        str = jfc.l(X1);
                        user = X1;
                    } else {
                        TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            user = M0;
                        } else {
                            str = M0.title;
                            user = M0;
                        }
                    }
                    e31 b0 = e31.b0(S);
                    if (bool.booleanValue()) {
                        i = 2131752961;
                    } else {
                        i = 2131752960;
                    }
                    SpannableStringBuilder T2 = hl.T2(xd6.a0(null, null, i, str));
                    b0.getClass();
                    b0.V(Arrays.asList(user), T2, null, null).k(false);
                    return;
                }
                return;
            case 1:
                ngc ngcVar = (ngc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                nzc nzcVar = (nzc) obj;
                if (nzcVar != null) {
                    ngcVar.a(nzcVar);
                    return;
                }
                mp5 b2 = mp5.b(wallPaper.document);
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.A1 = false;
                Point point = hl.q;
                int min = Math.min(point.x, point.y);
                int max = Math.max(point.x, point.y);
                imageReceiver.d0(b2, (min / hl.p) + "_" + (max / hl.p) + "_f", null, ".jpg", wallPaper, 1);
                imageReceiver.h1 = new lf(ngcVar, this.b, this.c, (byte) 3);
                lp5.z().I(imageReceiver, null);
                return;
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (((Boolean) obj).booleanValue()) {
                    w21 G = yv7.h().G(2131623990, 3, xd6.a0(null, null, 2131749564, str2));
                    G.u = true;
                    G.j();
                    return;
                }
                yv7.g(j);
                yv7.d.remove(yv7.a(i2, j));
                yv7.c();
                yv7.s(2131749524, tL_messageActionStarGiftOnchainOffer.gift);
                return;
        }
    }

    public qt0(r3c r3cVar, gk3 gk3Var, long j, int i) {
        this.d = r3cVar;
        this.e = gk3Var;
        this.c = j;
        this.b = i;
    }

    public qt0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
