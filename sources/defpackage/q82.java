package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class q82 extends od9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final t82 x;

    public q82(t82 t82Var, Context context) {
        this.x = t82Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = nic.t0;
        this.s = i;
        this.w = context;
        arrayList.addAll(u79.f(i).e());
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(td9 td9Var, float f, int[] iArr) {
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
    public final boolean V(int i, int i2, ue9 ue9Var) {
        if (i != 0 && i != 2 && i2 < this.r.size()) {
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, ue9 ue9Var) {
        if (ue9Var.f == 0) {
            p79 p79Var = (p79) ue9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof t79) {
                t79 t79Var = (t79) O;
                p79Var.a(t79Var, null, z);
                p79Var.d.a(this.x.N.contains(Integer.valueOf(t79Var.a)), false);
            }
        }
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(u79.f(this.s).e());
        X(false);
        this.x.d0();
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View p79Var;
        Context context = this.w;
        if (i != 0) {
            if (i != 1) {
                p79Var = new View(context);
                p79Var.setTag(-33024);
            } else {
                p79Var = new View(context);
                p79Var.setLayoutParams(new ge9(-1, pl.M(56.0f)));
                p79Var.setTag(-33024);
            }
        } else {
            p79Var = new p79(this.x.c, context, false);
        }
        return new ue9(p79Var);
    }
}
