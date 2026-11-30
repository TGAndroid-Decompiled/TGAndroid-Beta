package defpackage;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class qt0 implements gfc {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public qt0(int i, long j, gfc gfcVar, TLRPC.WallPaper wallPaper) {
        this.d = gfcVar;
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
                k2c k2cVar = (k2c) obj3;
                dk3 dk3Var = (dk3) obj2;
                Boolean bool = (Boolean) obj;
                if (k2cVar != null) {
                    k2cVar.finishFragment();
                    dk3Var.removeSelfFromStack();
                } else {
                    dk3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(j));
                        str = cec.l(X1);
                        user = X1;
                    } else {
                        TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-j));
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
                    SpannableStringBuilder T2 = gl.T2(sc6.a0(null, null, i, str));
                    b0.getClass();
                    b0.V(Arrays.asList(user), T2, null, null).k(false);
                    return;
                }
                return;
            case 1:
                gfc gfcVar = (gfc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                vxc vxcVar = (vxc) obj;
                if (vxcVar != null) {
                    gfcVar.a(vxcVar);
                    return;
                }
                io5 b2 = io5.b(wallPaper.document);
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.A1 = false;
                Point point = gl.q;
                int min = Math.min(point.x, point.y);
                int max = Math.max(point.x, point.y);
                imageReceiver.d0(b2, (min / gl.p) + "_" + (max / gl.p) + "_f", null, ".jpg", wallPaper, 1);
                imageReceiver.h1 = new kf(gfcVar, this.b, this.c, (byte) 3);
                ho5.z().I(imageReceiver, null);
                return;
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (((Boolean) obj).booleanValue()) {
                    w21 G = qu7.h().G(2131623990, 3, sc6.a0(null, null, 2131749564, str2));
                    G.u = true;
                    G.j();
                    return;
                }
                qu7.g(j);
                qu7.d.remove(qu7.a(i2, j));
                qu7.c();
                qu7.s(2131749524, tL_messageActionStarGiftOnchainOffer.gift);
                return;
        }
    }

    public qt0(k2c k2cVar, dk3 dk3Var, long j, int i) {
        this.d = k2cVar;
        this.e = dk3Var;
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
