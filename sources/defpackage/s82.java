package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class s82 extends wh9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final v82 x;

    public s82(v82 v82Var, Context context) {
        this.x = v82Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = znc.t0;
        this.s = i;
        this.w = context;
        arrayList.addAll(bc9.f(i).e());
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(bi9 bi9Var, float f, int[] iArr) {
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
    public final boolean V(int i, int i2, cj9 cj9Var) {
        if (i != 0 && i != 2 && i2 < this.r.size()) {
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, cj9 cj9Var) {
        if (cj9Var.f == 0) {
            wb9 wb9Var = (wb9) cj9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof ac9) {
                ac9 ac9Var = (ac9) O;
                wb9Var.a(ac9Var, null, z);
                wb9Var.d.a(this.x.N.contains(Integer.valueOf(ac9Var.a)), false);
            }
        }
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(bc9.f(this.s).e());
        X(false);
        this.x.d0();
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View wb9Var;
        Context context = this.w;
        if (i != 0) {
            if (i != 1) {
                wb9Var = new View(context);
                wb9Var.setTag(-33024);
            } else {
                wb9Var = new View(context);
                wb9Var.setLayoutParams(new oi9(-1, bm.M(56.0f)));
                wb9Var.setTag(-33024);
            }
        } else {
            wb9Var = new wb9(this.x.c, context, false);
        }
        return new cj9(wb9Var);
    }
}
