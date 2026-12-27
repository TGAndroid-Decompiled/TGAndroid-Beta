package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;
public final class b1b extends no9 {
    public final Context c;
    public final int d;
    public final krd e;
    public final z0b f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public bza r;
    public final s1b s;

    public b1b(s1b s1bVar, Context context, int i, krd krdVar) {
        this.s = s1bVar;
        this.c = context;
        this.d = i;
        this.e = krdVar;
        this.f = new z0b(this, i, krdVar);
        E();
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList arrayList2 = this.s.i1[8].a;
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            vh7 vh7Var = (vh7) arrayList2.get(i2);
            if (vh7Var.X != i) {
                int i3 = vh7Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = qo6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                vh7 vh7Var2 = new vh7(this.d, tL_message, false, false);
                vh7Var2.D = 10;
                vh7Var2.U = xd2.b;
                vh7Var2.l0 = true;
                arrayList.add(vh7Var2);
                i = vh7Var.X;
            }
            arrayList.add(vh7Var);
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
                return xd2.c((vh7) arrayList.get(i)).ordinal();
            }
        }
        xd2 xd2Var = xd2.a;
        return 0;
    }

    @Override
    public final void f() {
        E();
        super.f();
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                vh7 vh7Var = (vh7) arrayList.get(i);
                xd2 xd2Var = xd2.P[pp9Var.f];
                xd2 xd2Var2 = xd2.a;
                View view = pp9Var.a;
                if (xd2Var == xd2Var2) {
                    ((wf2) view).M3(vh7Var, null, false, false, false);
                } else {
                    ((zn1) view).setMessageObject(vh7Var);
                }
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        xd2 xd2Var = xd2.P[i];
        if (xd2Var == xd2.a) {
            a1b a1bVar = new a1b(this.c, this.d, false, null, this.e);
            a1bVar.setDelegate(this.f);
            return new pp9(a1bVar);
        }
        return new pp9(zn1.x(this.c, xd2Var, false, this.e));
    }
}
