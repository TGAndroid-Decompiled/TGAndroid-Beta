package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class gl1 extends RadialProgressView {
    public final byte R;
    public final Object S;

    public gl1(h06 h06Var, Context context, byte b) {
        super(context, null);
        this.R = b;
        this.S = h06Var;
    }

    @Override
    public final void invalidate() {
        switch (this.R) {
            case 3:
                super.invalidate();
                ys8 ys8Var = ((PhotoViewer) this.S).i0;
                if (ys8Var != null) {
                    ys8Var.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        byte b = this.R;
        Object obj = this.S;
        switch (b) {
            case 0:
                super.setAlpha(f);
                ((jl1) obj).f.invalidate();
                return;
            case 1:
                super.setAlpha(f);
                ((fp5) obj).e.invalidate();
                return;
            case 2:
                super.setAlpha(f);
                ((nt6) obj).h.invalidate();
                return;
            default:
                super.setAlpha(f);
                ys8 ys8Var = ((PhotoViewer) obj).i0;
                if (ys8Var != null) {
                    ys8Var.invalidate();
                    return;
                }
                return;
        }
    }

    public gl1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, z6c z6cVar) {
        super(contextThemeWrapper, z6cVar);
        this.R = (byte) 3;
        this.S = photoViewer;
    }
}
