package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class mha extends tia {
    public final View U;
    public final TL_stars.TL_starGiftUnique V;
    public final nha W;

    public mha(nha nhaVar, Context context, nia niaVar, View view, gia giaVar, z6c z6cVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(nhaVar.e, context, niaVar, view, giaVar, z6cVar);
        this.W = nhaVar;
        this.U = view2;
        this.V = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.W.e.b1 = null;
    }
}
