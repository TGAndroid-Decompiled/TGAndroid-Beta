package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;
public final class rza extends ClippingImageView {
    public final kza V;

    public rza(Context context, kza kzaVar) {
        super(context);
        this.V = kzaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.V.invalidate();
    }
}
