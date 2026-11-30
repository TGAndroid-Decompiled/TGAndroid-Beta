package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;
public final class mka extends ClippingImageView {
    public final dka S;

    public mka(Context context, dka dkaVar) {
        super(context);
        this.S = dkaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
