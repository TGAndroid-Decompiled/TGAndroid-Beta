package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;
public final class j0b extends tn9 {
    public final Context c;
    public final int d;
    public final z6c e;
    public final h0b f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public kya r;
    public final a1b s;

    public j0b(a1b a1bVar, Context context, int i, z6c z6cVar) {
        this.s = a1bVar;
        this.c = context;
        this.d = i;
        this.e = z6cVar;
        this.f = new h0b(this, i, z6cVar);
        E();
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList arrayList2 = this.s.i1[8].a;
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            qh7 qh7Var = (qh7) arrayList2.get(i2);
            if (qh7Var.X != i) {
                int i3 = qh7Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = uo6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                qh7 qh7Var2 = new qh7(this.d, tL_message, false, false);
                qh7Var2.D = 10;
                qh7Var2.U = ee2.b;
                qh7Var2.l0 = true;
                arrayList.add(qh7Var2);
                i = qh7Var.X;
            }
            arrayList.add(qh7Var);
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
                return ee2.c((qh7) arrayList.get(i)).ordinal();
            }
        }
        ee2 ee2Var = ee2.a;
        return 0;
    }

    @Override
    public final void f() {
        E();
        super.f();
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                qh7 qh7Var = (qh7) arrayList.get(i);
                ee2 ee2Var = ee2.P[vo9Var.f];
                ee2 ee2Var2 = ee2.a;
                View view = vo9Var.a;
                if (ee2Var == ee2Var2) {
                    ((dg2) view).L3(qh7Var, null, false, false, false);
                } else {
                    ((do1) view).setMessageObject(qh7Var);
                }
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        ee2 ee2Var = ee2.P[i];
        if (ee2Var == ee2.a) {
            i0b i0bVar = new i0b(this.c, this.d, false, null, this.e);
            i0bVar.setDelegate(this.f);
            return new vo9(i0bVar);
        }
        return new vo9(do1.z(this.c, ee2Var, false, this.e));
    }
}
