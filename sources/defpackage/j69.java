package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class j69 implements rfc {
    public final byte a;
    public final x69 b;

    public j69(x69 x69Var, byte b) {
        this.a = b;
        this.b = x69Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        x69 x69Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = x69Var.d;
                x69Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof v69)) {
                    ((v69) view).f(((n69) arrayList.get(S)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof v69) {
                    v69 v69Var = (v69) view;
                    u69 u69Var = v69Var.b;
                    v69Var.O = false;
                    float f2 = 1.0f;
                    u69Var.setAlpha(1.0f);
                    if (x69Var.O0) {
                        float f3 = v69Var.J;
                        if (v69Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        u69Var.setScaleX(f3 * f);
                        float f4 = v69Var.J;
                        if (v69Var.x) {
                            f2 = 0.76f;
                        }
                        u69Var.setScaleY(f4 * f2);
                        return;
                    }
                    v69Var.c();
                    return;
                }
                return;
        }
    }
}
