package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class gi1 extends RadialProgressView {
    public final byte O;
    public final Object P;

    public gi1(bq5 bq5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = bq5Var;
    }

    @Override
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                ig8 ig8Var = ((PhotoViewer) this.P).f0;
                if (ig8Var != null) {
                    ig8Var.invalidate();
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
                ((ii1) obj).h.invalidate();
                return;
            case 1:
                super.setAlpha(f);
                ((ze5) obj).e.invalidate();
                return;
            case 2:
                super.setAlpha(f);
                ((mi6) obj).h.invalidate();
                return;
            default:
                super.setAlpha(f);
                ig8 ig8Var = ((PhotoViewer) obj).f0;
                if (ig8Var != null) {
                    ig8Var.invalidate();
                    return;
                }
                return;
        }
    }

    public gi1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, trb trbVar) {
        super(contextThemeWrapper, trbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
