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
                grb grbVar = ((o) ((xl5) obj)).Q0;
                if (grbVar != null && grbVar.w()) {
                    grbVar.v();
                    return;
                }
                return;
            default:
                mb4 mb4Var = (mb4) obj;
                float f = mb4Var.S;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < mb4Var.P; i5++) {
                            if (mb4Var.j(i5)) {
                            }
                        }
                        return;
                    }
                    return;
                }
                mb4Var.requestLayout();
                return;
        }
    }
}
