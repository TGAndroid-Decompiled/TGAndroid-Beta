package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ra2 extends no9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final ta2 f;

    public ra2(ta2 ta2Var, Context context) {
        this.f = ta2Var;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f == 0) {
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
    public final void t(defpackage.pp9 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ra2.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View ki9Var;
        Context context = this.c;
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
            ki9Var = new ki9(this.f.c, context, false);
        }
        return new pp9(ki9Var);
    }
}
