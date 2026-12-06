package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class va9 implements mkc {
    public final byte a;
    public final ib9 b;

    public va9(ib9 ib9Var, byte b) {
        this.a = b;
        this.b = ib9Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        ib9 ib9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = ib9Var.d;
                ib9Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof gb9)) {
                    ((gb9) view).f(((za9) arrayList.get(S)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof gb9) {
                    gb9 gb9Var = (gb9) view;
                    fb9 fb9Var = gb9Var.b;
                    gb9Var.O = false;
                    float f2 = 1.0f;
                    fb9Var.setAlpha(1.0f);
                    if (ib9Var.O0) {
                        float f3 = gb9Var.J;
                        if (gb9Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        fb9Var.setScaleX(f3 * f);
                        float f4 = gb9Var.J;
                        if (gb9Var.x) {
                            f2 = 0.76f;
                        }
                        fb9Var.setScaleY(f4 * f2);
                        return;
                    }
                    gb9Var.c();
                    return;
                }
                return;
        }
    }
}
