package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ic9 implements d8f {
    public final byte a;
    public final vc9 b;

    public ic9(vc9 vc9Var, byte b) {
        this.a = b;
        this.b = vc9Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        vc9 vc9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = vc9Var.d;
                vc9Var.b.getClass();
                int U = RecyclerView.U(view);
                if (U >= 0 && U < arrayList.size() && (view instanceof tc9)) {
                    ((tc9) view).f(((mc9) arrayList.get(U)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof tc9) {
                    tc9 tc9Var = (tc9) view;
                    sc9 sc9Var = tc9Var.b;
                    tc9Var.R = false;
                    float f2 = 1.0f;
                    sc9Var.setAlpha(1.0f);
                    if (vc9Var.R0) {
                        float f3 = tc9Var.M;
                        if (tc9Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        sc9Var.setScaleX(f3 * f);
                        float f4 = tc9Var.M;
                        if (tc9Var.x) {
                            f2 = 0.76f;
                        }
                        sc9Var.setScaleY(f4 * f2);
                        return;
                    }
                    tc9Var.c();
                    return;
                }
                return;
        }
    }
}
