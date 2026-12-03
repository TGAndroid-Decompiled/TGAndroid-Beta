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
                yrb yrbVar = ((o) ((rm5) obj)).Q0;
                if (yrbVar != null && yrbVar.w()) {
                    yrbVar.v();
                    return;
                }
                return;
            default:
                gc4 gc4Var = (gc4) obj;
                float f = gc4Var.T;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < gc4Var.Q; i5++) {
                            if (gc4Var.l(i5)) {
                            }
                        }
                        return;
                    }
                    return;
                }
                gc4Var.requestLayout();
                return;
        }
    }
}
