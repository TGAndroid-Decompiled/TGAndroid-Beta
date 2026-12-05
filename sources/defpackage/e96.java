package defpackage;

import android.view.View;
import java.util.List;
public final class e96 {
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
            View view3 = ((ue9) this.k.get(i2)).a;
            ge9 ge9Var = (ge9) view3.getLayoutParams();
            if (view3 != view && !ge9Var.a.j() && (b = (ge9Var.b() - this.d) * this.e) >= 0 && b < i) {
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
            this.d = ((ge9) view2.getLayoutParams()).b();
        }
    }

    public final boolean b(re9 re9Var) {
        int i = this.d;
        if (i >= 0 && i < re9Var.b()) {
            return true;
        }
        return false;
    }

    public final View c(dj2 dj2Var) {
        List list = this.k;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view = ((ue9) this.k.get(i)).a;
                ge9 ge9Var = (ge9) view.getLayoutParams();
                if (!ge9Var.a.j() && this.d == ge9Var.b()) {
                    a(view);
                    return view;
                }
            }
            return null;
        }
        View view2 = dj2Var.k(this.d, Long.MAX_VALUE).a;
        this.d += this.e;
        return view2;
    }
}
