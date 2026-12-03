package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class d99 implements pic {
    public final byte a;
    public final q99 b;

    public d99(q99 q99Var, byte b) {
        this.a = b;
        this.b = q99Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        q99 q99Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = q99Var.d;
                q99Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof o99)) {
                    ((o99) view).f(((h99) arrayList.get(S)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof o99) {
                    o99 o99Var = (o99) view;
                    n99 n99Var = o99Var.b;
                    o99Var.O = false;
                    float f2 = 1.0f;
                    n99Var.setAlpha(1.0f);
                    if (q99Var.O0) {
                        float f3 = o99Var.J;
                        if (o99Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        n99Var.setScaleX(f3 * f);
                        float f4 = o99Var.J;
                        if (o99Var.x) {
                            f2 = 0.76f;
                        }
                        n99Var.setScaleY(f4 * f2);
                        return;
                    }
                    o99Var.c();
                    return;
                }
                return;
        }
    }
}
