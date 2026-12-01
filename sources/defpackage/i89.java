package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class i89 implements phc {
    public final byte a;
    public final w89 b;

    public i89(w89 w89Var, byte b) {
        this.a = b;
        this.b = w89Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        w89 w89Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = w89Var.d;
                w89Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof u89)) {
                    ((u89) view).f(((m89) arrayList.get(S)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof u89) {
                    u89 u89Var = (u89) view;
                    t89 t89Var = u89Var.b;
                    u89Var.O = false;
                    float f2 = 1.0f;
                    t89Var.setAlpha(1.0f);
                    if (w89Var.O0) {
                        float f3 = u89Var.J;
                        if (u89Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        t89Var.setScaleX(f3 * f);
                        float f4 = u89Var.J;
                        if (u89Var.x) {
                            f2 = 0.76f;
                        }
                        t89Var.setScaleY(f4 * f2);
                        return;
                    }
                    u89Var.c();
                    return;
                }
                return;
        }
    }
}
