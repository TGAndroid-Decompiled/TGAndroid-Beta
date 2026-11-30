package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class c69 implements gfc {
    public final byte a;
    public final q69 b;

    public c69(q69 q69Var, byte b) {
        this.a = b;
        this.b = q69Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        q69 q69Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = q69Var.d;
                q69Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof o69)) {
                    ((o69) view).f(((g69) arrayList.get(S)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof o69) {
                    o69 o69Var = (o69) view;
                    n69 n69Var = o69Var.b;
                    o69Var.O = false;
                    float f2 = 1.0f;
                    n69Var.setAlpha(1.0f);
                    if (q69Var.O0) {
                        float f3 = o69Var.J;
                        if (o69Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        n69Var.setScaleX(f3 * f);
                        float f4 = o69Var.J;
                        if (o69Var.x) {
                            f2 = 0.76f;
                        }
                        n69Var.setScaleY(f4 * f2);
                        return;
                    }
                    o69Var.c();
                    return;
                }
                return;
        }
    }
}
