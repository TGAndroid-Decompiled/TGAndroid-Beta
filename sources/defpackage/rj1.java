package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class rj1 extends RadialProgressView {
    public final byte R;
    public final Object S;

    public rj1(nu5 nu5Var, Context context, byte b) {
        super(context, null);
        this.R = b;
        this.S = nu5Var;
    }

    @Override
    public final void invalidate() {
        switch (this.R) {
            case 3:
                super.invalidate();
                jl8 jl8Var = ((PhotoViewer) this.S).i0;
                if (jl8Var != null) {
                    jl8Var.invalidate();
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
                ((uj1) obj).f.invalidate();
                return;
            case 1:
                super.setAlpha(f);
                ((nj5) obj).e.invalidate();
                return;
            case 2:
                super.setAlpha(f);
                ((bn6) obj).h.invalidate();
                return;
            default:
                super.setAlpha(f);
                jl8 jl8Var = ((PhotoViewer) obj).i0;
                if (jl8Var != null) {
                    jl8Var.invalidate();
                    return;
                }
                return;
        }
    }

    public rj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, wie wieVar) {
        super(contextThemeWrapper, wieVar);
        this.R = (byte) 3;
        this.S = photoViewer;
    }
}
