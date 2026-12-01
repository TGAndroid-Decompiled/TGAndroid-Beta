package defpackage;

import android.view.View;
import org.telegram.ui.o;
public final class cv implements View.OnScrollChangeListener {
    public final byte a;
    public final Object b;

    public cv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                erb erbVar = ((o) ((yl5) obj)).Q0;
                if (erbVar != null && erbVar.w()) {
                    erbVar.v();
                    return;
                }
                return;
            default:
                nb4 nb4Var = (nb4) obj;
                float f = nb4Var.S;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < nb4Var.P; i5++) {
                            if (nb4Var.j(i5)) {
                            }
                        }
                        return;
                    }
                    return;
                }
                nb4Var.requestLayout();
                return;
        }
    }
}
