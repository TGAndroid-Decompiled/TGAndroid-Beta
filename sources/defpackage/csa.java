package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;
public final class csa extends fg9 {
    public final Context c;
    public final int d;
    public final cyb e;
    public final asa f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public wpa r;
    public final tsa s;

    public csa(tsa tsaVar, Context context, int i, cyb cybVar) {
        this.s = tsaVar;
        this.c = context;
        this.d = i;
        this.e = cybVar;
        this.f = new asa(this, i, cybVar);
        E();
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList c = this.s.w1[8].c();
        int i = 0;
        for (int i2 = 0; i2 < c.size(); i2++) {
            db7 db7Var = (db7) c.get(i2);
            if (db7Var.X != i) {
                int i3 = db7Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = ki6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                db7 db7Var2 = new db7(this.d, tL_message, false, false);
                db7Var2.D = 10;
                db7Var2.U = bc2.b;
                db7Var2.l0 = true;
                arrayList.add(db7Var2);
                i = db7Var.X;
            }
            arrayList.add(db7Var);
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
                return bc2.c((db7) arrayList.get(i)).ordinal();
            }
        }
        bc2 bc2Var = bc2.a;
        return 0;
    }

    @Override
    public final void f() {
        E();
        super.f();
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                db7 db7Var = (db7) arrayList.get(i);
                bc2 bc2Var = bc2.M[hh9Var.f];
                bc2 bc2Var2 = bc2.a;
                View view = hh9Var.a;
                if (bc2Var == bc2Var2) {
                    ((yd2) view).B3(db7Var, null, false, false, false, false);
                } else {
                    ((lm1) view).setMessageObject(db7Var);
                }
            }
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        bc2 bc2Var = bc2.M[i];
        if (bc2Var == bc2.a) {
            bsa bsaVar = new bsa(this.c, this.d, false, null, this.e);
            bsaVar.setDelegate(this.f);
            return new hh9(bsaVar);
        }
        return new hh9(lm1.D(this.c, bc2Var, false, this.e));
    }
}
