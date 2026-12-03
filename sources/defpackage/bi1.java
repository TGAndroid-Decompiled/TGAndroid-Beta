package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class bi1 implements lic {
    public final yi1 a;
    public final int b;
    public final View c;

    public bi1(yi1 yi1Var, int i, View view) {
        this.a = yi1Var;
        this.b = i;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
        yi1 yi1Var = this.a;
        int i = yi1Var.V;
        int i2 = this.b;
        if (i2 == i) {
            yi1Var.n = l.longValue();
            yi1Var.h1(true);
        } else if (i2 == yi1Var.d0) {
            yi1Var.x = l.longValue();
            yi1Var.i1();
        } else if (i2 == yi1Var.g0) {
            if (l.longValue() == 0) {
                yi1Var.E = null;
            } else if (tL_starGiftUnique != null) {
                TLRPC.TL_emojiStatusCollectible p0 = ah7.p0(tL_starGiftUnique);
                if (num != null) {
                    p0.flags |= 1;
                    p0.until = num.intValue();
                }
                yi1Var.E = p0;
                yi1Var.s = -1;
                yi1Var.x = 0L;
            } else {
                TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                tL_emojiStatus.document_id = l.longValue();
                if (num != null) {
                    tL_emojiStatus.flags |= 1;
                    tL_emojiStatus.until = num.intValue();
                }
                yi1Var.E = tL_emojiStatus;
            }
            yi1Var.i1();
        }
        yi1Var.e1(true);
        mi1 mi1Var = (mi1) this.c;
        long longValue = l.longValue();
        if (tL_starGiftUnique != null) {
            z = true;
        } else {
            z = false;
        }
        mi1Var.c(longValue, z, true);
        yi1Var.g1(true);
    }
}
