package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class nh1 implements nhc {
    public final ki1 a;
    public final int b;
    public final View c;

    public nh1(ki1 ki1Var, int i, View view) {
        this.a = ki1Var;
        this.b = i;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
        ki1 ki1Var = this.a;
        int i = ki1Var.V;
        int i2 = this.b;
        if (i2 == i) {
            ki1Var.n = l.longValue();
            ki1Var.g1(true);
        } else if (i2 == ki1Var.d0) {
            ki1Var.x = l.longValue();
            ki1Var.h1();
        } else if (i2 == ki1Var.g0) {
            if (l.longValue() == 0) {
                ki1Var.E = null;
            } else if (tL_starGiftUnique != null) {
                TLRPC.TL_emojiStatusCollectible p0 = fg7.p0(tL_starGiftUnique);
                if (num != null) {
                    p0.flags |= 1;
                    p0.until = num.intValue();
                }
                ki1Var.E = p0;
                ki1Var.s = -1;
                ki1Var.x = 0L;
            } else {
                TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                tL_emojiStatus.document_id = l.longValue();
                if (num != null) {
                    tL_emojiStatus.flags |= 1;
                    tL_emojiStatus.until = num.intValue();
                }
                ki1Var.E = tL_emojiStatus;
            }
            ki1Var.h1();
        }
        ki1Var.d1(true);
        yh1 yh1Var = (yh1) this.c;
        long longValue = l.longValue();
        if (tL_starGiftUnique != null) {
            z = true;
        } else {
            z = false;
        }
        yh1Var.c(longValue, z, true);
        ki1Var.f1(true);
    }
}
