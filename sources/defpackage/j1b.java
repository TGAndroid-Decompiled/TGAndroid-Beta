package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;
public final class j1b extends to9 {
    public final Context c;
    public final int d;
    public final h8c e;
    public final h1b f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public kza r;
    public final a2b s;

    public j1b(a2b a2bVar, Context context, int i, h8c h8cVar) {
        this.s = a2bVar;
        this.c = context;
        this.d = i;
        this.e = h8cVar;
        this.f = new h1b(this, i, h8cVar);
        E();
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList arrayList2 = this.s.i1[8].a;
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            fi7 fi7Var = (fi7) arrayList2.get(i2);
            if (fi7Var.X != i) {
                int i3 = fi7Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = xo6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                fi7 fi7Var2 = new fi7(this.d, tL_message, false, false);
                fi7Var2.D = 10;
                fi7Var2.U = fe2.b;
                fi7Var2.l0 = true;
                arrayList.add(fi7Var2);
                i = fi7Var.X;
            }
            arrayList.add(fi7Var);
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
                return fe2.c((fi7) arrayList.get(i)).ordinal();
            }
        }
        fe2 fe2Var = fe2.a;
        return 0;
    }

    @Override
    public final void f() {
        E();
        super.f();
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                fi7 fi7Var = (fi7) arrayList.get(i);
                fe2 fe2Var = fe2.P[vp9Var.f];
                fe2 fe2Var2 = fe2.a;
                View view = vp9Var.a;
                if (fe2Var == fe2Var2) {
                    ((eg2) view).L3(fi7Var, null, false, false, false);
                } else {
                    ((fo1) view).setMessageObject(fi7Var);
                }
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        fe2 fe2Var = fe2.P[i];
        if (fe2Var == fe2.a) {
            i1b i1bVar = new i1b(this.c, this.d, false, null, this.e);
            i1bVar.setDelegate(this.f);
            return new vp9(i1bVar);
        }
        return new vp9(fo1.z(this.c, fe2Var, false, this.e));
    }
}
