package defpackage;

import android.view.View;
import org.telegram.ui.o;
public final class cx implements View.OnScrollChangeListener {
    public final byte a;
    public final Object b;

    public cx(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                m6c m6cVar = ((o) ((iv5) obj)).T0;
                if (m6cVar != null && m6cVar.w()) {
                    m6cVar.v();
                    return;
                }
                return;
            default:
                xh4 xh4Var = (xh4) obj;
                float f = xh4Var.h0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < xh4Var.e0; i5++) {
                            if (xh4Var.p(i5)) {
                            }
                        }
                        return;
                    }
                    return;
                }
                xh4Var.requestLayout();
                return;
        }
    }
}
