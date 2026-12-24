package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class t82 extends ai9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final v82 f;

    public t82(v82 v82Var, Context context) {
        this.f = v82Var;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f == 0) {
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
    public final void t(defpackage.cj9 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t82.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View wb9Var;
        Context context = this.c;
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
            wb9Var = new wb9(this.f.c, context, false);
        }
        return new cj9(wb9Var);
    }
}
