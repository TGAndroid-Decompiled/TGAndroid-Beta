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
    public zla r;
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
            u87 u87Var = (u87) c.get(i2);
            if (u87Var.X != i) {
                int i3 = u87Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = qf6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                u87 u87Var2 = new u87(this.d, tL_message, false, false);
                u87Var2.D = 10;
                u87Var2.U = 1;
                u87Var2.l0 = true;
                arrayList.add(u87Var2);
                i = u87Var.X;
            }
            arrayList.add(u87Var);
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
                return ((u87) arrayList.get(i)).U;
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
                u87 u87Var = (u87) arrayList.get(i);
                int i2 = pd9Var.f;
                View view = pd9Var.a;
                if (i2 == 0) {
                    ((md2) view).z3(u87Var, null, false, false, false, false);
                } else {
                    ((fm1) view).setMessageObject(u87Var);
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
        return new pd9(new fm1(this.e, this.c, false));
    }
}
