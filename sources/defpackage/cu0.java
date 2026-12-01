package defpackage;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class cu0 implements phc {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public cu0(int i, long j, phc phcVar, TLRPC.WallPaper wallPaper) {
        this.d = phcVar;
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
                t4c t4cVar = (t4c) obj3;
                yk3 yk3Var = (yk3) obj2;
                Boolean bool = (Boolean) obj;
                if (t4cVar != null) {
                    t4cVar.finishFragment();
                    yk3Var.removeSelfFromStack();
                } else {
                    yk3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(j));
                        str = lgc.l(X1);
                        user = X1;
                    } else {
                        TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            user = M0;
                        } else {
                            str = M0.title;
                            user = M0;
                        }
                    }
                    p31 b0 = p31.b0(S);
                    if (bool.booleanValue()) {
                        i = 2131752961;
                    } else {
                        i = 2131752960;
                    }
                    SpannableStringBuilder T2 = gl.T2(ue6.a0(null, null, i, str));
                    b0.getClass();
                    b0.V(Arrays.asList(user), T2, null, null).k(false);
                    return;
                }
                return;
            case 1:
                phc phcVar = (phc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                n0d n0dVar = (n0d) obj;
                if (n0dVar != null) {
                    phcVar.a(n0dVar);
                    return;
                }
                iq5 b2 = iq5.b(wallPaper.document);
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.A1 = false;
                Point point = gl.q;
                int min = Math.min(point.x, point.y);
                int max = Math.max(point.x, point.y);
                imageReceiver.d0(b2, (min / gl.p) + "_" + (max / gl.p) + "_f", null, ".jpg", wallPaper, 1);
                imageReceiver.h1 = new kf(phcVar, this.b, this.c, (byte) 3);
                hq5.z().I(imageReceiver, null);
                return;
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (((Boolean) obj).booleanValue()) {
                    h31 G = zw7.h().G(2131623990, 3, ue6.a0(null, null, 2131749564, str2));
                    G.u = true;
                    G.j();
                    return;
                }
                zw7.g(j);
                zw7.d.remove(zw7.a(i2, j));
                zw7.c();
                zw7.s(2131749524, tL_messageActionStarGiftOnchainOffer.gift);
                return;
        }
    }

    public cu0(t4c t4cVar, yk3 yk3Var, long j, int i) {
        this.d = t4cVar;
        this.e = yk3Var;
        this.c = j;
        this.b = i;
    }

    public cu0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
