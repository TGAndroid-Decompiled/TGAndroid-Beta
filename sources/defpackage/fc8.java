package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class fc8 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        gc8 gc8Var = (gc8) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) kicVar.H;
        n35 n35Var = gc8Var.h;
        j35 j35Var = gc8Var.e;
        gc8Var.a = savedStarGift.gift.id;
        gc8Var.setPadding(0, 0, 0, 0);
        gc8Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        gc8Var.b = (TL_stars.starGiftAttributeBackdrop) g7b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        gc8Var.c = (TL_stars.starGiftAttributePattern) g7b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        j35Var.e(gc8Var.b);
        j35Var.f(gc8Var.c);
        if (n35Var != null) {
            n35Var.setBackdrop(gc8Var.b);
            String concat = "#".concat(ki6.E(savedStarGift.gift.num, ','));
            n35Var.b = concat;
            n35Var.a.h(9, concat, false);
        }
        gc8Var.b(kicVar.e, false);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new gc8(cybVar, context, true);
    }
}
