package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class s78 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        t78 t78Var = (t78) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) cdcVar.H;
        h05 h05Var = t78Var.h;
        d05 d05Var = t78Var.e;
        t78Var.a = savedStarGift.gift.id;
        t78Var.setPadding(0, 0, 0, 0);
        t78Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        t78Var.b = (TL_stars.starGiftAttributeBackdrop) f2b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        t78Var.c = (TL_stars.starGiftAttributePattern) f2b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        d05Var.d(t78Var.b);
        d05Var.e(t78Var.c);
        if (h05Var != null) {
            h05Var.setBackdrop(t78Var.b);
            String concat = "#".concat(ue6.E(savedStarGift.gift.num, ','));
            h05Var.b = concat;
            h05Var.a.h(9, concat, false);
        }
        t78Var.b(cdcVar.e, false);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new t78(vsbVar, context, true);
    }
}
