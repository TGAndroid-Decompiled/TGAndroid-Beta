package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ha7 extends dg9 {
    public final Context c;
    public final cn0 d;
    public final v10 e;
    public final boolean f;
    public final j58 h;

    public ha7(j58 j58Var, Context context, cn0 cn0Var, v10 v10Var, boolean z) {
        this.h = j58Var;
        this.c = context;
        this.d = cn0Var;
        this.e = v10Var;
        this.f = z;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.u0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.u0;
        return bc2.c((bb7) arrayList.get((arrayList.size() - 1) - i)).ordinal();
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        boolean z;
        boolean z2;
        ta7 d;
        boolean z3;
        j58 j58Var = this.h;
        ArrayList arrayList = j58Var.u0;
        bb7 bb7Var = (bb7) arrayList.get((arrayList.size() - 1) - i);
        View view = fh9Var.a;
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            wa7 wa7Var = j58Var.v0;
            if (wa7Var != null && (d = wa7Var.d(bb7Var)) != null) {
                if (d.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            wa7 wa7Var2 = j58Var.v0;
            if (wa7Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            yd2Var.B3(bb7Var, wa7Var2, z2, z, false, false);
        } else if (view instanceof lm1) {
            ((lm1) view).setMessageObject(bb7Var);
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        ja7 ja7Var = this.h.F0;
        bc2 bc2Var = bc2.M[i];
        boolean b = bc2Var.b();
        Context context = this.c;
        if (b) {
            lm1 D = lm1.D(context, bc2Var, false, ja7Var);
            gn0 gn0Var = new gn0(this.d, D, 10, false);
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTypeface(bm.o());
            textPaint.setTextSize(bm.M(Math.max(16, hoa.S0) - 2));
            textPaint.setColor(-1);
            D.setPaintsOverride(new lp3(this, textPaint, gn0Var, false, (byte) 20));
            return new fh9(D);
        }
        ga7 ga7Var = new ga7(this, context, glc.t0, ja7Var);
        ga7Var.i6 = true;
        return new fh9(ga7Var);
    }
}
