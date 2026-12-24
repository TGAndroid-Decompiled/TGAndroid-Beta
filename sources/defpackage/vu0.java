package defpackage;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class vu0 implements cqc {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public vu0(int i, long j, cqc cqcVar, TLRPC.WallPaper wallPaper) {
        this.d = cqcVar;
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
                scc sccVar = (scc) obj3;
                om3 om3Var = (om3) obj2;
                Boolean bool = (Boolean) obj;
                if (sccVar != null) {
                    sccVar.finishFragment();
                    om3Var.removeSelfFromStack();
                } else {
                    om3Var.finishFragment();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    if (j >= 0) {
                        TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(j));
                        str = moc.l(Z1);
                        user = Z1;
                    } else {
                        TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            user = M0;
                        } else {
                            str = M0.title;
                            user = M0;
                        }
                    }
                    j41 b0 = j41.b0(T);
                    if (bool.booleanValue()) {
                        i = 2131752963;
                    } else {
                        i = 2131752962;
                    }
                    SpannableStringBuilder W2 = bm.W2(wi6.a0(null, null, i, str));
                    b0.getClass();
                    b0.V(Arrays.asList(user), W2, null, null).k(false);
                    return;
                }
                return;
            case 1:
                cqc cqcVar = (cqc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                i9d i9dVar = (i9d) obj;
                if (i9dVar != null) {
                    cqcVar.a(i9dVar);
                    return;
                }
                gu5 b2 = gu5.b(wallPaper.document);
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.z1 = false;
                Point point = bm.q;
                int min = Math.min(point.x, point.y);
                int max = Math.max(point.x, point.y);
                imageReceiver.b0(b2, (min / bm.p) + "_" + (max / bm.p) + "_f", null, ".jpg", wallPaper, 1);
                imageReceiver.h1 = new fg(cqcVar, this.b, this.c, (byte) 3);
                fu5.z().J(imageReceiver, null);
                return;
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (((Boolean) obj).booleanValue()) {
                    b41 G = t28.h().G(2131623990, 3, wi6.a0(null, null, 2131749502, str2));
                    G.u = true;
                    G.j();
                    return;
                }
                t28.g(j);
                t28.d.remove(t28.a(i2, j));
                t28.c();
                t28.s(2131749462, tL_messageActionStarGiftOnchainOffer.gift);
                return;
        }
    }

    public vu0(scc sccVar, om3 om3Var, long j, int i) {
        this.d = sccVar;
        this.e = om3Var;
        this.c = j;
        this.b = i;
    }

    public vu0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
