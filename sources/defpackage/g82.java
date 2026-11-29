package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class g82 extends t99 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final i82 f;

    public g82(i82 i82Var, Context context) {
        this.f = i82Var;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 0) {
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
        this.f.P();
    }

    @Override
    public final void t(defpackage.xa9 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g82.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View l39Var;
        Context context = this.c;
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
            l39Var = new l39(this.f.a, context, false);
        }
        return new xa9(l39Var);
    }
}
