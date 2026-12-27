package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class qa2 extends jo9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final ta2 x;

    public qa2(ta2 ta2Var, Context context) {
        this.x = ta2Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = mfe.w0;
        this.s = i;
        this.w = context;
        arrayList.addAll(pi9.f(i).e());
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(oo9 oo9Var, float f, int[] iArr) {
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
    public final boolean V(int i, int i2, pp9 pp9Var) {
        if (i != 0 && i != 2 && i2 < this.r.size()) {
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, pp9 pp9Var) {
        if (pp9Var.f == 0) {
            ki9 ki9Var = (ki9) pp9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof oi9) {
                oi9 oi9Var = (oi9) O;
                ki9Var.a(oi9Var, null, z);
                ki9Var.d.a(this.x.Q.contains(Integer.valueOf(oi9Var.a)), false);
            }
        }
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(pi9.f(this.s).e());
        X(false);
        this.x.d0();
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View ki9Var;
        Context context = this.w;
        if (i != 0) {
            if (i != 1) {
                ki9Var = new View(context);
                ki9Var.setTag(-33024);
            } else {
                ki9Var = new View(context);
                ki9Var.setLayoutParams(new bp9(-1, an.M(56.0f)));
                ki9Var.setTag(-33024);
            }
        } else {
            ki9Var = new ki9(this.x.c, context, false);
        }
        return new pp9(ki9Var);
    }
}
