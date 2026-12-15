package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ga7 extends cg9 {
    public final Context c;
    public final cn0 d;
    public final v10 e;
    public final boolean f;
    public final i58 h;

    public ga7(i58 i58Var, Context context, cn0 cn0Var, v10 v10Var, boolean z) {
        this.h = i58Var;
        this.c = context;
        this.d = cn0Var;
        this.e = v10Var;
        this.f = z;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.u0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.u0;
        return bc2.c((ab7) arrayList.get((arrayList.size() - 1) - i)).ordinal();
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        boolean z2;
        sa7 d;
        boolean z3;
        i58 i58Var = this.h;
        ArrayList arrayList = i58Var.u0;
        ab7 ab7Var = (ab7) arrayList.get((arrayList.size() - 1) - i);
        View view = eh9Var.a;
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            va7 va7Var = i58Var.v0;
            if (va7Var != null && (d = va7Var.d(ab7Var)) != null) {
                if (d.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            va7 va7Var2 = i58Var.v0;
            if (va7Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            yd2Var.B3(ab7Var, va7Var2, z2, z, false, false);
        } else if (view instanceof lm1) {
            ((lm1) view).setMessageObject(ab7Var);
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        ia7 ia7Var = this.h.F0;
        bc2 bc2Var = bc2.M[i];
        boolean b = bc2Var.b();
        Context context = this.c;
        if (b) {
            lm1 D = lm1.D(context, bc2Var, false, ia7Var);
            gn0 gn0Var = new gn0(this.d, D, 10, false);
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTypeface(bm.o());
            textPaint.setTextSize(bm.M(Math.max(16, goa.S0) - 2));
            textPaint.setColor(-1);
            D.setPaintsOverride(new lp3(this, textPaint, gn0Var, false, (byte) 20));
            return new eh9(D);
        }
        fa7 fa7Var = new fa7(this, context, dlc.t0, ia7Var);
        fa7Var.i6 = true;
        return new eh9(fa7Var);
    }
}
