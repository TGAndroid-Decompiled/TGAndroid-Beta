package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class ai4 extends qa9 {
    public final Context c;
    public final ci4 d;

    public ai4(ci4 ci4Var, Context context) {
        this.d = ci4Var;
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    @Override
    public final int b() {
        ci4 ci4Var = this.d;
        ArrayList arrayList = ci4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(arrayList.size() / ci4Var.s)) + (!ci4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        ci4 ci4Var = this.d;
        if (i < ((int) Math.ceil(ci4Var.f.size() / ci4Var.s))) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        boolean z2;
        ci4 ci4Var = this.d;
        th4 th4Var = ci4Var.T;
        ArrayList arrayList = ci4Var.f;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        boolean z3 = true;
        if (i2 == 0) {
            dna dnaVar = (dna) view;
            dnaVar.setItemsCount(ci4Var.s);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            dnaVar.setIsFirst(z2);
            int i3 = 0;
            while (true) {
                byte b = ci4Var.s;
                if (i3 < b) {
                    int i4 = (b * i) + i3;
                    if (i4 < arrayList.size()) {
                        a77 a77Var = (a77) arrayList.get(i4);
                        dnaVar.c(i3, arrayList.indexOf(a77Var), a77Var);
                        if (ci4Var.p0.u()) {
                            int e1 = a77Var.e1();
                            th4Var.a = a77.B0(a77Var.k);
                            th4Var.b = e1;
                            dnaVar.b(i3, ci4Var.p0.d(th4Var), true);
                        } else {
                            dnaVar.b(i3, false, true);
                        }
                    } else {
                        dnaVar.c(i3, i4, null);
                    }
                    i3++;
                } else {
                    dnaVar.requestLayout();
                    return;
                }
            }
        } else if (i2 == 3) {
            ag3 ag3Var = (ag3) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            ag3Var.t2 = z;
            a77 a77Var2 = (a77) arrayList.get(i);
            if (ag3Var.getMessage() == null || ag3Var.getMessage().e1() != a77Var2.e1()) {
                z3 = false;
            }
            ag3Var.P = ci4Var.q0;
            ag3Var.f0(a77.B0(a77Var2.k), a77Var2, a77Var2.k.date, false, false);
            if (ci4Var.p0.u()) {
                int e12 = a77Var2.e1();
                th4Var.a = a77.B0(a77Var2.k);
                th4Var.b = e12;
                ag3Var.e0(ci4Var.p0.d(th4Var), z3);
                return;
            }
            ag3Var.e0(false, z3);
        } else if (i2 == 1) {
            byte b2 = ci4Var.s;
            ((ul4) view).w = b2 - ((((int) Math.ceil(arrayList.size() / ci4Var.s)) * b2) - arrayList.size());
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        oh4 oh4Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                oh4Var = new oh4((byte) 1, context, this);
                oh4Var.setIsSingleCell(true);
                oh4Var.setViewType(2);
            } else {
                ?? p75Var = new p75(context, null);
                p75Var.setBackgroundColor(xrb.w0(null, xrb.e7, false) & (-218103809));
                oh4Var = p75Var;
            }
        } else {
            ?? frameLayout = new FrameLayout(context);
            Paint paint = new Paint();
            frameLayout.n = paint;
            frameLayout.s = wec.t0;
            frameLayout.r = true;
            paint.setColor(xrb.w0(null, xrb.Ci, false));
            frameLayout.b = new a77[6];
            frameLayout.a = new zma[6];
            frameLayout.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                frameLayout.a[i2] = new zma(frameLayout, context);
                frameLayout.addView(frameLayout.a[i2]);
                frameLayout.a[i2].setVisibility(4);
                frameLayout.a[i2].setTag(Integer.valueOf(i2));
                frameLayout.a[i2].setOnClickListener(new cr8(frameLayout, (byte) 27));
                frameLayout.a[i2].setOnLongClickListener(new ys(frameLayout, (byte) 17));
            }
            frameLayout.setDelegate(new zh4(this, (byte) 0));
            oh4Var = frameLayout;
        }
        return uv6.h(oh4Var, oh4Var, -1, -2);
    }
}
