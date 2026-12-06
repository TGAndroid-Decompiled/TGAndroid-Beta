package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class g7a extends n8a {
    public final View R;
    public final TL_stars.TL_starGiftUnique S;
    public final h7a T;

    public g7a(h7a h7aVar, Context context, g8a g8aVar, View view, a8a a8aVar, nvb nvbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(h7aVar.e, context, g8aVar, view, a8aVar, nvbVar);
        this.T = h7aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
