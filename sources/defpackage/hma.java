package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;
public final class hma extends ClippingImageView {
    public final yla S;

    public hma(Context context, yla ylaVar) {
        super(context);
        this.S = ylaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
