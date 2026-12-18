package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ba2 extends an9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final da2 f;

    public ba2(da2 da2Var, Context context) {
        this.f = da2Var;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.size() + 2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == b() - 1) {
            return 2;
        }
        return 0;
    }

    @Override
    public final void f() {
        super.f();
        this.f.d0();
    }

    @Override
    public final void t(defpackage.co9 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba2.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View wg9Var;
        Context context = this.c;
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
            wg9Var = new wg9(this.f.c, context, false);
        }
        return new co9(wg9Var);
    }
}
