package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class gh8 extends xof {
    public final PhotoViewer l0;

    public gh8(PhotoViewer photoViewer, Context context, lf8 lf8Var) {
        super(context, lf8Var);
        this.l0 = photoViewer;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Drawable[] drawableArr = PhotoViewer.m9;
        this.l0.T2();
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            Drawable[] drawableArr = PhotoViewer.m9;
            this.l0.T2();
        }
    }
}
