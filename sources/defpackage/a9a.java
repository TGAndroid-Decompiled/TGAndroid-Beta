package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class a9a extends iaa {
    public final View R;
    public final TL_stars.TL_starGiftUnique S;
    public final b9a T;

    public a9a(b9a b9aVar, Context context, aaa aaaVar, View view, u9a u9aVar, yxb yxbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(b9aVar.e, context, aaaVar, view, u9aVar, yxbVar);
        this.T = b9aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
