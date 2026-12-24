package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class lh7 extends to9 {
    public final Context c;
    public final to0 d;
    public final g30 e;
    public final boolean f;
    public final pd8 h;

    public lh7(pd8 pd8Var, Context context, to0 to0Var, g30 g30Var, boolean z) {
        this.h = pd8Var;
        this.c = context;
        this.d = to0Var;
        this.e = g30Var;
        this.f = z;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.x0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.x0;
        return fe2.c((fi7) arrayList.get((arrayList.size() - 1) - i)).ordinal();
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        boolean z2;
        xh7 e;
        boolean z3;
        pd8 pd8Var = this.h;
        ArrayList arrayList = pd8Var.x0;
        fi7 fi7Var = (fi7) arrayList.get((arrayList.size() - 1) - i);
        View view = vp9Var.a;
        if (view instanceof eg2) {
            eg2 eg2Var = (eg2) view;
            ai7 ai7Var = pd8Var.y0;
            if (ai7Var != null && (e = ai7Var.e(fi7Var)) != null) {
                if (e.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            ai7 ai7Var2 = pd8Var.y0;
            if (ai7Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            eg2Var.L3(fi7Var, ai7Var2, z2, z, false);
        } else if (view instanceof fo1) {
            ((fo1) view).setMessageObject(fi7Var);
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        nh7 nh7Var = this.h.I0;
        fe2 fe2Var = fe2.P[i];
        boolean b = fe2Var.b();
        Context context = this.c;
        if (b) {
            fo1 z = fo1.z(context, fe2Var, false, nh7Var);
            xo0 xo0Var = new xo0(this.d, z, 10, false);
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTypeface(cn.o());
            textPaint.setTextSize(cn.M(Math.max(16, yxa.S0) - 2));
            textPaint.setColor(-1);
            z.setPaintsOverride(new b73(this, textPaint, xo0Var));
            return new vp9(z);
        }
        kh7 kh7Var = new kh7(this, context, hwc.w0, nh7Var);
        kh7Var.l6 = true;
        return new vp9(kh7Var);
    }
}
