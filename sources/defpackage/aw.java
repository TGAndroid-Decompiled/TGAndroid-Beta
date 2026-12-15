package defpackage;

import android.view.View;
import org.telegram.ui.o;
public final class aw implements View.OnScrollChangeListener {
    public final byte a;
    public final Object b;

    public aw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hwb hwbVar = ((o) ((hp5) obj)).Q0;
                if (hwbVar != null && hwbVar.w()) {
                    hwbVar.v();
                    return;
                }
                return;
            default:
                fd4 fd4Var = (fd4) obj;
                float f = fd4Var.d0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < fd4Var.a0; i5++) {
                            if (fd4Var.p(i5)) {
                            }
                        }
                        return;
                    }
                    return;
                }
                fd4Var.requestLayout();
                return;
        }
    }
}
