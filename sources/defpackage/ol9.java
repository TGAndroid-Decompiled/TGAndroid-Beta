package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ol9 implements kyc {
    public final byte a;
    public final bm9 b;

    public ol9(bm9 bm9Var, byte b) {
        this.a = b;
        this.b = bm9Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        bm9 bm9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = bm9Var.d;
                bm9Var.b.getClass();
                int U = RecyclerView.U(view);
                if (U >= 0 && U < arrayList.size() && (view instanceof zl9)) {
                    ((zl9) view).f(((sl9) arrayList.get(U)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof zl9) {
                    zl9 zl9Var = (zl9) view;
                    yl9 yl9Var = zl9Var.b;
                    zl9Var.R = false;
                    float f2 = 1.0f;
                    yl9Var.setAlpha(1.0f);
                    if (bm9Var.R0) {
                        float f3 = zl9Var.M;
                        if (zl9Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        yl9Var.setScaleX(f3 * f);
                        float f4 = zl9Var.M;
                        if (zl9Var.x) {
                            f2 = 0.76f;
                        }
                        yl9Var.setScaleY(f4 * f2);
                        return;
                    }
                    zl9Var.c();
                    return;
                }
                return;
        }
    }
}
