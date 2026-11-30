package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;
public final class gja extends ClippingImageView {
    public final xia S;

    public gja(Context context, xia xiaVar) {
        super(context);
        this.S = xiaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
