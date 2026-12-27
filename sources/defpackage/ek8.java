package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class ek8 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        fk8 fk8Var = (fk8) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) lceVar.H;
        s85 s85Var = fk8Var.h;
        o85 o85Var = fk8Var.e;
        fk8Var.a = savedStarGift.gift.id;
        fk8Var.setPadding(0, 0, 0, 0);
        fk8Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        fk8Var.b = (TL_stars.starGiftAttributeBackdrop) sgb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        fk8Var.c = (TL_stars.starGiftAttributePattern) sgb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        o85Var.d(fk8Var.b);
        o85Var.e(fk8Var.c);
        if (s85Var != null) {
            s85Var.setBackdrop(fk8Var.b);
            String concat = "#".concat(qo6.E(savedStarGift.gift.num, ','));
            s85Var.b = concat;
            s85Var.a.h(9, concat, false);
        }
        fk8Var.b(lceVar.e, false);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new fk8(krdVar, context, true);
    }
}
