package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class sc9 implements qmc {
    public final byte a;
    public final gd9 b;

    public sc9(gd9 gd9Var, byte b) {
        this.a = b;
        this.b = gd9Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        gd9 gd9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = gd9Var.d;
                gd9Var.b.getClass();
                int T = RecyclerView.T(view);
                if (T >= 0 && T < arrayList.size() && (view instanceof ed9)) {
                    ((ed9) view).f(((xc9) arrayList.get(T)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof ed9) {
                    ed9 ed9Var = (ed9) view;
                    dd9 dd9Var = ed9Var.b;
                    ed9Var.O = false;
                    float f2 = 1.0f;
                    dd9Var.setAlpha(1.0f);
                    if (gd9Var.O0) {
                        float f3 = ed9Var.J;
                        if (ed9Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        dd9Var.setScaleX(f3 * f);
                        float f4 = ed9Var.J;
                        if (ed9Var.x) {
                            f2 = 0.76f;
                        }
                        dd9Var.setScaleY(f4 * f2);
                        return;
                    }
                    ed9Var.c();
                    return;
                }
                return;
        }
    }
}
