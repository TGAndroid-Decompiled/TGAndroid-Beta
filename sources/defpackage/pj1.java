package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class pj1 extends RadialProgressView {
    public final byte O;
    public final Object P;

    public pj1(hu5 hu5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = hu5Var;
    }

    @Override
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                tl8 tl8Var = ((PhotoViewer) this.P).f0;
                if (tl8Var != null) {
                    tl8Var.invalidate();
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
                ((gj5) obj).e.invalidate();
                return;
            case 2:
                super.setAlpha(f);
                ((xm6) obj).h.invalidate();
                return;
            default:
                super.setAlpha(f);
                tl8 tl8Var = ((PhotoViewer) obj).f0;
                if (tl8Var != null) {
                    tl8Var.invalidate();
                    return;
                }
                return;
        }
    }

    public pj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, yxb yxbVar) {
        super(contextThemeWrapper, yxbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
