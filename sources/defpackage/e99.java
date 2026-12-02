package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class e99 implements qic {
    public final byte a;
    public final r99 b;

    public e99(r99 r99Var, byte b) {
        this.a = b;
        this.b = r99Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        r99 r99Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = r99Var.d;
                r99Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof p99)) {
                    ((p99) view).f(((i99) arrayList.get(S)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof p99) {
                    p99 p99Var = (p99) view;
                    o99 o99Var = p99Var.b;
                    p99Var.O = false;
                    float f2 = 1.0f;
                    o99Var.setAlpha(1.0f);
                    if (r99Var.O0) {
                        float f3 = p99Var.J;
                        if (p99Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        o99Var.setScaleX(f3 * f);
                        float f4 = p99Var.J;
                        if (p99Var.x) {
                            f2 = 0.76f;
                        }
                        o99Var.setScaleY(f4 * f2);
                        return;
                    }
                    p99Var.c();
                    return;
                }
                return;
        }
    }
}
