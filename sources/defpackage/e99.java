package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class e99 implements qic {
    public final byte a;
    public final s99 b;

    public e99(s99 s99Var, byte b) {
        this.a = b;
        this.b = s99Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        s99 s99Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = s99Var.d;
                s99Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof q99)) {
                    ((q99) view).f(((i99) arrayList.get(S)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof q99) {
                    q99 q99Var = (q99) view;
                    p99 p99Var = q99Var.b;
                    q99Var.O = false;
                    float f2 = 1.0f;
                    p99Var.setAlpha(1.0f);
                    if (s99Var.O0) {
                        float f3 = q99Var.J;
                        if (q99Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        p99Var.setScaleX(f3 * f);
                        float f4 = q99Var.J;
                        if (q99Var.x) {
                            f2 = 0.76f;
                        }
                        p99Var.setScaleY(f4 * f2);
                        return;
                    }
                    q99Var.c();
                    return;
                }
                return;
        }
    }
}
