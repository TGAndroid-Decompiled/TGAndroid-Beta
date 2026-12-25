package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class bk1 implements xwc {
    public final yk1 a;
    public final int b;
    public final View c;

    public bk1(yk1 yk1Var, int i, View view) {
        this.a = yk1Var;
        this.b = i;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
        yk1 yk1Var = this.a;
        int i = yk1Var.Y;
        int i2 = this.b;
        if (i2 == i) {
            yk1Var.n = l.longValue();
            yk1Var.p1(true);
        } else if (i2 == yk1Var.g0) {
            yk1Var.x = l.longValue();
            yk1Var.q1();
        } else if (i2 == yk1Var.j0) {
            if (l.longValue() == 0) {
                yk1Var.H = null;
            } else if (tL_starGiftUnique != null) {
                TLRPC.TL_emojiStatusCollectible q0 = cq7.q0(tL_starGiftUnique);
                if (num != null) {
                    q0.flags |= 1;
                    q0.until = num.intValue();
                }
                yk1Var.H = q0;
                yk1Var.s = -1;
                yk1Var.x = 0L;
            } else {
                TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                tL_emojiStatus.document_id = l.longValue();
                if (num != null) {
                    tL_emojiStatus.flags |= 1;
                    tL_emojiStatus.until = num.intValue();
                }
                yk1Var.H = tL_emojiStatus;
            }
            yk1Var.q1();
        }
        yk1Var.m1(true);
        mk1 mk1Var = (mk1) this.c;
        long longValue = l.longValue();
        if (tL_starGiftUnique != null) {
            z = true;
        } else {
            z = false;
        }
        mk1Var.c(longValue, z, true);
        yk1Var.o1(true);
    }
}
