package defpackage;

import android.view.View;
import org.telegram.ui.o;
public final class qv implements View.OnScrollChangeListener {
    public final byte a;
    public final Object b;

    public qv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mtb mtbVar = ((o) ((an5) obj)).Q0;
                if (mtbVar != null && mtbVar.w()) {
                    mtbVar.v();
                    return;
                }
                return;
            default:
                ic4 ic4Var = (ic4) obj;
                float f = ic4Var.d0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < ic4Var.a0; i5++) {
                            if (ic4Var.p(i5)) {
                            }
                        }
                        return;
                    }
                    return;
                }
                ic4Var.requestLayout();
                return;
        }
    }
}
