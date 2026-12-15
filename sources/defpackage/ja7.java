package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ja7 extends fg9 {
    public final Context c;
    public final cn0 d;
    public final v10 e;
    public final boolean f;
    public final l58 h;

    public ja7(l58 l58Var, Context context, cn0 cn0Var, v10 v10Var, boolean z) {
        this.h = l58Var;
        this.c = context;
        this.d = cn0Var;
        this.e = v10Var;
        this.f = z;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.u0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.u0;
        return bc2.c((db7) arrayList.get((arrayList.size() - 1) - i)).ordinal();
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        boolean z2;
        va7 d;
        boolean z3;
        l58 l58Var = this.h;
        ArrayList arrayList = l58Var.u0;
        db7 db7Var = (db7) arrayList.get((arrayList.size() - 1) - i);
        View view = hh9Var.a;
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            ya7 ya7Var = l58Var.v0;
            if (ya7Var != null && (d = ya7Var.d(db7Var)) != null) {
                if (d.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            ya7 ya7Var2 = l58Var.v0;
            if (ya7Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            yd2Var.B3(db7Var, ya7Var2, z2, z, false, false);
        } else if (view instanceof lm1) {
            ((lm1) view).setMessageObject(db7Var);
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        la7 la7Var = this.h.F0;
        bc2 bc2Var = bc2.M[i];
        boolean b = bc2Var.b();
        Context context = this.c;
        if (b) {
            lm1 D = lm1.D(context, bc2Var, false, la7Var);
            gn0 gn0Var = new gn0(this.d, D, 10, false);
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTypeface(bm.o());
            textPaint.setTextSize(bm.M(Math.max(16, joa.S0) - 2));
            textPaint.setColor(-1);
            D.setPaintsOverride(new lp3(this, textPaint, gn0Var, false, (byte) 20));
            return new hh9(D);
        }
        ia7 ia7Var = new ia7(this, context, ilc.t0, la7Var);
        ia7Var.i6 = true;
        return new hh9(ia7Var);
    }
}
