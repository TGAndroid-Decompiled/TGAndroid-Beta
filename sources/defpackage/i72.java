package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class i72 extends g99 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final l72 x;

    public i72(l72 l72Var, Context context) {
        this.x = l72Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = pdc.t0;
        this.s = i;
        this.w = context;
        arrayList.addAll(j39.f(i).e());
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(l99 l99Var, float f, int[] iArr) {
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
    public final boolean V(int i, int i2, na9 na9Var) {
        if (i != 0 && i != 2 && i2 < this.r.size()) {
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, na9 na9Var) {
        if (na9Var.f == 0) {
            e39 e39Var = (e39) na9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof i39) {
                i39 i39Var = (i39) O;
                e39Var.a(i39Var, null, z);
                e39Var.d.a(this.x.x.contains(Integer.valueOf(i39Var.a)), false);
            }
        }
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(j39.f(this.s).e());
        X(false);
        this.x.P();
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View e39Var;
        Context context = this.w;
        if (i != 0) {
            if (i != 1) {
                e39Var = new View(context);
                e39Var.setTag(-33024);
            } else {
                e39Var = new View(context);
                e39Var.setLayoutParams(new z99(-1, gl.M(56.0f)));
                e39Var.setTag(-33024);
            }
        } else {
            e39Var = new e39(this.x.a, context, false);
        }
        return new na9(e39Var);
    }
}
