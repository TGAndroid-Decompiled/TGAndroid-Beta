package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;
public final class qna extends ClippingImageView {
    public final hna S;

    public qna(Context context, hna hnaVar) {
        super(context);
        this.S = hnaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
