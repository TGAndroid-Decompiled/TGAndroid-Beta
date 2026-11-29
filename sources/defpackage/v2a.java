package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class v2a extends c4a {
    public final View R;
    public final TL_stars.TL_starGiftUnique S;
    public final w2a T;

    public v2a(w2a w2aVar, Context context, v3a v3aVar, View view, p3a p3aVar, wqb wqbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(w2aVar.e, context, v3aVar, view, p3aVar, wqbVar);
        this.T = w2aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
