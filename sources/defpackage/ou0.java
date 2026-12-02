package defpackage;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ou0 implements qic {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public ou0(int i, long j, qic qicVar, TLRPC.WallPaper wallPaper) {
        this.d = qicVar;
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
                r5c r5cVar = (r5c) obj3;
                rl3 rl3Var = (rl3) obj2;
                Boolean bool = (Boolean) obj;
                if (r5cVar != null) {
                    r5cVar.finishFragment();
                    rl3Var.removeSelfFromStack();
                } else {
                    rl3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = zg7.s1(i2).X1(Long.valueOf(j));
                        str = mhc.l(X1);
                        user = X1;
                    } else {
                        TLRPC.Chat M0 = zg7.s1(i2).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            user = M0;
                        } else {
                            str = M0.title;
                            user = M0;
                        }
                    }
                    b41 b0 = b41.b0(S);
                    if (bool.booleanValue()) {
                        i = 2131752961;
                    } else {
                        i = 2131752960;
                    }
                    SpannableStringBuilder T2 = ol.T2(pf6.a0(null, null, i, str));
                    b0.getClass();
                    b0.V(Arrays.asList(user), T2, null, null).k(false);
                    return;
                }
                return;
            case 1:
                qic qicVar = (qic) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                m1d m1dVar = (m1d) obj;
                if (m1dVar != null) {
                    qicVar.a(m1dVar);
                    return;
                }
                dr5 b2 = dr5.b(wallPaper.document);
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.A1 = false;
                Point point = ol.q;
                int min = Math.min(point.x, point.y);
                int max = Math.max(point.x, point.y);
                imageReceiver.d0(b2, (min / ol.p) + "_" + (max / ol.p) + "_f", null, ".jpg", wallPaper, 1);
                imageReceiver.h1 = new sf(qicVar, this.b, this.c, (byte) 3);
                cr5.z().J(imageReceiver, null);
                return;
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (((Boolean) obj).booleanValue()) {
                    t31 G = tx7.h().G(2131623990, 3, pf6.a0(null, null, 2131749564, str2));
                    G.u = true;
                    G.j();
                    return;
                }
                tx7.g(j);
                tx7.d.remove(tx7.a(i2, j));
                tx7.c();
                tx7.s(2131749524, tL_messageActionStarGiftOnchainOffer.gift);
                return;
        }
    }

    public ou0(r5c r5cVar, rl3 rl3Var, long j, int i) {
        this.d = r5cVar;
        this.e = rl3Var;
        this.c = j;
        this.b = i;
    }

    public ou0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
