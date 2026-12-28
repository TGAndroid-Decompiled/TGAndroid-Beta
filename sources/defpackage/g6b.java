package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
public final class g6b implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final wie d;
    public final long e;
    public final KeyEvent.Callback f;
    public final Object h;
    public final Object n;
    public final Context r;
    public final Object s;

    public g6b(v61 v61Var, int i, qqc qqcVar, dz0[] dz0VarArr, long j, Activity activity, wie wieVar, boolean z, String str) {
        this.f = v61Var;
        this.b = i;
        this.h = qqcVar;
        this.n = dz0VarArr;
        this.e = j;
        this.r = activity;
        this.d = wieVar;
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
                v61 v61Var = (v61) callback;
                qqc qqcVar = (qqc) obj3;
                dz0[] dz0VarArr = (dz0[]) obj2;
                Activity activity = (Activity) this.r;
                String str2 = (String) obj;
                if (!v61Var.U) {
                    int i2 = this.b;
                    o5b v = o5b.v(i2, false);
                    long j = this.e;
                    v00 v00Var = new v00(v61Var, qqcVar, i2, dz0VarArr, j, (byte) 11);
                    if (v.f.amount < qqcVar.pricing.amount) {
                        long j2 = qqcVar.pricing.amount;
                        if (z) {
                            i = 8;
                        } else if (j < 0) {
                            i = 2;
                        } else {
                            i = 7;
                        }
                        new h7b(activity, this.d, j2, i, str2, v00Var, j).show();
                        return;
                    }
                    v00Var.run();
                    return;
                }
                return;
            default:
                j8b j8bVar = (j8b) callback;
                xa7 xa7Var = (xa7) obj3;
                yv1 yv1Var = (yv1) obj2;
                tub tubVar = (tub) obj;
                if (!j8bVar.M1) {
                    long value = j8bVar.r1.getValue();
                    if ((j8bVar.K1 != null || (xa7Var != null && yv1Var != null)) && j8bVar.Q1 == null) {
                        int i3 = this.b;
                        if (gj7.w1(i3).B2()) {
                            jog.b(i3);
                            return;
                        }
                        o5b v2 = o5b.v(i3, false);
                        mg7 mg7Var = new mg7(j8bVar, value, v2, xa7Var, yv1Var, (byte) 21);
                        if (v2.e && v2.m().amount < value) {
                            Context context = this.r;
                            wie wieVar = this.d;
                            long j3 = this.e;
                            if (z) {
                                new h7b(context, wieVar, value, 17, fj3.r(i3, j3), mg7Var, j3).show();
                                return;
                            }
                            if (tubVar == null) {
                                str = "";
                            } else {
                                str = tubVar.title;
                            }
                            new h7b(context, wieVar, value, 5, str, mg7Var, j3).show();
                            return;
                        }
                        mg7Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public g6b(j8b j8bVar, xa7 xa7Var, yv1 yv1Var, int i, boolean z, Context context, wie wieVar, long j, tub tubVar) {
        this.f = j8bVar;
        this.h = xa7Var;
        this.n = yv1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = wieVar;
        this.e = j;
        this.s = tubVar;
    }
}
