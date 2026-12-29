package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class qi1 implements pbf {
    public final kj1 a;
    public final int b;
    public final View c;

    public qi1(kj1 kj1Var, int i, View view) {
        this.a = kj1Var;
        this.b = i;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
        kj1 kj1Var = this.a;
        int i = kj1Var.Y;
        int i2 = this.b;
        if (i2 == i) {
            kj1Var.n = l.longValue();
            kj1Var.p1(true);
        } else if (i2 == kj1Var.g0) {
            kj1Var.x = l.longValue();
            kj1Var.q1();
        } else if (i2 == kj1Var.j0) {
            if (l.longValue() == 0) {
                kj1Var.H = null;
            } else if (tL_starGiftUnique != null) {
                TLRPC.TL_emojiStatusCollectible q0 = mk7.q0(tL_starGiftUnique);
                if (num != null) {
                    q0.flags |= 1;
                    q0.until = num.intValue();
                }
                kj1Var.H = q0;
                kj1Var.s = -1;
                kj1Var.x = 0L;
            } else {
                TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                tL_emojiStatus.document_id = l.longValue();
                if (num != null) {
                    tL_emojiStatus.flags |= 1;
                    tL_emojiStatus.until = num.intValue();
                }
                kj1Var.H = tL_emojiStatus;
            }
            kj1Var.q1();
        }
        kj1Var.m1(true);
        yi1 yi1Var = (yi1) this.c;
        long longValue = l.longValue();
        if (tL_starGiftUnique != null) {
            z = true;
        } else {
            z = false;
        }
        yi1Var.c(longValue, z, true);
        kj1Var.o1(true);
    }
}
