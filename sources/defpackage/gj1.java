package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class gj1 extends RadialProgressView {
    public final byte O;
    public final Object P;

    public gj1(tr5 tr5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = tr5Var;
    }

    @Override
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                di8 di8Var = ((PhotoViewer) this.P).f0;
                if (di8Var != null) {
                    di8Var.invalidate();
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
                ((ij1) obj).h.invalidate();
                return;
            case 1:
                super.setAlpha(f);
                ((tg5) obj).e.invalidate();
                return;
            case 2:
                super.setAlpha(f);
                ((fk6) obj).h.invalidate();
                return;
            default:
                super.setAlpha(f);
                di8 di8Var = ((PhotoViewer) obj).f0;
                if (di8Var != null) {
                    di8Var.invalidate();
                    return;
                }
                return;
        }
    }

    public gj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, stb stbVar) {
        super(contextThemeWrapper, stbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
