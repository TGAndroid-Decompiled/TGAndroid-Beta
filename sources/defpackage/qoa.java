package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;
public final class qoa extends ClippingImageView {
    public final hoa S;

    public qoa(Context context, hoa hoaVar) {
        super(context);
        this.S = hoaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
