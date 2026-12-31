package defpackage;

import android.view.View;
import java.util.List;
public final class j86 {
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
        int a;
        int size = this.k.size();
        View view2 = null;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((rc9) this.k.get(i2)).a;
            dc9 dc9Var = (dc9) view3.getLayoutParams();
            if (view3 != view && !dc9Var.a.j() && (a = (dc9Var.a() - this.d) * this.e) >= 0 && a < i) {
                view2 = view3;
                if (a == 0) {
                    break;
                }
                i = a;
            }
        }
        if (view2 == null) {
            this.d = -1;
        } else {
            this.d = ((dc9) view2.getLayoutParams()).a();
        }
    }

    public final boolean b(oc9 oc9Var) {
        int i = this.d;
        if (i >= 0 && i < oc9Var.b()) {
            return true;
        }
        return false;
    }

    public final View c(xh2 xh2Var) {
        List list = this.k;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view = ((rc9) this.k.get(i)).a;
                dc9 dc9Var = (dc9) view.getLayoutParams();
                if (!dc9Var.a.j() && this.d == dc9Var.a()) {
                    a(view);
                    return view;
                }
            }
            return null;
        }
        View view2 = xh2Var.k(this.d, Long.MAX_VALUE).a;
        this.d += this.e;
        return view2;
    }
}
