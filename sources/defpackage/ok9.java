package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ok9 implements cxc {
    public final byte a;
    public final bl9 b;

    public ok9(bl9 bl9Var, byte b) {
        this.a = b;
        this.b = bl9Var;
    }

    @Override
    public final void a(Object obj) {
        float f;
        byte b = this.a;
        bl9 bl9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = bl9Var.d;
                bl9Var.b.getClass();
                int U = RecyclerView.U(view);
                if (U >= 0 && U < arrayList.size() && (view instanceof zk9)) {
                    ((zk9) view).f(((sk9) arrayList.get(U)).c, true);
                    return;
                }
                return;
            default:
                if (view instanceof zk9) {
                    zk9 zk9Var = (zk9) view;
                    yk9 yk9Var = zk9Var.b;
                    zk9Var.R = false;
                    float f2 = 1.0f;
                    yk9Var.setAlpha(1.0f);
                    if (bl9Var.R0) {
                        float f3 = zk9Var.M;
                        if (zk9Var.x) {
                            f = 0.76f;
                        } else {
                            f = 1.0f;
                        }
                        yk9Var.setScaleX(f3 * f);
                        float f4 = zk9Var.M;
                        if (zk9Var.x) {
                            f2 = 0.76f;
                        }
                        yk9Var.setScaleY(f4 * f2);
                        return;
                    }
                    zk9Var.c();
                    return;
                }
                return;
        }
    }
}
