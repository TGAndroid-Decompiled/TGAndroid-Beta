package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class vc9 implements xmc {
    public final byte a;
    public final jd9 b;

    public vc9(jd9 jd9Var, byte b) {
        this.a = b;
        this.b = jd9Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        jd9 jd9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = jd9Var.d;
                jd9Var.b.getClass();
                int T = RecyclerView.T(view);
                if (T >= 0 && T < arrayList.size() && (view instanceof hd9)) {
                    ((hd9) view).f(((ad9) arrayList.get(T)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof hd9) {
                    hd9 hd9Var = (hd9) view;
                    gd9 gd9Var = hd9Var.b;
                    hd9Var.O = false;
                    float f2 = 1.0f;
                    gd9Var.setAlpha(1.0f);
                    if (jd9Var.O0) {
                        float f3 = hd9Var.J;
                        if (hd9Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        gd9Var.setScaleX(f3 * f);
                        float f4 = hd9Var.J;
                        if (hd9Var.x) {
                            f2 = 0.76f;
                        }
                        gd9Var.setScaleY(f4 * f2);
                        return;
                    }
                    hd9Var.c();
                    return;
                }
                return;
        }
    }
}
