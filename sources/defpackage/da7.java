package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class da7 extends jf9 {
    public final Context c;
    public final tn0 d;
    public final p20 e;
    public final boolean f;
    public final q58 h;

    public da7(q58 q58Var, Context context, tn0 tn0Var, p20 p20Var, boolean z) {
        this.h = q58Var;
        this.c = context;
        this.d = tn0Var;
        this.e = p20Var;
        this.f = z;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.x0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.x0;
        return ub2.c((xa7) arrayList.get((arrayList.size() - 1) - i)).ordinal();
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        boolean z2;
        oa7 e;
        boolean z3;
        q58 q58Var = this.h;
        ArrayList arrayList = q58Var.x0;
        xa7 xa7Var = (xa7) arrayList.get((arrayList.size() - 1) - i);
        View view = kg9Var.a;
        if (view instanceof od2) {
            od2 od2Var = (od2) view;
            ra7 ra7Var = q58Var.y0;
            if (ra7Var != null && (e = ra7Var.e(xa7Var)) != null) {
                if (e.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            ra7 ra7Var2 = q58Var.y0;
            if (ra7Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            od2Var.M3(xa7Var, ra7Var2, z2, z, false);
        } else if (view instanceof om1) {
            ((om1) view).setMessageObject(xa7Var);
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        fa7 fa7Var = this.h.I0;
        ub2 ub2Var = ub2.P[i];
        boolean b = ub2Var.b();
        Context context = this.c;
        if (b) {
            om1 z = om1.z(context, ub2Var, false, fa7Var);
            xn0 xn0Var = new xn0(this.d, z, 10, false);
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTypeface(nm.o());
            textPaint.setTextSize(nm.M(Math.max(16, fna.S0) - 2));
            textPaint.setColor(-1);
            z.setPaintsOverride(new bl2(this, textPaint, xn0Var));
            return new kg9(z);
        }
        ca7 ca7Var = new ca7(this, context, b6f.w0, fa7Var);
        ca7Var.l6 = true;
        return new kg9(ca7Var);
    }
}
