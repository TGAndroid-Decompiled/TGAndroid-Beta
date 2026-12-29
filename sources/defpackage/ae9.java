package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ae9 implements ubf {
    public final byte a;
    public final ne9 b;

    public ae9(ne9 ne9Var, byte b) {
        this.a = b;
        this.b = ne9Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        ne9 ne9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = ne9Var.d;
                ne9Var.b.getClass();
                int U = RecyclerView.U(view);
                if (U >= 0 && U < arrayList.size() && (view instanceof le9)) {
                    ((le9) view).f(((ee9) arrayList.get(U)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof le9) {
                    le9 le9Var = (le9) view;
                    ke9 ke9Var = le9Var.b;
                    le9Var.R = false;
                    float f2 = 1.0f;
                    ke9Var.setAlpha(1.0f);
                    if (ne9Var.R0) {
                        float f3 = le9Var.M;
                        if (le9Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        ke9Var.setScaleX(f3 * f);
                        float f4 = le9Var.M;
                        if (le9Var.x) {
                            f2 = 0.76f;
                        }
                        ke9Var.setScaleY(f4 * f2);
                        return;
                    }
                    le9Var.c();
                    return;
                }
                return;
        }
    }
}
