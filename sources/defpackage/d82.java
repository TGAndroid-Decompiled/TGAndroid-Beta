package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class d82 extends lb9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final g82 x;

    public d82(g82 g82Var, Context context) {
        this.x = g82Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = yfc.t0;
        this.s = i;
        this.w = context;
        arrayList.addAll(o59.f(i).e());
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(qb9 qb9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        if (i != 0 && i != 2) {
            return this.r.size();
        }
        return 1;
    }

    @Override
    public final Object O(int i, int i2) {
        if (i != 0 && i2 >= 0) {
            ArrayList arrayList = this.r;
            if (i2 < arrayList.size()) {
                return arrayList.get(i2);
            }
        }
        return null;
    }

    @Override
    public final View T(int i, View view) {
        return null;
    }

    @Override
    public final boolean V(int i, int i2, vc9 vc9Var) {
        if (i != 0 && i != 2 && i2 < this.r.size()) {
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, vc9 vc9Var) {
        if (vc9Var.f == 0) {
            j59 j59Var = (j59) vc9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof n59) {
                n59 n59Var = (n59) O;
                j59Var.a(n59Var, null, z);
                j59Var.d.a(this.x.N.contains(Integer.valueOf(n59Var.a)), false);
            }
        }
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(o59.f(this.s).e());
        X(false);
        this.x.d0();
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View j59Var;
        Context context = this.w;
        if (i != 0) {
            if (i != 1) {
                j59Var = new View(context);
                j59Var.setTag(-33024);
            } else {
                j59Var = new View(context);
                j59Var.setLayoutParams(new hc9(-1, gl.M(56.0f)));
                j59Var.setTag(-33024);
            }
        } else {
            j59Var = new j59(this.x.c, context, false);
        }
        return new vc9(j59Var);
    }
}
