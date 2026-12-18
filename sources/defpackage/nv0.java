package defpackage;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class nv0 implements yvc {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public nv0(int i, long j, yvc yvcVar, TLRPC.WallPaper wallPaper) {
        this.d = yvcVar;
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
                lic licVar = (lic) obj3;
                bp3 bp3Var = (bp3) obj2;
                Boolean bool = (Boolean) obj;
                if (licVar != null) {
                    licVar.finishFragment();
                    bp3Var.removeSelfFromStack();
                } else {
                    bp3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(j));
                        str = muc.l(X1);
                        user = X1;
                    } else {
                        TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            user = M0;
                        } else {
                            str = M0.title;
                            user = M0;
                        }
                    }
                    d51 b0 = d51.b0(S);
                    if (bool.booleanValue()) {
                        i = 2131752963;
                    } else {
                        i = 2131752962;
                    }
                    SpannableStringBuilder V2 = cm.V2(on6.a0(null, null, i, str));
                    b0.getClass();
                    b0.V(Arrays.asList(user), V2, null, null).k(false);
                    return;
                }
                return;
            case 1:
                yvc yvcVar = (yvc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                jgd jgdVar = (jgd) obj;
                if (jgdVar != null) {
                    yvcVar.a(jgdVar);
                    return;
                }
                qy5 b2 = qy5.b(wallPaper.document);
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.C1 = false;
                Point point = cm.q;
                int min = Math.min(point.x, point.y);
                int max = Math.max(point.x, point.y);
                imageReceiver.c0(b2, (min / cm.p) + "_" + (max / cm.p) + "_f", null, ".jpg", wallPaper, 1);
                imageReceiver.k1 = new gg(yvcVar, this.b, this.c, (byte) 3);
                py5.z().J(imageReceiver, null);
                return;
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (((Boolean) obj).booleanValue()) {
                    w41 G = r78.h().G(2131623990, 3, on6.a0(null, null, 2131749515, str2));
                    G.u = true;
                    G.j();
                    return;
                }
                r78.g(j);
                r78.d.remove(r78.a(i2, j));
                r78.c();
                r78.s(2131749475, tL_messageActionStarGiftOnchainOffer.gift);
                return;
        }
    }

    public nv0(lic licVar, bp3 bp3Var, long j, int i) {
        this.d = licVar;
        this.e = bp3Var;
        this.c = j;
        this.b = i;
    }

    public nv0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
