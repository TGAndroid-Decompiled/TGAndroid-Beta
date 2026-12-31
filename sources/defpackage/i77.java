package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class i77 extends qb9 {
    public final Context c;
    public final nn0 d;
    public final k20 e;
    public final boolean f;
    public final y28 h;

    public i77(y28 y28Var, Context context, nn0 nn0Var, k20 k20Var, boolean z) {
        this.h = y28Var;
        this.c = context;
        this.d = nn0Var;
        this.e = k20Var;
        this.f = z;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.x0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.x0;
        return na2.c((z77) arrayList.get((arrayList.size() - 1) - i)).ordinal();
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        boolean z2;
        r77 e;
        boolean z3;
        y28 y28Var = this.h;
        ArrayList arrayList = y28Var.x0;
        z77 z77Var = (z77) arrayList.get((arrayList.size() - 1) - i);
        View view = rc9Var.a;
        if (view instanceof hc2) {
            hc2 hc2Var = (hc2) view;
            u77 u77Var = y28Var.y0;
            if (u77Var != null && (e = u77Var.e(z77Var)) != null) {
                if (e.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            u77 u77Var2 = y28Var.y0;
            if (u77Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            hc2Var.O3(z77Var, u77Var2, z2, z, false);
        } else if (view instanceof wl1) {
            ((wl1) view).setMessageObject(z77Var);
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        j77 j77Var = this.h.I0;
        na2 na2Var = na2.P[i];
        boolean b = na2Var.b();
        Context context = this.c;
        if (b) {
            wl1 y = wl1.y(context, na2Var, false, j77Var);
            rn0 rn0Var = new rn0(this.d, y, 10, false);
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTypeface(pm.o());
            textPaint.setTextSize(pm.M(Math.max(16, oia.S0) - 2));
            textPaint.setColor(-1);
            y.setPaintsOverride(new c27(this, textPaint, rn0Var, (byte) 2));
            return new rc9(y);
        }
        h77 h77Var = new h77(this, context, zhf.w0, j77Var);
        h77Var.l6 = true;
        return new rc9(h77Var);
    }
}
