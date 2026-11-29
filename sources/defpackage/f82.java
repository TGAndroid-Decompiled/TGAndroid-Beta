package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class f82 extends p99 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final i82 x;

    public f82(i82 i82Var, Context context) {
        this.x = i82Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = aec.t0;
        this.s = i;
        this.w = context;
        arrayList.addAll(q39.f(i).e());
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(u99 u99Var, float f, int[] iArr) {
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
    public final boolean V(int i, int i2, xa9 xa9Var) {
        if (i != 0 && i != 2 && i2 < this.r.size()) {
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, xa9 xa9Var) {
        if (xa9Var.f == 0) {
            l39 l39Var = (l39) xa9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof p39) {
                p39 p39Var = (p39) O;
                l39Var.a(p39Var, null, z);
                l39Var.d.a(this.x.x.contains(Integer.valueOf(p39Var.a)), false);
            }
        }
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(q39.f(this.s).e());
        X(false);
        this.x.P();
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View l39Var;
        Context context = this.w;
        if (i != 0) {
            if (i != 1) {
                l39Var = new View(context);
                l39Var.setTag(-33024);
            } else {
                l39Var = new View(context);
                l39Var.setLayoutParams(new ja9(-1, hm.L(56.0f)));
                l39Var.setTag(-33024);
            }
        } else {
            l39Var = new l39(this.x.a, context, false);
        }
        return new xa9(l39Var);
    }
}
