package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class jb7 extends bh9 {
    public final Context c;
    public final tn0 d;
    public final p20 e;
    public final boolean f;
    public final i78 h;

    public jb7(i78 i78Var, Context context, tn0 tn0Var, p20 p20Var, boolean z) {
        this.h = i78Var;
        this.c = context;
        this.d = tn0Var;
        this.e = p20Var;
        this.f = z;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.x0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.x0;
        return vb2.c((dc7) arrayList.get((arrayList.size() - 1) - i)).ordinal();
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        boolean z2;
        ub7 e;
        boolean z3;
        i78 i78Var = this.h;
        ArrayList arrayList = i78Var.x0;
        dc7 dc7Var = (dc7) arrayList.get((arrayList.size() - 1) - i);
        View view = ci9Var.a;
        if (view instanceof pd2) {
            pd2 pd2Var = (pd2) view;
            xb7 xb7Var = i78Var.y0;
            if (xb7Var != null && (e = xb7Var.e(dc7Var)) != null) {
                if (e.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            xb7 xb7Var2 = i78Var.y0;
            if (xb7Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            pd2Var.O3(dc7Var, xb7Var2, z2, z, false);
        } else if (view instanceof pm1) {
            ((pm1) view).setMessageObject(dc7Var);
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        lb7 lb7Var = this.h.I0;
        vb2 vb2Var = vb2.P[i];
        boolean b = vb2Var.b();
        Context context = this.c;
        if (b) {
            pm1 z = pm1.z(context, vb2Var, false, lb7Var);
            xn0 xn0Var = new xn0(this.d, z, 10, false);
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTypeface(nm.o());
            textPaint.setTextSize(nm.M(Math.max(16, apa.S0) - 2));
            textPaint.setColor(-1);
            z.setPaintsOverride(new cl2(this, textPaint, xn0Var));
            return new ci9(z);
        }
        ib7 ib7Var = new ib7(this, context, t9f.w0, lb7Var);
        ib7Var.l6 = true;
        return new ci9(ib7Var);
    }
}
