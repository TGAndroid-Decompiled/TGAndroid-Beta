package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class nia extends tja {
    public final View U;
    public final TL_stars.TL_starGiftUnique V;
    public final oia W;

    public nia(oia oiaVar, Context context, nja njaVar, View view, hja hjaVar, h8c h8cVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(oiaVar.e, context, njaVar, view, hjaVar, h8cVar);
        this.W = oiaVar;
        this.U = view2;
        this.V = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.W.e.b1 = null;
    }
}
