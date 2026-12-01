package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class si1 extends RadialProgressView {
    public final byte O;
    public final Object P;

    public si1(xq5 xq5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = xq5Var;
    }

    @Override
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                nh8 nh8Var = ((PhotoViewer) this.P).f0;
                if (nh8Var != null) {
                    nh8Var.invalidate();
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
                ((ui1) obj).h.invalidate();
                return;
            case 1:
                super.setAlpha(f);
                ((xf5) obj).e.invalidate();
                return;
            case 2:
                super.setAlpha(f);
                ((jj6) obj).h.invalidate();
                return;
            default:
                super.setAlpha(f);
                nh8 nh8Var = ((PhotoViewer) obj).f0;
                if (nh8Var != null) {
                    nh8Var.invalidate();
                    return;
                }
                return;
        }
    }

    public si1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, atb atbVar) {
        super(contextThemeWrapper, atbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
