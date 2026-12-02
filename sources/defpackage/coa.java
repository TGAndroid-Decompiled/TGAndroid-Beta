package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;
public final class coa extends lc9 {
    public final Context c;
    public final int d;
    public final stb e;
    public final aoa f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public yla r;
    public final uoa s;

    public coa(uoa uoaVar, Context context, int i, stb stbVar) {
        this.s = uoaVar;
        this.c = context;
        this.d = i;
        this.e = stbVar;
        this.f = new aoa(this, i, stbVar);
        E();
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList c = this.s.w1[8].c();
        int i = 0;
        for (int i2 = 0; i2 < c.size(); i2++) {
            t87 t87Var = (t87) c.get(i2);
            if (t87Var.X != i) {
                int i3 = t87Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = pf6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                t87 t87Var2 = new t87(this.d, tL_message, false, false);
                t87Var2.D = 10;
                t87Var2.U = 1;
                t87Var2.l0 = true;
                arrayList.add(t87Var2);
                i = t87Var.X;
            }
            arrayList.add(t87Var);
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
                return ((t87) arrayList.get(i)).U;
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
    public final void t(pd9 pd9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                t87 t87Var = (t87) arrayList.get(i);
                int i2 = pd9Var.f;
                View view = pd9Var.a;
                if (i2 == 0) {
                    ((ld2) view).z3(t87Var, null, false, false, false, false);
                } else {
                    ((em1) view).setMessageObject(t87Var);
                }
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        if (i == 0) {
            boa boaVar = new boa(this.c, this.d, false, null, this.e);
            boaVar.setDelegate(this.f);
            return new pd9(boaVar);
        }
        return new pd9(new em1(this.e, this.c, false));
    }
}
