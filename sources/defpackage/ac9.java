package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ac9 implements glc {
    public final byte a;
    public final nc9 b;

    public ac9(nc9 nc9Var, byte b) {
        this.a = b;
        this.b = nc9Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        nc9 nc9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = nc9Var.d;
                nc9Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof lc9)) {
                    ((lc9) view).f(((ec9) arrayList.get(S)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof lc9) {
                    lc9 lc9Var = (lc9) view;
                    kc9 kc9Var = lc9Var.b;
                    lc9Var.O = false;
                    float f2 = 1.0f;
                    kc9Var.setAlpha(1.0f);
                    if (nc9Var.O0) {
                        float f3 = lc9Var.J;
                        if (lc9Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        kc9Var.setScaleX(f3 * f);
                        float f4 = lc9Var.J;
                        if (lc9Var.x) {
                            f2 = 0.76f;
                        }
                        kc9Var.setScaleY(f4 * f2);
                        return;
                    }
                    lc9Var.c();
                    return;
                }
                return;
        }
    }
}
