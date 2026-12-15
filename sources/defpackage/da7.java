package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class da7 extends zf9 {
    public final Context c;
    public final cn0 d;
    public final v10 e;
    public final boolean f;
    public final f58 h;

    public da7(f58 f58Var, Context context, cn0 cn0Var, v10 v10Var, boolean z) {
        this.h = f58Var;
        this.c = context;
        this.d = cn0Var;
        this.e = v10Var;
        this.f = z;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.u0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.u0;
        return bc2.c((xa7) arrayList.get((arrayList.size() - 1) - i)).ordinal();
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        boolean z2;
        pa7 d;
        boolean z3;
        f58 f58Var = this.h;
        ArrayList arrayList = f58Var.u0;
        xa7 xa7Var = (xa7) arrayList.get((arrayList.size() - 1) - i);
        View view = bh9Var.a;
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            sa7 sa7Var = f58Var.v0;
            if (sa7Var != null && (d = sa7Var.d(xa7Var)) != null) {
                if (d.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            sa7 sa7Var2 = f58Var.v0;
            if (sa7Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            yd2Var.A3(xa7Var, sa7Var2, z2, z, false, false);
        } else if (view instanceof lm1) {
            ((lm1) view).setMessageObject(xa7Var);
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        fa7 fa7Var = this.h.F0;
        bc2 bc2Var = bc2.M[i];
        boolean b = bc2Var.b();
        Context context = this.c;
        if (b) {
            lm1 D = lm1.D(context, bc2Var, false, fa7Var);
            gn0 gn0Var = new gn0(this.d, D, 10, false);
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTypeface(bm.o());
            textPaint.setTextSize(bm.M(Math.max(16, doa.S0) - 2));
            textPaint.setColor(-1);
            D.setPaintsOverride(new jp3(this, textPaint, gn0Var, false, (byte) 20));
            return new bh9(D);
        }
        ca7 ca7Var = new ca7(this, context, wkc.t0, fa7Var);
        ca7Var.i6 = true;
        return new bh9(ca7Var);
    }
}
