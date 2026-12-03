package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;
public final class ima extends ClippingImageView {
    public final zla S;

    public ima(Context context, zla zlaVar) {
        super(context);
        this.S = zlaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
