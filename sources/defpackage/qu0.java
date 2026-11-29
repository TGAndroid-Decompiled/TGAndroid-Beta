package defpackage;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class qu0 implements rfc {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public qu0(int i, long j, rfc rfcVar, TLRPC.WallPaper wallPaper) {
        this.d = rfcVar;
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
                u2c u2cVar = (u2c) obj3;
                bl3 bl3Var = (bl3) obj2;
                Boolean bool = (Boolean) obj;
                if (u2cVar != null) {
                    u2cVar.finishFragment();
                    bl3Var.removeSelfFromStack();
                } else {
                    bl3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(j));
                        str = nec.l(Y1);
                        user = Y1;
                    } else {
                        TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-j));
                        if (N0 == null) {
                            str = "";
                            user = N0;
                        } else {
                            str = N0.title;
                            user = N0;
                        }
                    }
                    d41 b0 = d41.b0(S);
                    if (bool.booleanValue()) {
                        i = 2131752937;
                    } else {
                        i = 2131752936;
                    }
                    SpannableStringBuilder S2 = hm.S2(nd6.a0(null, null, i, str));
                    b0.getClass();
                    b0.V(Arrays.asList(user), S2, null, null).k(false);
                    return;
                }
                return;
            case 1:
                rfc rfcVar = (rfc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                fyc fycVar = (fyc) obj;
                if (fycVar != null) {
                    rfcVar.a(fycVar);
                    return;
                }
                ep5 b2 = ep5.b(wallPaper.document);
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.A1 = false;
                Point point = hm.q;
                int min = Math.min(point.x, point.y);
                int max = Math.max(point.x, point.y);
                imageReceiver.d0(b2, (min / hm.p) + "_" + (max / hm.p) + "_f", null, ".jpg", wallPaper, 1);
                imageReceiver.h1 = new lg(rfcVar, this.b, this.c, (byte) 3);
                dp5.z().I(imageReceiver, null);
                return;
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (((Boolean) obj).booleanValue()) {
                    v31 G = av7.h().G(2131623990, 3, nd6.a0(null, null, 2131749540, str2));
                    G.u = true;
                    G.j();
                    return;
                }
                av7.g(j);
                av7.d.remove(av7.a(i2, j));
                av7.c();
                av7.s(2131749500, tL_messageActionStarGiftOnchainOffer.gift);
                return;
        }
    }

    public qu0(u2c u2cVar, bl3 bl3Var, long j, int i) {
        this.d = u2cVar;
        this.e = bl3Var;
        this.c = j;
        this.b = i;
    }

    public qu0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
