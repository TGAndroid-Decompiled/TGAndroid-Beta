package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ue9 implements cqc {
    public final byte a;
    public final hf9 b;

    public ue9(hf9 hf9Var, byte b) {
        this.a = b;
        this.b = hf9Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        hf9 hf9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = hf9Var.d;
                hf9Var.b.getClass();
                int U = RecyclerView.U(view);
                if (U >= 0 && U < arrayList.size() && (view instanceof ff9)) {
                    ((ff9) view).f(((ye9) arrayList.get(U)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof ff9) {
                    ff9 ff9Var = (ff9) view;
                    ef9 ef9Var = ff9Var.b;
                    ff9Var.O = false;
                    float f2 = 1.0f;
                    ef9Var.setAlpha(1.0f);
                    if (hf9Var.O0) {
                        float f3 = ff9Var.J;
                        if (ff9Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        ef9Var.setScaleX(f3 * f);
                        float f4 = ff9Var.J;
                        if (ff9Var.x) {
                            f2 = 0.76f;
                        }
                        ef9Var.setScaleY(f4 * f2);
                        return;
                    }
                    ff9Var.c();
                    return;
                }
                return;
        }
    }
}
