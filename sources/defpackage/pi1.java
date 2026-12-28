package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class pi1 implements y7f {
    public final jj1 a;
    public final int b;
    public final View c;

    public pi1(jj1 jj1Var, int i, View view) {
        this.a = jj1Var;
        this.b = i;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
        jj1 jj1Var = this.a;
        int i = jj1Var.Y;
        int i2 = this.b;
        if (i2 == i) {
            jj1Var.n = l.longValue();
            jj1Var.p1(true);
        } else if (i2 == jj1Var.g0) {
            jj1Var.x = l.longValue();
            jj1Var.q1();
        } else if (i2 == jj1Var.j0) {
            if (l.longValue() == 0) {
                jj1Var.H = null;
            } else if (tL_starGiftUnique != null) {
                TLRPC.TL_emojiStatusCollectible q0 = gj7.q0(tL_starGiftUnique);
                if (num != null) {
                    q0.flags |= 1;
                    q0.until = num.intValue();
                }
                jj1Var.H = q0;
                jj1Var.s = -1;
                jj1Var.x = 0L;
            } else {
                TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                tL_emojiStatus.document_id = l.longValue();
                if (num != null) {
                    tL_emojiStatus.flags |= 1;
                    tL_emojiStatus.until = num.intValue();
                }
                jj1Var.H = tL_emojiStatus;
            }
            jj1Var.q1();
        }
        jj1Var.m1(true);
        xi1 xi1Var = (xi1) this.c;
        long longValue = l.longValue();
        if (tL_starGiftUnique != null) {
            z = true;
        } else {
            z = false;
        }
        xi1Var.c(longValue, z, true);
        jj1Var.o1(true);
    }
}
