package defpackage;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class mw0 implements kyc {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public mw0(int i, long j, kyc kycVar, TLRPC.WallPaper wallPaper) {
        this.d = kycVar;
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
                qkc qkcVar = (qkc) obj3;
                gq3 gq3Var = (gq3) obj2;
                Boolean bool = (Boolean) obj;
                if (qkcVar != null) {
                    qkcVar.finishFragment();
                    gq3Var.removeSelfFromStack();
                } else {
                    gq3Var.finishFragment();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    if (j >= 0) {
                        TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(j));
                        str = uwc.l(a2);
                        user = a2;
                    } else {
                        TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-j));
                        if (N0 == null) {
                            str = "";
                            user = N0;
                        } else {
                            str = N0.title;
                            user = N0;
                        }
                    }
                    d61 b0 = d61.b0(T);
                    if (bool.booleanValue()) {
                        i = 2131752931;
                    } else {
                        i = 2131752930;
                    }
                    SpannableStringBuilder W2 = cn.W2(xo6.a0(null, null, i, str));
                    b0.getClass();
                    b0.V(Arrays.asList(user), W2, null, null).k(false);
                    return;
                }
                return;
            case 1:
                kyc kycVar = (kyc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                xid xidVar = (xid) obj;
                if (xidVar != null) {
                    kycVar.a(xidVar);
                    return;
                }
                xz5 b2 = xz5.b(wallPaper.document);
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.C1 = false;
                Point point = cn.q;
                int min = Math.min(point.x, point.y);
                int max = Math.max(point.x, point.y);
                imageReceiver.c0(b2, (min / cn.p) + "_" + (max / cn.p) + "_f", null, ".jpg", wallPaper, 1);
                imageReceiver.k1 = new gh(kycVar, this.b, this.c, (byte) 3);
                wz5.z().J(imageReceiver, null);
                return;
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (((Boolean) obj).booleanValue()) {
                    w51 G = g98.h().G(2131623990, 3, xo6.a0(null, null, 2131749469, str2));
                    G.u = true;
                    G.j();
                    return;
                }
                g98.g(j);
                g98.d.remove(g98.a(i2, j));
                g98.c();
                g98.s(2131749429, tL_messageActionStarGiftOnchainOffer.gift);
                return;
        }
    }

    public mw0(qkc qkcVar, gq3 gq3Var, long j, int i) {
        this.d = qkcVar;
        this.e = gq3Var;
        this.c = j;
        this.b = i;
    }

    public mw0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
