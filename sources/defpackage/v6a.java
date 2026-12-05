package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class v6a extends c8a {
    public final View R;
    public final TL_stars.TL_starGiftUnique S;
    public final w6a T;

    public v6a(w6a w6aVar, Context context, v7a v7aVar, View view, p7a p7aVar, hvb hvbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(w6aVar.e, context, v7aVar, view, p7aVar, hvbVar);
        this.T = w6aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
