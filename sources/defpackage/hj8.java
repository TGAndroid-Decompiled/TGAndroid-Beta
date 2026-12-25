package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class hj8 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ij8 ij8Var = (ij8) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) yrcVar.H;
        v85 v85Var = ij8Var.h;
        r85 r85Var = ij8Var.e;
        ij8Var.a = savedStarGift.gift.id;
        ij8Var.setPadding(0, 0, 0, 0);
        ij8Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        ij8Var.b = (TL_stars.starGiftAttributeBackdrop) zfb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        ij8Var.c = (TL_stars.starGiftAttributePattern) zfb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        r85Var.d(ij8Var.b);
        r85Var.e(ij8Var.c);
        if (v85Var != null) {
            v85Var.setBackdrop(ij8Var.b);
            String concat = "#".concat(uo6.E(savedStarGift.gift.num, ','));
            v85Var.b = concat;
            v85Var.a.h(9, concat, false);
        }
        ij8Var.b(yrcVar.e, false);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new ij8(z6cVar, context, true);
    }
}
