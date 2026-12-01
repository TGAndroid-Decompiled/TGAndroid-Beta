package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;
public final class pla extends ClippingImageView {
    public final gla S;

    public pla(Context context, gla glaVar) {
        super(context);
        this.S = glaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
