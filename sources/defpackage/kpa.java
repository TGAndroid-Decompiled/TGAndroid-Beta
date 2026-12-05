package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;
public final class kpa extends sd9 {
    public final Context c;
    public final int d;
    public final hvb e;
    public final ipa f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public hna r;
    public final bqa s;

    public kpa(bqa bqaVar, Context context, int i, hvb hvbVar) {
        this.s = bqaVar;
        this.c = context;
        this.d = i;
        this.e = hvbVar;
        this.f = new ipa(this, i, hvbVar);
        E();
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList c = this.s.w1[8].c();
        int i = 0;
        for (int i2 = 0; i2 < c.size(); i2++) {
            e97 e97Var = (e97) c.get(i2);
            if (e97Var.X != i) {
                int i3 = e97Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = ag6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                e97 e97Var2 = new e97(this.d, tL_message, false, false);
                e97Var2.D = 10;
                e97Var2.U = 1;
                e97Var2.l0 = true;
                arrayList.add(e97Var2);
                i = e97Var.X;
            }
            arrayList.add(e97Var);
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
                return ((e97) arrayList.get(i)).U;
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
    public final void t(ue9 ue9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                e97 e97Var = (e97) arrayList.get(i);
                int i2 = ue9Var.f;
                View view = ue9Var.a;
                if (i2 == 0) {
                    ((ld2) view).z3(e97Var, null, false, false, false, false);
                } else {
                    ((em1) view).setMessageObject(e97Var);
                }
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        if (i == 0) {
            jpa jpaVar = new jpa(this.c, this.d, false, null, this.e);
            jpaVar.setDelegate(this.f);
            return new ue9(jpaVar);
        }
        return new ue9(new em1(this.e, this.c, false));
    }
}
