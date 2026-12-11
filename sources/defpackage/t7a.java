package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class t7a extends a9a {
    public final View R;
    public final TL_stars.TL_starGiftUnique S;
    public final u7a T;

    public t7a(u7a u7aVar, Context context, t8a t8aVar, View view, n8a n8aVar, ewb ewbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(u7aVar.e, context, t8aVar, view, n8aVar, ewbVar);
        this.T = u7aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
