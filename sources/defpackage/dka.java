package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;
public final class dka extends ClippingImageView {
    public final yja V;

    public dka(Context context, yja yjaVar) {
        super(context);
        this.V = yjaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.V.invalidate();
    }
}
