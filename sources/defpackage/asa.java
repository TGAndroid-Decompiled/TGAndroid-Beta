package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;
public final class asa extends dg9 {
    public final Context c;
    public final int d;
    public final ayb e;
    public final yra f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public upa r;
    public final rsa s;

    public asa(rsa rsaVar, Context context, int i, ayb aybVar) {
        this.s = rsaVar;
        this.c = context;
        this.d = i;
        this.e = aybVar;
        this.f = new yra(this, i, aybVar);
        E();
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList c = this.s.w1[8].c();
        int i = 0;
        for (int i2 = 0; i2 < c.size(); i2++) {
            bb7 bb7Var = (bb7) c.get(i2);
            if (bb7Var.X != i) {
                int i3 = bb7Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = ii6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                bb7 bb7Var2 = new bb7(this.d, tL_message, false, false);
                bb7Var2.D = 10;
                bb7Var2.U = bc2.b;
                bb7Var2.l0 = true;
                arrayList.add(bb7Var2);
                i = bb7Var.X;
            }
            arrayList.add(bb7Var);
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
                return bc2.c((bb7) arrayList.get(i)).ordinal();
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
    public final void t(fh9 fh9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                bb7 bb7Var = (bb7) arrayList.get(i);
                bc2 bc2Var = bc2.M[fh9Var.f];
                bc2 bc2Var2 = bc2.a;
                View view = fh9Var.a;
                if (bc2Var == bc2Var2) {
                    ((yd2) view).B3(bb7Var, null, false, false, false, false);
                } else {
                    ((lm1) view).setMessageObject(bb7Var);
                }
            }
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        bc2 bc2Var = bc2.M[i];
        if (bc2Var == bc2.a) {
            zra zraVar = new zra(this.c, this.d, false, null, this.e);
            zraVar.setDelegate(this.f);
            return new fh9(zraVar);
        }
        return new fh9(lm1.D(this.c, bc2Var, false, this.e));
    }
}
