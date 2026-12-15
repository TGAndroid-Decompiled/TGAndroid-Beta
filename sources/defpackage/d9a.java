package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class d9a extends laa {
    public final View R;
    public final TL_stars.TL_starGiftUnique S;
    public final e9a T;

    public d9a(e9a e9aVar, Context context, daa daaVar, View view, x9a x9aVar, cyb cybVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(e9aVar.e, context, daaVar, view, x9aVar, cybVar);
        this.T = e9aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
