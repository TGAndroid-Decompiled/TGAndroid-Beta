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
                che cheVar = ((l) ((kp5) obj)).T0;
                if (cheVar != null && cheVar.w()) {
                    cheVar.v();
                    return;
                }
                return;
            default:
                xd4 xd4Var = (xd4) obj;
                float f = xd4Var.h0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < xd4Var.e0; i5++) {
                            if (xd4Var.p(i5)) {
                            }
                        }
                        return;
                    }
                    return;
                }
                xd4Var.requestLayout();
                return;
        }
    }
}
