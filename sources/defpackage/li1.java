package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class li1 implements xmc {
    public final ij1 a;
    public final int b;
    public final View c;

    public li1(ij1 ij1Var, int i, View view) {
        this.a = ij1Var;
        this.b = i;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
        ij1 ij1Var = this.a;
        int i = ij1Var.V;
        int i2 = this.b;
        if (i2 == i) {
            ij1Var.n = l.longValue();
            ij1Var.i1(true);
        } else if (i2 == ij1Var.d0) {
            ij1Var.x = l.longValue();
            ij1Var.j1();
        } else if (i2 == ij1Var.g0) {
            if (l.longValue() == 0) {
                ij1Var.E = null;
            } else if (tL_starGiftUnique != null) {
                TLRPC.TL_emojiStatusCollectible p0 = oj7.p0(tL_starGiftUnique);
                if (num != null) {
                    p0.flags |= 1;
                    p0.until = num.intValue();
                }
                ij1Var.E = p0;
                ij1Var.s = -1;
                ij1Var.x = 0L;
            } else {
                TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                tL_emojiStatus.document_id = l.longValue();
                if (num != null) {
                    tL_emojiStatus.flags |= 1;
                    tL_emojiStatus.until = num.intValue();
                }
                ij1Var.E = tL_emojiStatus;
            }
            ij1Var.j1();
        }
        ij1Var.f1(true);
        wi1 wi1Var = (wi1) this.c;
        long longValue = l.longValue();
        if (tL_starGiftUnique != null) {
            z = true;
        } else {
            z = false;
        }
        wi1Var.c(longValue, z, true);
        ij1Var.h1(true);
    }
}
