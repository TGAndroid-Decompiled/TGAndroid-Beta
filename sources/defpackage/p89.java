package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class p89 implements yjf {
    public final byte a;
    public final c99 b;

    public p89(c99 c99Var, byte b) {
        this.a = b;
        this.b = c99Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        c99 c99Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = c99Var.d;
                c99Var.b.getClass();
                int U = RecyclerView.U(view);
                if (U >= 0 && U < arrayList.size() && (view instanceof a99)) {
                    ((a99) view).f(((t89) arrayList.get(U)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof a99) {
                    a99 a99Var = (a99) view;
                    z89 z89Var = a99Var.b;
                    a99Var.R = false;
                    float f2 = 1.0f;
                    z89Var.setAlpha(1.0f);
                    if (c99Var.R0) {
                        float f3 = a99Var.M;
                        if (a99Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        z89Var.setScaleX(f3 * f);
                        float f4 = a99Var.M;
                        if (a99Var.x) {
                            f2 = 0.76f;
                        }
                        z89Var.setScaleY(f4 * f2);
                        return;
                    }
                    a99Var.c();
                    return;
                }
                return;
        }
    }
}
