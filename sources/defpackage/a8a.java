package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class a8a extends i9a {
    public final View R;
    public final TL_stars.TL_starGiftUnique S;
    public final b8a T;

    public a8a(b8a b8aVar, Context context, b9a b9aVar, View view, u8a u8aVar, iwb iwbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(b8aVar.e, context, b9aVar, view, u8aVar, iwbVar);
        this.T = b8aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
