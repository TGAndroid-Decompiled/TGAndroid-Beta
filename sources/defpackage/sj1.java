package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class sj1 extends RadialProgressView {
    public final byte R;
    public final Object S;

    public sj1(pu5 pu5Var, Context context, byte b) {
        super(context, null);
        this.R = b;
        this.S = pu5Var;
    }

    @Override
    public final void invalidate() {
        switch (this.R) {
            case 3:
                super.invalidate();
                bn8 bn8Var = ((PhotoViewer) this.S).i0;
                if (bn8Var != null) {
                    bn8Var.invalidate();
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
                ((vj1) obj).f.invalidate();
                return;
            case 1:
                super.setAlpha(f);
                ((pj5) obj).e.invalidate();
                return;
            case 2:
                super.setAlpha(f);
                ((xn6) obj).h.invalidate();
                return;
            default:
                super.setAlpha(f);
                bn8 bn8Var = ((PhotoViewer) obj).i0;
                if (bn8Var != null) {
                    bn8Var.invalidate();
                    return;
                }
                return;
        }
    }

    public sj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, ule uleVar) {
        super(contextThemeWrapper, uleVar);
        this.R = (byte) 3;
        this.S = photoViewer;
    }
}
