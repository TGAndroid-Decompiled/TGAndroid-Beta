package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;
public final class coa extends ClippingImageView {
    public final tna S;

    public coa(Context context, tna tnaVar) {
        super(context);
        this.S = tnaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
