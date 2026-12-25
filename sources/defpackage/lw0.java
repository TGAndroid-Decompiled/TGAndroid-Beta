package defpackage;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class lw0 implements cxc {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public lw0(int i, long j, cxc cxcVar, TLRPC.WallPaper wallPaper) {
        this.d = cxcVar;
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
                gjc gjcVar = (gjc) obj3;
                eq3 eq3Var = (eq3) obj2;
                Boolean bool = (Boolean) obj;
                if (gjcVar != null) {
                    gjcVar.finishFragment();
                    eq3Var.removeSelfFromStack();
                } else {
                    eq3Var.finishFragment();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    if (j >= 0) {
                        TLRPC.User b2 = cq7.w1(i2).b2(Long.valueOf(j));
                        str = lvc.l(b2);
                        user = b2;
                    } else {
                        TLRPC.Chat O0 = cq7.w1(i2).O0(Long.valueOf(-j));
                        if (O0 == null) {
                            str = "";
                            user = O0;
                        } else {
                            str = O0.title;
                            user = O0;
                        }
                    }
                    b61 b0 = b61.b0(T);
                    if (bool.booleanValue()) {
                        i = 2131752931;
                    } else {
                        i = 2131752930;
                    }
                    SpannableStringBuilder W2 = cn.W2(uo6.a0(null, null, i, str));
                    b0.getClass();
                    b0.V(Arrays.asList(user), W2, null, null).k(false);
                    return;
                }
                return;
            case 1:
                cxc cxcVar = (cxc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                ohd ohdVar = (ohd) obj;
                if (ohdVar != null) {
                    cxcVar.a(ohdVar);
                    return;
                }
                tz5 b3 = tz5.b(wallPaper.document);
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.C1 = false;
                Point point = cn.q;
                int min = Math.min(point.x, point.y);
                int max = Math.max(point.x, point.y);
                imageReceiver.c0(b3, (min / cn.p) + "_" + (max / cn.p) + "_f", null, ".jpg", wallPaper, 1);
                imageReceiver.k1 = new gh(cxcVar, this.b, this.c, (byte) 3);
                sz5.z().J(imageReceiver, null);
                return;
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (((Boolean) obj).booleanValue()) {
                    u51 G = j88.h().G(2131623990, 3, uo6.a0(null, null, 2131749472, str2));
                    G.u = true;
                    G.j();
                    return;
                }
                j88.g(j);
                j88.d.remove(j88.a(i2, j));
                j88.c();
                j88.s(2131749432, tL_messageActionStarGiftOnchainOffer.gift);
                return;
        }
    }

    public lw0(gjc gjcVar, eq3 eq3Var, long j, int i) {
        this.d = gjcVar;
        this.e = eq3Var;
        this.c = j;
        this.b = i;
    }

    public lw0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
