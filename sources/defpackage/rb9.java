package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class rb9 implements xkc {
    public final byte a;
    public final ec9 b;

    public rb9(ec9 ec9Var, byte b) {
        this.a = b;
        this.b = ec9Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        ec9 ec9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = ec9Var.d;
                ec9Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof cc9)) {
                    ((cc9) view).f(((vb9) arrayList.get(S)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof cc9) {
                    cc9 cc9Var = (cc9) view;
                    bc9 bc9Var = cc9Var.b;
                    cc9Var.O = false;
                    float f2 = 1.0f;
                    bc9Var.setAlpha(1.0f);
                    if (ec9Var.O0) {
                        float f3 = cc9Var.J;
                        if (cc9Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        bc9Var.setScaleX(f3 * f);
                        float f4 = cc9Var.J;
                        if (cc9Var.x) {
                            f2 = 0.76f;
                        }
                        bc9Var.setScaleY(f4 * f2);
                        return;
                    }
                    cc9Var.c();
                    return;
                }
                return;
        }
    }
}
