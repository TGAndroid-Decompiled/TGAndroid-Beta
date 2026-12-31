package defpackage;

import android.view.View;
import org.telegram.ui.l;
public final class lw implements View.OnScrollChangeListener {
    public final byte a;
    public final Object b;

    public lw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ate ateVar = ((l) ((gm5) obj)).T0;
                if (ateVar != null && ateVar.w()) {
                    ateVar.v();
                    return;
                }
                return;
            default:
                xb4 xb4Var = (xb4) obj;
                float f = xb4Var.h0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < xb4Var.e0; i5++) {
                            if (xb4Var.p(i5)) {
                            }
                        }
                        return;
                    }
                    return;
                }
                xb4Var.requestLayout();
                return;
        }
    }
}
