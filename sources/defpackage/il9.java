package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class il9 implements qhe {
    public final byte a;
    public final vl9 b;

    public il9(vl9 vl9Var, byte b) {
        this.a = b;
        this.b = vl9Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        vl9 vl9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = vl9Var.d;
                vl9Var.b.getClass();
                int U = RecyclerView.U(view);
                if (U >= 0 && U < arrayList.size() && (view instanceof tl9)) {
                    ((tl9) view).f(((ml9) arrayList.get(U)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof tl9) {
                    tl9 tl9Var = (tl9) view;
                    sl9 sl9Var = tl9Var.b;
                    tl9Var.R = false;
                    float f2 = 1.0f;
                    sl9Var.setAlpha(1.0f);
                    if (vl9Var.R0) {
                        float f3 = tl9Var.M;
                        if (tl9Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        sl9Var.setScaleX(f3 * f);
                        float f4 = tl9Var.M;
                        if (tl9Var.x) {
                            f2 = 0.76f;
                        }
                        sl9Var.setScaleY(f4 * f2);
                        return;
                    }
                    tl9Var.c();
                    return;
                }
                return;
        }
    }
}
