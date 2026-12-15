package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class uy2 implements wz7, jd9 {
    public final iz2 a;

    public uy2(iz2 iz2Var) {
        this.a = iz2Var;
    }

    @Override
    public final void m(View view, yd9 yd9Var, boolean z, boolean z2) {
        if (yd9Var != null) {
            iz2 iz2Var = this.a;
            z73 reactionsWindow = iz2Var.P.getReactionsWindow();
            boolean contains = iz2Var.o.contains(yd9Var.f);
            ArrayList arrayList = iz2Var.o;
            if (contains) {
                if (arrayList.size() > 1) {
                    iz2Var.o.remove(yd9Var.f);
                } else {
                    return;
                }
            } else {
                arrayList.add(yd9Var.f);
                if (iz2Var.o.size() > 7) {
                    iz2Var.o.remove(0);
                }
            }
            iz2Var.P.setSelectedEmojis(iz2Var.o);
            if (reactionsWindow != null) {
                v73 v73Var = reactionsWindow.m;
                iz2Var.P.m(null, null, false);
                if (v73Var != null) {
                    v73Var.setSelectedReactions(iz2Var.o);
                    v73Var.setRecentReactions(iz2Var.P.W);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override
    public final boolean n() {
        return true;
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        this.a.q = bm.I0(pddVar, false);
        return pddVar;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void u() {
    }

    @Override
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
