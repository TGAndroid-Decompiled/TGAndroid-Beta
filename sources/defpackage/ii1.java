package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ii1 implements xpc {
    public final fj1 a;
    public final int b;
    public final View c;

    public ii1(fj1 fj1Var, int i, View view) {
        this.a = fj1Var;
        this.b = i;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
        fj1 fj1Var = this.a;
        int i = fj1Var.V;
        int i2 = this.b;
        if (i2 == i) {
            fj1Var.n = l.longValue();
            fj1Var.i1(true);
        } else if (i2 == fj1Var.d0) {
            fj1Var.x = l.longValue();
            fj1Var.j1();
        } else if (i2 == fj1Var.g0) {
            if (l.longValue() == 0) {
                fj1Var.E = null;
            } else if (tL_starGiftUnique != null) {
                TLRPC.TL_emojiStatusCollectible p0 = pk7.p0(tL_starGiftUnique);
                if (num != null) {
                    p0.flags |= 1;
                    p0.until = num.intValue();
                }
                fj1Var.E = p0;
                fj1Var.s = -1;
                fj1Var.x = 0L;
            } else {
                TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                tL_emojiStatus.document_id = l.longValue();
                if (num != null) {
                    tL_emojiStatus.flags |= 1;
                    tL_emojiStatus.until = num.intValue();
                }
                fj1Var.E = tL_emojiStatus;
            }
            fj1Var.j1();
        }
        fj1Var.f1(true);
        ti1 ti1Var = (ti1) this.c;
        long longValue = l.longValue();
        if (tL_starGiftUnique != null) {
            z = true;
        } else {
            z = false;
        }
        ti1Var.c(longValue, z, true);
        fj1Var.h1(true);
    }
}
