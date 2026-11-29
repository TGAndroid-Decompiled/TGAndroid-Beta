package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;
public final class ila extends t99 {
    public final Context c;
    public final int d;
    public final wqb e;
    public final gla f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public eja r;
    public final zla s;

    public ila(zla zlaVar, Context context, int i, wqb wqbVar) {
        this.s = zlaVar;
        this.c = context;
        this.d = i;
        this.e = wqbVar;
        this.f = new gla(this, i, wqbVar);
        E();
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList c = this.s.w1[8].c();
        int i = 0;
        for (int i2 = 0; i2 < c.size(); i2++) {
            s67 s67Var = (s67) c.get(i2);
            if (s67Var.X != i) {
                int i3 = s67Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = nd6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                s67 s67Var2 = new s67(this.d, tL_message, false, false);
                s67Var2.D = 10;
                s67Var2.U = 1;
                s67Var2.l0 = true;
                arrayList.add(s67Var2);
                i = s67Var.X;
            }
            arrayList.add(s67Var);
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
                return ((s67) arrayList.get(i)).U;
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
    public final void t(xa9 xa9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                s67 s67Var = (s67) arrayList.get(i);
                int i2 = xa9Var.f;
                View view = xa9Var.a;
                if (i2 == 0) {
                    ((bd2) view).z3(s67Var, null, false, false, false, false);
                } else {
                    ((dm1) view).setMessageObject(s67Var);
                }
            }
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        if (i == 0) {
            hla hlaVar = new hla(this.c, this.d, false, null, this.e);
            hlaVar.setDelegate(this.f);
            return new xa9(hlaVar);
        }
        return new xa9(new dm1(this.e, this.c, false));
    }
}
