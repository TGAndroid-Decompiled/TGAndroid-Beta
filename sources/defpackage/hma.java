package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;
public final class hma extends qa9 {
    public final Context c;
    public final int d;
    public final trb e;
    public final fma f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public dka r;
    public final yma s;

    public hma(yma ymaVar, Context context, int i, trb trbVar) {
        this.s = ymaVar;
        this.c = context;
        this.d = i;
        this.e = trbVar;
        this.f = new fma(this, i, trbVar);
        E();
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList c = this.s.w1[8].c();
        int i = 0;
        for (int i2 = 0; i2 < c.size(); i2++) {
            a77 a77Var = (a77) c.get(i2);
            if (a77Var.X != i) {
                int i3 = a77Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = xd6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                a77 a77Var2 = new a77(this.d, tL_message, false, false);
                a77Var2.D = 10;
                a77Var2.U = 1;
                a77Var2.l0 = true;
                arrayList.add(a77Var2);
                i = a77Var.X;
            }
            arrayList.add(a77Var);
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
                return ((a77) arrayList.get(i)).U;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void f() {
        E();
        super.f();
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                a77 a77Var = (a77) arrayList.get(i);
                int i2 = ub9Var.f;
                View view = ub9Var.a;
                if (i2 == 0) {
                    ((fc2) view).z3(a77Var, null, false, false, false, false);
                } else {
                    ((fl1) view).setMessageObject(a77Var);
                }
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        if (i == 0) {
            gma gmaVar = new gma(this.c, this.d, false, null, this.e);
            gmaVar.setDelegate(this.f);
            return new ub9(gmaVar);
        }
        return new ub9(new fl1(this.e, this.c, false));
    }
}
