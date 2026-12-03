package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class m5a extends t6a {
    public final View R;
    public final TL_stars.TL_starGiftUnique S;
    public final n5a T;

    public m5a(n5a n5aVar, Context context, m6a m6aVar, View view, g6a g6aVar, rtb rtbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(n5aVar.e, context, m6aVar, view, g6aVar, rtbVar);
        this.T = n5aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
