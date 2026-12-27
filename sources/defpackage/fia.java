package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class fia extends lja {
    public final View U;
    public final TL_stars.TL_starGiftUnique V;
    public final gia W;

    public fia(gia giaVar, Context context, fja fjaVar, View view, zia ziaVar, krd krdVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(giaVar.e, context, fjaVar, view, ziaVar, krdVar);
        this.W = giaVar;
        this.U = view2;
        this.V = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.W.e.b1 = null;
    }
}
