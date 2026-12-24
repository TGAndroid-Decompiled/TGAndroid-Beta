package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class ud8 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        vd8 vd8Var = (vd8) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) ykcVar.H;
        v35 v35Var = vd8Var.h;
        r35 r35Var = vd8Var.e;
        vd8Var.a = savedStarGift.gift.id;
        vd8Var.setPadding(0, 0, 0, 0);
        vd8Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        vd8Var.b = (TL_stars.starGiftAttributeBackdrop) a9b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        vd8Var.c = (TL_stars.starGiftAttributePattern) a9b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        r35Var.d(vd8Var.b);
        r35Var.e(vd8Var.c);
        if (v35Var != null) {
            v35Var.setBackdrop(vd8Var.b);
            String concat = "#".concat(wi6.E(savedStarGift.gift.num, ','));
            v35Var.b = concat;
            v35Var.a.h(9, concat, false);
        }
        vd8Var.b(ykcVar.e, false);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new vd8(k0cVar, context, true);
    }
}
