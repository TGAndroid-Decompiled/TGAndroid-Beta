package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class k72 extends mb9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final n72 x;

    public k72(n72 n72Var, Context context) {
        this.x = n72Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = zhf.w0;
        this.s = i;
        this.w = context;
        arrayList.addAll(c69.f(i).e());
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(rb9 rb9Var, float f, int[] iArr) {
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
    public final boolean V(int i, int i2, rc9 rc9Var) {
        if (i != 0 && i != 2 && i2 < this.r.size()) {
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, rc9 rc9Var) {
        if (rc9Var.f == 0) {
            x59 x59Var = (x59) rc9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof b69) {
                b69 b69Var = (b69) O;
                x59Var.a(b69Var, null, z);
                x59Var.d.a(this.x.Q.contains(Integer.valueOf(b69Var.a)), false);
            }
        }
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(c69.f(this.s).e());
        X(false);
        this.x.d0();
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View x59Var;
        Context context = this.w;
        if (i != 0) {
            if (i != 1) {
                x59Var = new View(context);
                x59Var.setTag(-33024);
            } else {
                x59Var = new View(context);
                x59Var.setLayoutParams(new dc9(-1, pm.M(56.0f)));
                x59Var.setTag(-33024);
            }
        } else {
            x59Var = new x59(this.x.c, context, false);
        }
        return new rc9(x59Var);
    }
}
