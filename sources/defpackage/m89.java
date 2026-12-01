package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class m89 implements vhc {
    public final byte a;
    public final a99 b;

    public m89(a99 a99Var, byte b) {
        this.a = b;
        this.b = a99Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        a99 a99Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = a99Var.d;
                a99Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof y89)) {
                    ((y89) view).f(((q89) arrayList.get(S)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof y89) {
                    y89 y89Var = (y89) view;
                    x89 x89Var = y89Var.b;
                    y89Var.O = false;
                    float f2 = 1.0f;
                    x89Var.setAlpha(1.0f);
                    if (a99Var.O0) {
                        float f3 = y89Var.J;
                        if (y89Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        x89Var.setScaleX(f3 * f);
                        float f4 = y89Var.J;
                        if (y89Var.x) {
                            f2 = 0.76f;
                        }
                        x89Var.setScaleY(f4 * f2);
                        return;
                    }
                    y89Var.c();
                    return;
                }
                return;
        }
    }
}
