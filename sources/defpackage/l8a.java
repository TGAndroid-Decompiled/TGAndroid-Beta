package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class l8a extends r9a {
    public final View U;
    public final TL_stars.TL_starGiftUnique V;
    public final m8a W;

    public l8a(m8a m8aVar, Context context, l9a l9aVar, View view, f9a f9aVar, wie wieVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(m8aVar.e, context, l9aVar, view, f9aVar, wieVar);
        this.W = m8aVar;
        this.U = view2;
        this.V = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.W.e.b1 = null;
    }
}
