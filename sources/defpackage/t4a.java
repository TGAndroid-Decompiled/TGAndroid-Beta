package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class t4a extends a6a {
    public final View R;
    public final TL_stars.TL_starGiftUnique S;
    public final u4a T;

    public t4a(u4a u4aVar, Context context, t5a t5aVar, View view, n5a n5aVar, vsb vsbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(u4aVar.e, context, t5aVar, view, n5aVar, vsbVar);
        this.T = u4aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
