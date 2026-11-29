package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class ej1 extends RadialProgressView {
    public final byte O;
    public final Object P;

    public ej1(tp5 tp5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = tp5Var;
    }

    @Override
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                kf8 kf8Var = ((PhotoViewer) this.P).f0;
                if (kf8Var != null) {
                    kf8Var.invalidate();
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
                ((gj1) obj).h.invalidate();
                return;
            case 1:
                super.setAlpha(f);
                ((re5) obj).e.invalidate();
                return;
            case 2:
                super.setAlpha(f);
                ((di6) obj).h.invalidate();
                return;
            default:
                super.setAlpha(f);
                kf8 kf8Var = ((PhotoViewer) obj).f0;
                if (kf8Var != null) {
                    kf8Var.invalidate();
                    return;
                }
                return;
        }
    }

    public ej1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, wqb wqbVar) {
        super(contextThemeWrapper, wqbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
