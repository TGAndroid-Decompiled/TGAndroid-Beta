package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;
public final class bla extends k99 {
    public final Context c;
    public final int d;
    public final kqb e;
    public final zka f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public xia r;
    public final sla s;

    public bla(sla slaVar, Context context, int i, kqb kqbVar) {
        this.s = slaVar;
        this.c = context;
        this.d = i;
        this.e = kqbVar;
        this.f = new zka(this, i, kqbVar);
        E();
    }

    @Override
    public final boolean D(na9 na9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList c = this.s.w1[8].c();
        int i = 0;
        for (int i2 = 0; i2 < c.size(); i2++) {
            y57 y57Var = (y57) c.get(i2);
            if (y57Var.X != i) {
                int i3 = y57Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = sc6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                y57 y57Var2 = new y57(this.d, tL_message, false, false);
                y57Var2.D = 10;
                y57Var2.U = 1;
                y57Var2.l0 = true;
                arrayList.add(y57Var2);
                i = y57Var.X;
            }
            arrayList.add(y57Var);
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
                return ((y57) arrayList.get(i)).U;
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
    public final void t(na9 na9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                y57 y57Var = (y57) arrayList.get(i);
                int i2 = na9Var.f;
                View view = na9Var.a;
                if (i2 == 0) {
                    ((ec2) view).z3(y57Var, null, false, false, false, false);
                } else {
                    ((fl1) view).setMessageObject(y57Var);
                }
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        if (i == 0) {
            ala alaVar = new ala(this.c, this.d, false, null, this.e);
            alaVar.setDelegate(this.f);
            return new na9(alaVar);
        }
        return new na9(new fl1(this.e, this.c, false));
    }
}
