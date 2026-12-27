package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class cl1 extends RadialProgressView {
    public final byte R;
    public final Object S;

    public cl1(d06 d06Var, Context context, byte b) {
        super(context, null);
        this.R = b;
        this.S = d06Var;
    }

    @Override
    public final void invalidate() {
        switch (this.R) {
            case 3:
                super.invalidate();
                ut8 ut8Var = ((PhotoViewer) this.S).i0;
                if (ut8Var != null) {
                    ut8Var.invalidate();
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
                ((fl1) obj).f.invalidate();
                return;
            case 1:
                super.setAlpha(f);
                ((ap5) obj).e.invalidate();
                return;
            case 2:
                super.setAlpha(f);
                ((jt6) obj).h.invalidate();
                return;
            default:
                super.setAlpha(f);
                ut8 ut8Var = ((PhotoViewer) obj).i0;
                if (ut8Var != null) {
                    ut8Var.invalidate();
                    return;
                }
                return;
        }
    }

    public cl1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, krd krdVar) {
        super(contextThemeWrapper, krdVar);
        this.R = (byte) 3;
        this.S = photoViewer;
    }
}
