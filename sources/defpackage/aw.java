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
                qyb qybVar = ((o) ((up5) obj)).Q0;
                if (qybVar != null && qybVar.w()) {
                    qybVar.v();
                    return;
                }
                return;
            default:
                cd4 cd4Var = (cd4) obj;
                float f = cd4Var.e0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < cd4Var.b0; i5++) {
                            if (cd4Var.p(i5)) {
                            }
                        }
                        return;
                    }
                    return;
                }
                cd4Var.requestLayout();
                return;
        }
    }
}
