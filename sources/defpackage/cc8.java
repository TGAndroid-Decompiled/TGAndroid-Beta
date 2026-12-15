package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class cc8 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        dc8 dc8Var = (dc8) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) gicVar.H;
        k35 k35Var = dc8Var.h;
        g35 g35Var = dc8Var.e;
        dc8Var.a = savedStarGift.gift.id;
        dc8Var.setPadding(0, 0, 0, 0);
        dc8Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        dc8Var.b = (TL_stars.starGiftAttributeBackdrop) d7b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        dc8Var.c = (TL_stars.starGiftAttributePattern) d7b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        g35Var.e(dc8Var.b);
        g35Var.f(dc8Var.c);
        if (k35Var != null) {
            k35Var.setBackdrop(dc8Var.b);
            String concat = "#".concat(hi6.E(savedStarGift.gift.num, ','));
            k35Var.b = concat;
            k35Var.a.h(9, concat, false);
        }
        dc8Var.b(gicVar.e, false);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new dc8(yxbVar, context, true);
    }
}
