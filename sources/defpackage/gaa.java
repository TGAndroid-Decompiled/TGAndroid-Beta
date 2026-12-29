package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class gaa extends mba {
    public final View U;
    public final TL_stars.TL_starGiftUnique V;
    public final haa W;

    public gaa(haa haaVar, Context context, gba gbaVar, View view, aba abaVar, ule uleVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(haaVar.e, context, gbaVar, view, abaVar, uleVar);
        this.W = haaVar;
        this.U = view2;
        this.V = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.W.e.b1 = null;
    }
}
