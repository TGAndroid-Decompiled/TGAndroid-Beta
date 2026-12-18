package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class aa2 extends wm9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final da2 x;

    public aa2(da2 da2Var, Context context) {
        this.x = da2Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = ztc.w0;
        this.s = i;
        this.w = context;
        arrayList.addAll(bh9.f(i).e());
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(bn9 bn9Var, float f, int[] iArr) {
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
    public final boolean V(int i, int i2, co9 co9Var) {
        if (i != 0 && i != 2 && i2 < this.r.size()) {
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, co9 co9Var) {
        if (co9Var.f == 0) {
            wg9 wg9Var = (wg9) co9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof ah9) {
                ah9 ah9Var = (ah9) O;
                wg9Var.a(ah9Var, null, z);
                wg9Var.d.a(this.x.Q.contains(Integer.valueOf(ah9Var.a)), false);
            }
        }
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(bh9.f(this.s).e());
        X(false);
        this.x.d0();
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View wg9Var;
        Context context = this.w;
        if (i != 0) {
            if (i != 1) {
                wg9Var = new View(context);
                wg9Var.setTag(-33024);
            } else {
                wg9Var = new View(context);
                wg9Var.setLayoutParams(new on9(-1, cm.M(56.0f)));
                wg9Var.setTag(-33024);
            }
        } else {
            wg9Var = new wg9(this.x.c, context, false);
        }
        return new co9(wg9Var);
    }
}
