package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class q82 extends gc9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final t82 x;

    public q82(t82 t82Var, Context context) {
        this.x = t82Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = xgc.t0;
        this.s = i;
        this.w = context;
        arrayList.addAll(k69.f(i).e());
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(lc9 lc9Var, float f, int[] iArr) {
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
    public final boolean V(int i, int i2, od9 od9Var) {
        if (i != 0 && i != 2 && i2 < this.r.size()) {
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, od9 od9Var) {
        if (od9Var.f == 0) {
            f69 f69Var = (f69) od9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof j69) {
                j69 j69Var = (j69) O;
                f69Var.a(j69Var, null, z);
                f69Var.d.a(this.x.N.contains(Integer.valueOf(j69Var.a)), false);
            }
        }
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(k69.f(this.s).e());
        X(false);
        this.x.d0();
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View f69Var;
        Context context = this.w;
        if (i != 0) {
            if (i != 1) {
                f69Var = new View(context);
                f69Var.setTag(-33024);
            } else {
                f69Var = new View(context);
                f69Var.setLayoutParams(new ad9(-1, ol.M(56.0f)));
                f69Var.setTag(-33024);
            }
        } else {
            f69Var = new f69(this.x.c, context, false);
        }
        return new od9(f69Var);
    }
}
