package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;
public final class iza extends ClippingImageView {
    public final bza V;

    public iza(Context context, bza bzaVar) {
        super(context);
        this.V = bzaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.V.invalidate();
    }
}
