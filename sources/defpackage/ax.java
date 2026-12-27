package defpackage;

import android.view.View;
import org.telegram.ui.o;
public final class ax implements View.OnScrollChangeListener {
    public final byte a;
    public final Object b;

    public ax(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qpd qpdVar = ((o) ((zu5) obj)).T0;
                if (qpdVar != null && qpdVar.w()) {
                    qpdVar.v();
                    return;
                }
                return;
            default:
                qh4 qh4Var = (qh4) obj;
                float f = qh4Var.h0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < qh4Var.e0; i5++) {
                            if (qh4Var.p(i5)) {
                            }
                        }
                        return;
                    }
                    return;
                }
                qh4Var.requestLayout();
                return;
        }
    }
}
