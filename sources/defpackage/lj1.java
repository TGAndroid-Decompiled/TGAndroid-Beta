package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class lj1 extends RadialProgressView {
    public final byte O;
    public final Object P;

    public lj1(hs5 hs5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = hs5Var;
    }

    @Override
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                sj8 sj8Var = ((PhotoViewer) this.P).f0;
                if (sj8Var != null) {
                    sj8Var.invalidate();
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
                ((nj1) obj).h.invalidate();
                return;
            case 1:
                super.setAlpha(f);
                ((gh5) obj).e.invalidate();
                return;
            case 2:
                super.setAlpha(f);
                ((uk6) obj).h.invalidate();
                return;
            default:
                super.setAlpha(f);
                sj8 sj8Var = ((PhotoViewer) obj).f0;
                if (sj8Var != null) {
                    sj8Var.invalidate();
                    return;
                }
                return;
        }
    }

    public lj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, nvb nvbVar) {
        super(contextThemeWrapper, nvbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
