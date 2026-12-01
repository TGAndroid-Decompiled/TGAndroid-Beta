package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;
public final class sla extends ClippingImageView {
    public final jla S;

    public sla(Context context, jla jlaVar) {
        super(context);
        this.S = jlaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
