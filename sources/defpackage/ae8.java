package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class ae8 extends x5b {
    public final PhotoViewer c;

    public ae8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.c = photoViewer;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.c.h0.invalidate();
    }
}
