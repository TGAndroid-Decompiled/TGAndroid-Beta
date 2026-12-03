package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class fj1 extends RadialProgressView {
    public final byte O;
    public final Object P;

    public fj1(rr5 rr5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = rr5Var;
    }

    @Override
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                ci8 ci8Var = ((PhotoViewer) this.P).f0;
                if (ci8Var != null) {
                    ci8Var.invalidate();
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
                ((rg5) obj).e.invalidate();
                return;
            case 2:
                super.setAlpha(f);
                ((dk6) obj).h.invalidate();
                return;
            default:
                super.setAlpha(f);
                ci8 ci8Var = ((PhotoViewer) obj).f0;
                if (ci8Var != null) {
                    ci8Var.invalidate();
                    return;
                }
                return;
        }
    }

    public fj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, rtb rtbVar) {
        super(contextThemeWrapper, rtbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
