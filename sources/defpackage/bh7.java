package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class bh7 extends no9 {
    public final Context c;
    public final po0 d;
    public final e30 e;
    public final boolean f;
    public final kd8 h;

    public bh7(kd8 kd8Var, Context context, po0 po0Var, e30 e30Var, boolean z) {
        this.h = kd8Var;
        this.c = context;
        this.d = po0Var;
        this.e = e30Var;
        this.f = z;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.x0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.x0;
        return xd2.c((vh7) arrayList.get((arrayList.size() - 1) - i)).ordinal();
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        boolean z2;
        nh7 e;
        boolean z3;
        kd8 kd8Var = this.h;
        ArrayList arrayList = kd8Var.x0;
        vh7 vh7Var = (vh7) arrayList.get((arrayList.size() - 1) - i);
        View view = pp9Var.a;
        if (view instanceof wf2) {
            wf2 wf2Var = (wf2) view;
            qh7 qh7Var = kd8Var.y0;
            if (qh7Var != null && (e = qh7Var.e(vh7Var)) != null) {
                if (e.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            qh7 qh7Var2 = kd8Var.y0;
            if (qh7Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            wf2Var.M3(vh7Var, qh7Var2, z2, z, false);
        } else if (view instanceof zn1) {
            ((zn1) view).setMessageObject(vh7Var);
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        dh7 dh7Var = this.h.I0;
        xd2 xd2Var = xd2.P[i];
        boolean b = xd2Var.b();
        Context context = this.c;
        if (b) {
            zn1 x = zn1.x(context, xd2Var, false, dh7Var);
            to0 to0Var = new to0(this.d, x, 10, false);
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTypeface(an.o());
            textPaint.setTextSize(an.M(Math.max(16, pxa.S0) - 2));
            textPaint.setColor(-1);
            x.setPaintsOverride(new t63(this, textPaint, to0Var));
            return new pp9(x);
        }
        ah7 ah7Var = new ah7(this, context, mfe.w0, dh7Var);
        ah7Var.l6 = true;
        return new pp9(ah7Var);
    }
}
