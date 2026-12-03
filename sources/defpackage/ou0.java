package defpackage;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ou0 implements pic {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public ou0(int i, long j, pic picVar, TLRPC.WallPaper wallPaper) {
        this.d = picVar;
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
                q5c q5cVar = (q5c) obj3;
                rl3 rl3Var = (rl3) obj2;
                Boolean bool = (Boolean) obj;
                if (q5cVar != null) {
                    q5cVar.finishFragment();
                    rl3Var.removeSelfFromStack();
                } else {
                    rl3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = yg7.s1(i2).X1(Long.valueOf(j));
                        str = lhc.l(X1);
                        user = X1;
                    } else {
                        TLRPC.Chat M0 = yg7.s1(i2).M0(Long.valueOf(-j));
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
                    SpannableStringBuilder T2 = ol.T2(of6.a0(null, null, i, str));
                    b0.getClass();
                    b0.V(Arrays.asList(user), T2, null, null).k(false);
                    return;
                }
                return;
            case 1:
                pic picVar = (pic) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                l1d l1dVar = (l1d) obj;
                if (l1dVar != null) {
                    picVar.a(l1dVar);
                    return;
                }
                cr5 b2 = cr5.b(wallPaper.document);
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.A1 = false;
                Point point = ol.q;
                int min = Math.min(point.x, point.y);
                int max = Math.max(point.x, point.y);
                imageReceiver.d0(b2, (min / ol.p) + "_" + (max / ol.p) + "_f", null, ".jpg", wallPaper, 1);
                imageReceiver.h1 = new sf(picVar, this.b, this.c, (byte) 3);
                br5.z().J(imageReceiver, null);
                return;
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (((Boolean) obj).booleanValue()) {
                    t31 G = sx7.h().G(2131623990, 3, of6.a0(null, null, 2131749564, str2));
                    G.u = true;
                    G.j();
                    return;
                }
                sx7.g(j);
                sx7.d.remove(sx7.a(i2, j));
                sx7.c();
                sx7.s(2131749524, tL_messageActionStarGiftOnchainOffer.gift);
                return;
        }
    }

    public ou0(q5c q5cVar, rl3 rl3Var, long j, int i) {
        this.d = q5cVar;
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
