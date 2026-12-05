package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class r82 extends sd9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final t82 f;

    public r82(t82 t82Var, Context context) {
        this.f = t82Var;
        this.c = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.f == 0) {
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
    public final void t(defpackage.ue9 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r82.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View p79Var;
        Context context = this.c;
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
            p79Var = new p79(this.f.c, context, false);
        }
        return new ue9(p79Var);
    }
}
