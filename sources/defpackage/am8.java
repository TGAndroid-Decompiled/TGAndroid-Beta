package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class am8 extends veb {
    public final PhotoViewer c;

    public am8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.c = photoViewer;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.c.h0.invalidate();
    }
}
