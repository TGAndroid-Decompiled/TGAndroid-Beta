package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;
public final class nna extends tb9 {
    public final Context c;
    public final int d;
    public final atb e;
    public final lna f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public jla r;
    public final foa s;

    public nna(foa foaVar, Context context, int i, atb atbVar) {
        this.s = foaVar;
        this.c = context;
        this.d = i;
        this.e = atbVar;
        this.f = new lna(this, i, atbVar);
        E();
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList c = this.s.w1[8].c();
        int i = 0;
        for (int i2 = 0; i2 < c.size(); i2++) {
            z77 z77Var = (z77) c.get(i2);
            if (z77Var.X != i) {
                int i3 = z77Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = ue6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                z77 z77Var2 = new z77(this.d, tL_message, false, false);
                z77Var2.D = 10;
                z77Var2.U = 1;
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
                return ((z77) arrayList.get(i)).U;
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
    public final void t(zc9 zc9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                z77 z77Var = (z77) arrayList.get(i);
                int i2 = zc9Var.f;
                View view = zc9Var.a;
                if (i2 == 0) {
                    ((yc2) view).z3(z77Var, null, false, false, false, false);
                } else {
                    ((rl1) view).setMessageObject(z77Var);
                }
            }
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        if (i == 0) {
            mna mnaVar = new mna(this.c, this.d, false, null, this.e);
            mnaVar.setDelegate(this.f);
            return new zc9(mnaVar);
        }
        return new zc9(new rl1(this.e, this.c, false));
    }
}
