package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class v78 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        w78 w78Var = (w78) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) fdcVar.H;
        i05 i05Var = w78Var.h;
        e05 e05Var = w78Var.e;
        w78Var.a = savedStarGift.gift.id;
        w78Var.setPadding(0, 0, 0, 0);
        w78Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        w78Var.b = (TL_stars.starGiftAttributeBackdrop) i2b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        w78Var.c = (TL_stars.starGiftAttributePattern) i2b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        e05Var.d(w78Var.b);
        e05Var.e(w78Var.c);
        if (i05Var != null) {
            i05Var.setBackdrop(w78Var.b);
            String concat = "#".concat(ve6.E(savedStarGift.gift.num, ','));
            i05Var.b = concat;
            i05Var.a.h(9, concat, false);
        }
        w78Var.b(fdcVar.e, false);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new w78(ysbVar, context, true);
    }
}
