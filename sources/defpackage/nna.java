package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;
public final class nna extends sb9 {
    public final Context c;
    public final int d;
    public final ysb e;
    public final lna f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public jla r;
    public final eoa s;

    public nna(eoa eoaVar, Context context, int i, ysb ysbVar) {
        this.s = eoaVar;
        this.c = context;
        this.d = i;
        this.e = ysbVar;
        this.f = new lna(this, i, ysbVar);
        E();
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList c = this.s.w1[8].c();
        int i = 0;
        for (int i2 = 0; i2 < c.size(); i2++) {
            a87 a87Var = (a87) c.get(i2);
            if (a87Var.X != i) {
                int i3 = a87Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = ve6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                a87 a87Var2 = new a87(this.d, tL_message, false, false);
                a87Var2.D = 10;
                a87Var2.U = 1;
                a87Var2.l0 = true;
                arrayList.add(a87Var2);
                i = a87Var.X;
            }
            arrayList.add(a87Var);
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
                return ((a87) arrayList.get(i)).U;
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
    public final void t(yc9 yc9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                a87 a87Var = (a87) arrayList.get(i);
                int i2 = yc9Var.f;
                View view = yc9Var.a;
                if (i2 == 0) {
                    ((yc2) view).z3(a87Var, null, false, false, false, false);
                } else {
                    ((rl1) view).setMessageObject(a87Var);
                }
            }
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        if (i == 0) {
            mna mnaVar = new mna(this.c, this.d, false, null, this.e);
            mnaVar.setDelegate(this.f);
            return new yc9(mnaVar);
        }
        return new yc9(new rl1(this.e, this.c, false));
    }
}
