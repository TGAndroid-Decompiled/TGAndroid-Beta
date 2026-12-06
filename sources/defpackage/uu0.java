package defpackage;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class uu0 implements mkc {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public uu0(int i, long j, mkc mkcVar, TLRPC.WallPaper wallPaper) {
        this.d = mkcVar;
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
                l7c l7cVar = (l7c) obj3;
                xl3 xl3Var = (xl3) obj2;
                Boolean bool = (Boolean) obj;
                if (l7cVar != null) {
                    l7cVar.finishFragment();
                    xl3Var.removeSelfFromStack();
                } else {
                    xl3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(j));
                        str = ijc.l(X1);
                        user = X1;
                    } else {
                        TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            user = M0;
                        } else {
                            str = M0.title;
                            user = M0;
                        }
                    }
                    h41 b0 = h41.b0(S);
                    if (bool.booleanValue()) {
                        i = 2131752962;
                    } else {
                        i = 2131752961;
                    }
                    SpannableStringBuilder U2 = ul.U2(fg6.a0(null, null, i, str));
                    b0.getClass();
                    b0.V(Arrays.asList(user), U2, null, null).k(false);
                    return;
                }
                return;
            case 1:
                mkc mkcVar = (mkc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                j3d j3dVar = (j3d) obj;
                if (j3dVar != null) {
                    mkcVar.a(j3dVar);
                    return;
                }
                sr5 b2 = sr5.b(wallPaper.document);
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.A1 = false;
                Point point = ul.q;
                int min = Math.min(point.x, point.y);
                int max = Math.max(point.x, point.y);
                imageReceiver.d0(b2, (min / ul.p) + "_" + (max / ul.p) + "_f", null, ".jpg", wallPaper, 1);
                imageReceiver.h1 = new zf(mkcVar, this.b, this.c, (byte) 3);
                rr5.z().J(imageReceiver, null);
                return;
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (((Boolean) obj).booleanValue()) {
                    z31 G = jz7.h().G(2131623990, 3, fg6.a0(null, null, 2131749565, str2));
                    G.u = true;
                    G.j();
                    return;
                }
                jz7.g(j);
                jz7.d.remove(jz7.a(i2, j));
                jz7.c();
                jz7.s(2131749525, tL_messageActionStarGiftOnchainOffer.gift);
                return;
        }
    }

    public uu0(l7c l7cVar, xl3 xl3Var, long j, int i) {
        this.d = l7cVar;
        this.e = xl3Var;
        this.c = j;
        this.b = i;
    }

    public uu0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
