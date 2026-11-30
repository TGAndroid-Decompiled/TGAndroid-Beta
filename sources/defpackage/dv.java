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
                ypb ypbVar = ((o) ((al5) obj)).Q0;
                if (ypbVar != null && ypbVar.w()) {
                    ypbVar.v();
                    return;
                }
                return;
            default:
                ra4 ra4Var = (ra4) obj;
                float f = ra4Var.S;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < ra4Var.P; i5++) {
                            if (ra4Var.j(i5)) {
                            }
                        }
                        return;
                    }
                    return;
                }
                ra4Var.requestLayout();
                return;
        }
    }
}
