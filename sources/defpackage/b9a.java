package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class b9a extends jaa {
    public final View R;
    public final TL_stars.TL_starGiftUnique S;
    public final c9a T;

    public b9a(c9a c9aVar, Context context, baa baaVar, View view, v9a v9aVar, ayb aybVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(c9aVar.e, context, baaVar, view, v9aVar, aybVar);
        this.T = c9aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
