package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;
public final class gma extends ClippingImageView {
    public final xla S;

    public gma(Context context, xla xlaVar) {
        super(context);
        this.S = xlaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
