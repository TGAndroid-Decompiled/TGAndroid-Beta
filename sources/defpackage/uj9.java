package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class uj9 implements yvc {
    public final byte a;
    public final hk9 b;

    public uj9(hk9 hk9Var, byte b) {
        this.a = b;
        this.b = hk9Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        hk9 hk9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = hk9Var.d;
                hk9Var.b.getClass();
                int U = RecyclerView.U(view);
                if (U >= 0 && U < arrayList.size() && (view instanceof fk9)) {
                    ((fk9) view).f(((yj9) arrayList.get(U)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof fk9) {
                    fk9 fk9Var = (fk9) view;
                    ek9 ek9Var = fk9Var.b;
                    fk9Var.R = false;
                    float f2 = 1.0f;
                    ek9Var.setAlpha(1.0f);
                    if (hk9Var.R0) {
                        float f3 = fk9Var.M;
                        if (fk9Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        ek9Var.setScaleX(f3 * f);
                        float f4 = fk9Var.M;
                        if (fk9Var.x) {
                            f2 = 0.76f;
                        }
                        ek9Var.setScaleY(f4 * f2);
                        return;
                    }
                    fk9Var.c();
                    return;
                }
                return;
        }
    }
}
