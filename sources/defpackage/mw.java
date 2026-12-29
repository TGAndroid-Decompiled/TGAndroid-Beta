package defpackage;

import android.view.View;
import org.telegram.ui.l;
public final class mw implements View.OnScrollChangeListener {
    public final byte a;
    public final Object b;

    public mw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yje yjeVar = ((l) ((mp5) obj)).T0;
                if (yjeVar != null && yjeVar.w()) {
                    yjeVar.v();
                    return;
                }
                return;
            default:
                yd4 yd4Var = (yd4) obj;
                float f = yd4Var.h0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < yd4Var.e0; i5++) {
                            if (yd4Var.p(i5)) {
                            }
                        }
                        return;
                    }
                    return;
                }
                yd4Var.requestLayout();
                return;
        }
    }
}
