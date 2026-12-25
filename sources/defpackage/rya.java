package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;
public final class rya extends ClippingImageView {
    public final kya V;

    public rya(Context context, kya kyaVar) {
        super(context);
        this.V = kyaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.V.invalidate();
    }
}
