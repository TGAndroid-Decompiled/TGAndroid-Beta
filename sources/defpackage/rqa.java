package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;
public final class rqa extends ClippingImageView {
    public final kqa V;

    public rqa(Context context, kqa kqaVar) {
        super(context);
        this.V = kqaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.V.invalidate();
    }
}
