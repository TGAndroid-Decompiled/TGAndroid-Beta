package defpackage;

import android.view.View;
import org.telegram.ui.o;
public final class pv implements View.OnScrollChangeListener {
    public final byte a;
    public final Object b;

    public pv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zrb zrbVar = ((o) ((sm5) obj)).Q0;
                if (zrbVar != null && zrbVar.w()) {
                    zrbVar.v();
                    return;
                }
                return;
            default:
                hc4 hc4Var = (hc4) obj;
                float f = hc4Var.T;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < hc4Var.Q; i5++) {
                            if (hc4Var.l(i5)) {
                            }
                        }
                        return;
                    }
                    return;
                }
                hc4Var.requestLayout();
                return;
        }
    }
}
