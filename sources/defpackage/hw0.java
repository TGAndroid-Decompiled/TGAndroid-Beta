package defpackage;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class hw0 implements qhe {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public hw0(int i, long j, qhe qheVar, TLRPC.WallPaper wallPaper) {
        this.d = qheVar;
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
                u3e u3eVar = (u3e) obj3;
                zp3 zp3Var = (zp3) obj2;
                Boolean bool = (Boolean) obj;
                if (u3eVar != null) {
                    u3eVar.finishFragment();
                    zp3Var.removeSelfFromStack();
                } else {
                    zp3Var.finishFragment();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    if (j >= 0) {
                        TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(j));
                        str = zfe.l(b2);
                        user = b2;
                    } else {
                        TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-j));
                        if (O0 == null) {
                            str = "";
                            user = O0;
                        } else {
                            str = O0.title;
                            user = O0;
                        }
                    }
                    x51 b0 = x51.b0(T);
                    if (bool.booleanValue()) {
                        i = 2131752931;
                    } else {
                        i = 2131752930;
                    }
                    SpannableStringBuilder X2 = an.X2(qo6.a0(null, null, i, str));
                    b0.getClass();
                    b0.V(Arrays.asList(user), X2, null, null).k(false);
                    return;
                }
                return;
            case 1:
                qhe qheVar = (qhe) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                f2f f2fVar = (f2f) obj;
                if (f2fVar != null) {
                    qheVar.a(f2fVar);
                    return;
                }
                oz5 b3 = oz5.b(wallPaper.document);
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.C1 = false;
                Point point = an.q;
                int min = Math.min(point.x, point.y);
                int max = Math.max(point.x, point.y);
                imageReceiver.c0(b3, (min / an.p) + "_" + (max / an.p) + "_f", null, ".jpg", wallPaper, 1);
                imageReceiver.k1 = new fh(qheVar, this.b, this.c, (byte) 3);
                nz5.z().J(imageReceiver, null);
                return;
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (((Boolean) obj).booleanValue()) {
                    q51 G = b98.h().G(2131623990, 3, qo6.a0(null, null, 2131749472, str2));
                    G.u = true;
                    G.j();
                    return;
                }
                b98.g(j);
                b98.d.remove(b98.a(i2, j));
                b98.c();
                b98.s(2131749432, tL_messageActionStarGiftOnchainOffer.gift);
                return;
        }
    }

    public hw0(u3e u3eVar, zp3 zp3Var, long j, int i) {
        this.d = u3eVar;
        this.e = zp3Var;
        this.c = j;
        this.b = i;
    }

    public hw0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
