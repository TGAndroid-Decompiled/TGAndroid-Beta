package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
public final class ela extends qb9 {
    public final Context c;
    public final int d;
    public final wue e;
    public final dla f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public yja r;
    public final tla s;

    public ela(tla tlaVar, Context context, int i, wue wueVar) {
        this.s = tlaVar;
        this.c = context;
        this.d = i;
        this.e = wueVar;
        this.f = new dla(this, i, wueVar);
        E();
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList arrayList2 = this.s.i1[8].a;
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            z77 z77Var = (z77) arrayList2.get(i2);
            if (z77Var.X != i) {
                int i3 = z77Var.k.date;
                fac facVar = new fac();
                long j = i3;
                facVar.message = rf6.u(j, false);
                facVar.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                facVar.date = (int) (calendar.getTimeInMillis() / 1000);
                z77 z77Var2 = new z77(this.d, facVar, false, false);
                z77Var2.D = 10;
                z77Var2.U = na2.b;
                z77Var2.l0 = true;
                arrayList.add(z77Var2);
                i = z77Var.X;
            }
            arrayList.add(z77Var);
        }
    }

    @Override
    public final int b() {
        return this.n.size();
    }

    @Override
    public final int d(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                return na2.c((z77) arrayList.get(i)).ordinal();
            }
        }
        na2 na2Var = na2.a;
        return 0;
    }

    @Override
    public final void f() {
        E();
        super.f();
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                z77 z77Var = (z77) arrayList.get(i);
                na2 na2Var = na2.P[rc9Var.f];
                na2 na2Var2 = na2.a;
                View view = rc9Var.a;
                if (na2Var == na2Var2) {
                    ((hc2) view).O3(z77Var, null, false, false, false);
                } else {
                    ((wl1) view).setMessageObject(z77Var);
                }
            }
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        na2 na2Var = na2.P[i];
        if (na2Var == na2.a) {
            ot0 ot0Var = new ot0(this.c, this.d, false, null, this.e);
            ot0Var.setDelegate(this.f);
            return new rc9(ot0Var);
        }
        return new rc9(wl1.y(this.c, na2Var, false, this.e));
    }
}
