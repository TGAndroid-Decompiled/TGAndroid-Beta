package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class va2 extends pn9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final ya2 x;

    public va2(ya2 ya2Var, Context context) {
        this.x = ya2Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = yuc.w0;
        this.s = i;
        this.w = context;
        arrayList.addAll(vh9.f(i).e());
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(un9 un9Var, float f, int[] iArr) {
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
    public final boolean V(int i, int i2, vo9 vo9Var) {
        if (i != 0 && i != 2 && i2 < this.r.size()) {
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, vo9 vo9Var) {
        if (vo9Var.f == 0) {
            qh9 qh9Var = (qh9) vo9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof uh9) {
                uh9 uh9Var = (uh9) O;
                qh9Var.a(uh9Var, null, z);
                qh9Var.d.a(this.x.Q.contains(Integer.valueOf(uh9Var.a)), false);
            }
        }
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(vh9.f(this.s).e());
        X(false);
        this.x.d0();
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View qh9Var;
        Context context = this.w;
        if (i != 0) {
            if (i != 1) {
                qh9Var = new View(context);
                qh9Var.setTag(-33024);
            } else {
                qh9Var = new View(context);
                qh9Var.setLayoutParams(new ho9(-1, cn.M(56.0f)));
                qh9Var.setTag(-33024);
            }
        } else {
            qh9Var = new qh9(this.x.c, context, false);
        }
        return new vo9(qh9Var);
    }
}
