package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class l89 implements shc {
    public final byte a;
    public final y89 b;

    public l89(y89 y89Var, byte b) {
        this.a = b;
        this.b = y89Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        y89 y89Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = y89Var.d;
                y89Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof w89)) {
                    ((w89) view).f(((p89) arrayList.get(S)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof w89) {
                    w89 w89Var = (w89) view;
                    v89 v89Var = w89Var.b;
                    w89Var.O = false;
                    float f2 = 1.0f;
                    v89Var.setAlpha(1.0f);
                    if (y89Var.O0) {
                        float f3 = w89Var.J;
                        if (w89Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        v89Var.setScaleX(f3 * f);
                        float f4 = w89Var.J;
                        if (w89Var.x) {
                            f2 = 0.76f;
                        }
                        v89Var.setScaleY(f4 * f2);
                        return;
                    }
                    w89Var.c();
                    return;
                }
                return;
        }
    }
}
