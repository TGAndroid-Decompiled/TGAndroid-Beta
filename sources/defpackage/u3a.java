package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class u3a extends b5a {
    public final View R;
    public final TL_stars.TL_starGiftUnique S;
    public final v3a T;

    public u3a(v3a v3aVar, Context context, u4a u4aVar, View view, o4a o4aVar, trb trbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(v3aVar.e, context, u4aVar, view, o4aVar, trbVar);
        this.T = v3aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
