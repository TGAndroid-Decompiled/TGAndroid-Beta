package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class sg8 extends u8b {
    public final PhotoViewer c;

    public sg8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.c = photoViewer;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.c.h0.invalidate();
    }
}
