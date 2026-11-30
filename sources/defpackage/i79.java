package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class i79 implements ngc {
    public final byte a;
    public final w79 b;

    public i79(w79 w79Var, byte b) {
        this.a = b;
        this.b = w79Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        w79 w79Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = w79Var.d;
                w79Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof u79)) {
                    ((u79) view).f(((m79) arrayList.get(S)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof u79) {
                    u79 u79Var = (u79) view;
                    t79 t79Var = u79Var.b;
                    u79Var.O = false;
                    float f2 = 1.0f;
                    t79Var.setAlpha(1.0f);
                    if (w79Var.O0) {
                        float f3 = u79Var.J;
                        if (u79Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        t79Var.setScaleX(f3 * f);
                        float f4 = u79Var.J;
                        if (u79Var.x) {
                            f2 = 0.76f;
                        }
                        t79Var.setScaleY(f4 * f2);
                        return;
                    }
                    u79Var.c();
                    return;
                }
                return;
        }
    }
}
