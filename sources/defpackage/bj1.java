package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class bj1 extends RadialProgressView {
    public final byte R;
    public final Object S;

    public bj1(gr5 gr5Var, Context context, byte b) {
        super(context, null);
        this.R = b;
        this.S = gr5Var;
    }

    @Override
    public final void invalidate() {
        switch (this.R) {
            case 3:
                super.invalidate();
                gi8 gi8Var = ((PhotoViewer) this.S).i0;
                if (gi8Var != null) {
                    gi8Var.invalidate();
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
                ((ej1) obj).f.invalidate();
                return;
            case 1:
                super.setAlpha(f);
                ((qg5) obj).e.invalidate();
                return;
            case 2:
                super.setAlpha(f);
                ((gk6) obj).h.invalidate();
                return;
            default:
                super.setAlpha(f);
                gi8 gi8Var = ((PhotoViewer) obj).i0;
                if (gi8Var != null) {
                    gi8Var.invalidate();
                    return;
                }
                return;
        }
    }

    public bj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, wue wueVar) {
        super(contextThemeWrapper, wueVar);
        this.R = (byte) 3;
        this.S = photoViewer;
    }
}
