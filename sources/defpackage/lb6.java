package defpackage;

import android.view.View;
import java.util.List;
public final class lb6 {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public List k;
    public boolean l;

    public final void a(View view) {
        int b;
        int size = this.k.size();
        View view2 = null;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((eh9) this.k.get(i2)).a;
            qg9 qg9Var = (qg9) view3.getLayoutParams();
            if (view3 != view && !qg9Var.a.j() && (b = (qg9Var.b() - this.d) * this.e) >= 0 && b < i) {
                view2 = view3;
                if (b == 0) {
                    break;
                }
                i = b;
            }
        }
        if (view2 == null) {
            this.d = -1;
        } else {
            this.d = ((qg9) view2.getLayoutParams()).b();
        }
    }

    public final boolean b(bh9 bh9Var) {
        int i = this.d;
        if (i >= 0 && i < bh9Var.b()) {
            return true;
        }
        return false;
    }

    public final View c(yj2 yj2Var) {
        List list = this.k;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view = ((eh9) this.k.get(i)).a;
                qg9 qg9Var = (qg9) view.getLayoutParams();
                if (!qg9Var.a.j() && this.d == qg9Var.b()) {
                    a(view);
                    return view;
                }
            }
            return null;
        }
        View view2 = yj2Var.k(this.d, Long.MAX_VALUE).a;
        this.d += this.e;
        return view2;
    }
}
