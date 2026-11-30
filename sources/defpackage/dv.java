package defpackage;

import android.view.View;
import org.telegram.ui.o;
public final class dv implements View.OnScrollChangeListener {
    public final byte a;
    public final Object b;

    public dv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qob qobVar = ((o) ((wj5) obj)).Q0;
                if (qobVar != null && qobVar.w()) {
                    qobVar.v();
                    return;
                }
                return;
            default:
                la4 la4Var = (la4) obj;
                float f = la4Var.S;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < la4Var.P; i5++) {
                            if (la4Var.j(i5)) {
                            }
                        }
                        return;
                    }
                    return;
                }
                la4Var.requestLayout();
                return;
        }
    }
}
