package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class fj1 extends RadialProgressView {
    public final byte O;
    public final Object P;

    public fj1(as5 as5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = as5Var;
    }

    @Override
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                kj8 kj8Var = ((PhotoViewer) this.P).f0;
                if (kj8Var != null) {
                    kj8Var.invalidate();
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
        byte b = this.O;
        Object obj = this.P;
        switch (b) {
            case 0:
                super.setAlpha(f);
                ((hj1) obj).h.invalidate();
                return;
            case 1:
                super.setAlpha(f);
                ((ah5) obj).e.invalidate();
                return;
            case 2:
                super.setAlpha(f);
                ((pk6) obj).h.invalidate();
                return;
            default:
                super.setAlpha(f);
                kj8 kj8Var = ((PhotoViewer) obj).f0;
                if (kj8Var != null) {
                    kj8Var.invalidate();
                    return;
                }
                return;
        }
    }

    public fj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, hvb hvbVar) {
        super(contextThemeWrapper, hvbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
