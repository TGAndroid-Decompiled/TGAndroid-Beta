package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class a92 extends gf9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final c92 f;

    public a92(c92 c92Var, Context context) {
        this.f = c92Var;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 0) {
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
    public final void t(defpackage.ig9 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a92.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View d99Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                d99Var = new View(context);
                d99Var.setTag(-33024);
            } else {
                d99Var = new View(context);
                d99Var.setLayoutParams(new uf9(-1, bm.M(56.0f)));
                d99Var.setTag(-33024);
            }
        } else {
            d99Var = new d99(this.f.c, context, false);
        }
        return new ig9(d99Var);
    }
}
