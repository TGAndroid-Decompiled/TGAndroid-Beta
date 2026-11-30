package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class s68 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        t68 t68Var = (t68) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) accVar.H;
        lz4 lz4Var = t68Var.h;
        hz4 hz4Var = t68Var.e;
        t68Var.a = savedStarGift.gift.id;
        t68Var.setPadding(0, 0, 0, 0);
        t68Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        t68Var.b = (TL_stars.starGiftAttributeBackdrop) e1b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        t68Var.c = (TL_stars.starGiftAttributePattern) e1b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        hz4Var.d(t68Var.b);
        hz4Var.e(t68Var.c);
        if (lz4Var != null) {
            lz4Var.setBackdrop(t68Var.b);
            String concat = "#".concat(xd6.E(savedStarGift.gift.num, ','));
            lz4Var.b = concat;
            lz4Var.a.h(9, concat, false);
        }
        t68Var.b(accVar.e, false);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new t68(trbVar, context, true);
    }
}
