package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;
public final class aya extends ClippingImageView {
    public final txa V;

    public aya(Context context, txa txaVar) {
        super(context);
        this.V = txaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.V.invalidate();
    }
}
