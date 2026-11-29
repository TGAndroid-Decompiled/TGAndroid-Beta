package defpackage;

import android.view.View;
import org.telegram.ui.o;
public final class dw implements View.OnScrollChangeListener {
    public final byte a;
    public final Object b;

    public dw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cpb cpbVar = ((o) ((rk5) obj)).Q0;
                if (cpbVar != null && cpbVar.w()) {
                    cpbVar.v();
                    return;
                }
                return;
            default:
                ya4 ya4Var = (ya4) obj;
                float f = ya4Var.R;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < ya4Var.O; i5++) {
                            if (ya4Var.i(i5)) {
                            }
                        }
                        return;
                    }
                    return;
                }
                ya4Var.requestLayout();
                return;
        }
    }
}
