package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
public final class d1b implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final wue d;
    public final long e;
    public final KeyEvent.Callback f;
    public final Object h;
    public final Object n;
    public final Context r;
    public final Object s;

    public d1b(k61 k61Var, int i, fyc fycVar, sy0[] sy0VarArr, long j, Activity activity, wue wueVar, boolean z, String str) {
        this.f = k61Var;
        this.b = i;
        this.h = fycVar;
        this.n = sy0VarArr;
        this.e = j;
        this.r = activity;
        this.d = wueVar;
        this.c = z;
        this.s = str;
    }

    @Override
    public final void onClick(View view) {
        int i;
        String str;
        byte b = this.a;
        Object obj = this.s;
        boolean z = this.c;
        Object obj2 = this.n;
        Object obj3 = this.h;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                k61 k61Var = (k61) callback;
                fyc fycVar = (fyc) obj3;
                sy0[] sy0VarArr = (sy0[]) obj2;
                Activity activity = (Activity) this.r;
                String str2 = (String) obj;
                if (!k61Var.U) {
                    int i2 = this.b;
                    l0b v = l0b.v(i2, false);
                    long j = this.e;
                    t00 t00Var = new t00(k61Var, fycVar, i2, sy0VarArr, j, (byte) 12);
                    if (v.f.amount < fycVar.pricing.amount) {
                        long j2 = fycVar.pricing.amount;
                        if (z) {
                            i = 8;
                        } else if (j < 0) {
                            i = 2;
                        } else {
                            i = 7;
                        }
                        new c2b(activity, this.d, j2, i, str2, t00Var, j).show();
                        return;
                    }
                    t00Var.run();
                    return;
                }
                return;
            default:
                e3b e3bVar = (e3b) callback;
                z77 z77Var = (z77) obj3;
                wu1 wu1Var = (wu1) obj2;
                iqb iqbVar = (iqb) obj;
                if (!e3bVar.M1) {
                    long value = e3bVar.r1.getValue();
                    if ((e3bVar.K1 != null || (z77Var != null && wu1Var != null)) && e3bVar.Q1 == null) {
                        int i3 = this.b;
                        if (gg7.w1(i3).B2()) {
                            rzg.b(i3);
                            return;
                        }
                        l0b v2 = l0b.v(i3, false);
                        fd7 fd7Var = new fd7(e3bVar, value, v2, z77Var, wu1Var, (byte) 21);
                        if (v2.e && v2.m().amount < value) {
                            Context context = this.r;
                            wue wueVar = this.d;
                            long j3 = this.e;
                            if (z) {
                                new c2b(context, wueVar, value, 17, nth.r(i3, j3), fd7Var, j3).show();
                                return;
                            }
                            if (iqbVar == null) {
                                str = "";
                            } else {
                                str = iqbVar.title;
                            }
                            new c2b(context, wueVar, value, 5, str, fd7Var, j3).show();
                            return;
                        }
                        fd7Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public d1b(e3b e3bVar, z77 z77Var, wu1 wu1Var, int i, boolean z, Context context, wue wueVar, long j, iqb iqbVar) {
        this.f = e3bVar;
        this.h = z77Var;
        this.n = wu1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = wueVar;
        this.e = j;
        this.s = iqbVar;
    }
}
