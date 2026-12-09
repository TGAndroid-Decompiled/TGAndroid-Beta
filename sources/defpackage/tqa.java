package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;
public final class tqa extends gf9 {
    public final Context c;
    public final int d;
    public final iwb e;
    public final rqa f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public ooa r;
    public final kra s;

    public tqa(kra kraVar, Context context, int i, iwb iwbVar) {
        this.s = kraVar;
        this.c = context;
        this.d = i;
        this.e = iwbVar;
        this.f = new rqa(this, i, iwbVar);
        E();
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList c = this.s.w1[8].c();
        int i = 0;
        for (int i2 = 0; i2 < c.size(); i2++) {
            pa7 pa7Var = (pa7) c.get(i2);
            if (pa7Var.X != i) {
                int i3 = pa7Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = kh6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                pa7 pa7Var2 = new pa7(this.d, tL_message, false, false);
                pa7Var2.D = 10;
                pa7Var2.U = 1;
                pa7Var2.l0 = true;
                arrayList.add(pa7Var2);
                i = pa7Var.X;
            }
            arrayList.add(pa7Var);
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
                return ((pa7) arrayList.get(i)).U;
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
    public final void t(ig9 ig9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                pa7 pa7Var = (pa7) arrayList.get(i);
                int i2 = ig9Var.f;
                View view = ig9Var.a;
                if (i2 == 0) {
                    ((vd2) view).w3(pa7Var, null, false, false, false, false);
                } else {
                    ((pm1) view).setMessageObject(pa7Var);
                }
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        if (i == 0) {
            sqa sqaVar = new sqa(this.c, this.d, false, null, this.e);
            sqaVar.setDelegate(this.f);
            return new ig9(sqaVar);
        }
        return new ig9(new pm1(this.e, this.c, false));
    }
}
