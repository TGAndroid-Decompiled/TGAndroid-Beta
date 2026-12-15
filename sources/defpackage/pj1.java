package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class pj1 extends RadialProgressView {
    public final byte O;
    public final Object P;

    public pj1(fu5 fu5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = fu5Var;
    }

    @Override
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                ql8 ql8Var = ((PhotoViewer) this.P).f0;
                if (ql8Var != null) {
                    ql8Var.invalidate();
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
                ((sj1) obj).f.invalidate();
                return;
            case 1:
                super.setAlpha(f);
                ((ej5) obj).e.invalidate();
                return;
            case 2:
                super.setAlpha(f);
                ((vm6) obj).h.invalidate();
                return;
            default:
                super.setAlpha(f);
                ql8 ql8Var = ((PhotoViewer) obj).f0;
                if (ql8Var != null) {
                    ql8Var.invalidate();
                    return;
                }
                return;
        }
    }

    public pj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, rxb rxbVar) {
        super(contextThemeWrapper, rxbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
