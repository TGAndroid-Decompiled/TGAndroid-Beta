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
                f5c f5cVar = ((o) ((ev5) obj)).T0;
                if (f5cVar != null && f5cVar.w()) {
                    f5cVar.v();
                    return;
                }
                return;
            default:
                vh4 vh4Var = (vh4) obj;
                float f = vh4Var.h0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < vh4Var.e0; i5++) {
                            if (vh4Var.p(i5)) {
                            }
                        }
                        return;
                    }
                    return;
                }
                vh4Var.requestLayout();
                return;
        }
    }
}
