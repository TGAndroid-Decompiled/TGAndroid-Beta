package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class n5a extends u6a {
    public final View R;
    public final TL_stars.TL_starGiftUnique S;
    public final o5a T;

    public n5a(o5a o5aVar, Context context, n6a n6aVar, View view, h6a h6aVar, stb stbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(o5aVar.e, context, n6aVar, view, h6aVar, stbVar);
        this.T = o5aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
