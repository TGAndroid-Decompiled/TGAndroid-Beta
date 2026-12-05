package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ma9 implements fkc {
    public final byte a;
    public final za9 b;

    public ma9(za9 za9Var, byte b) {
        this.a = b;
        this.b = za9Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        za9 za9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = za9Var.d;
                za9Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof xa9)) {
                    ((xa9) view).f(((qa9) arrayList.get(S)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof xa9) {
                    xa9 xa9Var = (xa9) view;
                    wa9 wa9Var = xa9Var.b;
                    xa9Var.O = false;
                    float f2 = 1.0f;
                    wa9Var.setAlpha(1.0f);
                    if (za9Var.O0) {
                        float f3 = xa9Var.J;
                        if (xa9Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        wa9Var.setScaleX(f3 * f);
                        float f4 = xa9Var.J;
                        if (xa9Var.x) {
                            f2 = 0.76f;
                        }
                        wa9Var.setScaleY(f4 * f2);
                        return;
                    }
                    xa9Var.c();
                    return;
                }
                return;
        }
    }
}
