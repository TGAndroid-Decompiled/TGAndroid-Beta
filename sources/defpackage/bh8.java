package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class bh8 extends dmc {
    public final PhotoViewer i0;

    public bh8(PhotoViewer photoViewer, Context context, ff8 ff8Var) {
        super(context, ff8Var);
        this.i0 = photoViewer;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Drawable[] drawableArr = PhotoViewer.e9;
        this.i0.R2();
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            Drawable[] drawableArr = PhotoViewer.e9;
            this.i0.R2();
        }
    }
}
