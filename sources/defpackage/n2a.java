package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class n2a extends u3a {
    public final View R;
    public final TL_stars.TL_starGiftUnique S;
    public final o2a T;

    public n2a(o2a o2aVar, Context context, n3a n3aVar, View view, h3a h3aVar, kqb kqbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(o2aVar.e, context, n3aVar, view, h3aVar, kqbVar);
        this.T = o2aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
