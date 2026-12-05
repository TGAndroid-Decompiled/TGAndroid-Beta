package defpackage;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class pu0 implements fkc {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public pu0(int i, long j, fkc fkcVar, TLRPC.WallPaper wallPaper) {
        this.d = fkcVar;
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
                f7c f7cVar = (f7c) obj3;
                rl3 rl3Var = (rl3) obj2;
                Boolean bool = (Boolean) obj;
                if (f7cVar != null) {
                    f7cVar.finishFragment();
                    rl3Var.removeSelfFromStack();
                } else {
                    rl3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(j));
                        str = bjc.l(X1);
                        user = X1;
                    } else {
                        TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            user = M0;
                        } else {
                            str = M0.title;
                            user = M0;
                        }
                    }
                    c41 b0 = c41.b0(S);
                    if (bool.booleanValue()) {
                        i = 2131752961;
                    } else {
                        i = 2131752960;
                    }
                    SpannableStringBuilder U2 = pl.U2(ag6.a0(null, null, i, str));
                    b0.getClass();
                    b0.V(Arrays.asList(user), U2, null, null).k(false);
                    return;
                }
                return;
            case 1:
                fkc fkcVar = (fkc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                c3d c3dVar = (c3d) obj;
                if (c3dVar != null) {
                    fkcVar.a(c3dVar);
                    return;
                }
                lr5 b2 = lr5.b(wallPaper.document);
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.A1 = false;
                Point point = pl.q;
                int min = Math.min(point.x, point.y);
                int max = Math.max(point.x, point.y);
                imageReceiver.d0(b2, (min / pl.p) + "_" + (max / pl.p) + "_f", null, ".jpg", wallPaper, 1);
                imageReceiver.h1 = new tf(fkcVar, this.b, this.c, (byte) 3);
                kr5.z().J(imageReceiver, null);
                return;
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (((Boolean) obj).booleanValue()) {
                    u31 G = cz7.h().G(2131623990, 3, ag6.a0(null, null, 2131749564, str2));
                    G.u = true;
                    G.j();
                    return;
                }
                cz7.g(j);
                cz7.d.remove(cz7.a(i2, j));
                cz7.c();
                cz7.s(2131749524, tL_messageActionStarGiftOnchainOffer.gift);
                return;
        }
    }

    public pu0(f7c f7cVar, rl3 rl3Var, long j, int i) {
        this.d = f7cVar;
        this.e = rl3Var;
        this.c = j;
        this.b = i;
    }

    public pu0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
