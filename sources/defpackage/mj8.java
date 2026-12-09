package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class mj8 extends mbb {
    public final PhotoViewer c;

    public mj8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.c = photoViewer;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.c.h0.invalidate();
    }
}
