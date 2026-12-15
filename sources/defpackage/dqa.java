package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;
public final class dqa extends ClippingImageView {
    public final upa S;

    public dqa(Context context, upa upaVar) {
        super(context);
        this.S = upaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
