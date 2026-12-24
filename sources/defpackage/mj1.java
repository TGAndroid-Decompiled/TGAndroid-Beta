package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class mj1 extends RadialProgressView {
    public final byte O;
    public final Object P;

    public mj1(uu5 uu5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = uu5Var;
    }

    @Override
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                mn8 mn8Var = ((PhotoViewer) this.P).f0;
                if (mn8Var != null) {
                    mn8Var.invalidate();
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
                ((pj1) obj).f.invalidate();
                return;
            case 1:
                super.setAlpha(f);
                ((uj5) obj).e.invalidate();
                return;
            case 2:
                super.setAlpha(f);
                ((nn6) obj).h.invalidate();
                return;
            default:
                super.setAlpha(f);
                mn8 mn8Var = ((PhotoViewer) obj).f0;
                if (mn8Var != null) {
                    mn8Var.invalidate();
                    return;
                }
                return;
        }
    }

    public mj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, k0c k0cVar) {
        super(contextThemeWrapper, k0cVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
