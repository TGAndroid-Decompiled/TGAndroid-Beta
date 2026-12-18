package defpackage;

import android.view.View;
import org.telegram.ui.o;
public final class cw implements View.OnScrollChangeListener {
    public final byte a;
    public final Object b;

    public cw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                k4c k4cVar = ((o) ((bu5) obj)).T0;
                if (k4cVar != null && k4cVar.w()) {
                    k4cVar.v();
                    return;
                }
                return;
            default:
                tg4 tg4Var = (tg4) obj;
                float f = tg4Var.g0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < tg4Var.d0; i5++) {
                            if (tg4Var.p(i5)) {
                            }
                        }
                        return;
                    }
                    return;
                }
                tg4Var.requestLayout();
                return;
        }
    }
}
