package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;
public final class asa extends ClippingImageView {
    public final tra S;

    public asa(Context context, tra traVar) {
        super(context);
        this.S = traVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
