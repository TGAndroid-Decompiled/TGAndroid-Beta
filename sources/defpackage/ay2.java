package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class ay2 implements ux7, ya9 {
    public final oy2 a;

    public ay2(oy2 oy2Var) {
        this.a = oy2Var;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        this.a.q = pl.I0(tadVar, false);
        return tadVar;
    }

    @Override
    public final void j(View view, nb9 nb9Var, boolean z, boolean z2) {
        if (nb9Var != null) {
            oy2 oy2Var = this.a;
            d73 reactionsWindow = oy2Var.P.getReactionsWindow();
            boolean contains = oy2Var.o.contains(nb9Var.f);
            ArrayList arrayList = oy2Var.o;
            if (contains) {
                if (arrayList.size() > 1) {
                    oy2Var.o.remove(nb9Var.f);
                } else {
                    return;
                }
            } else {
                arrayList.add(nb9Var.f);
                if (oy2Var.o.size() > 7) {
                    oy2Var.o.remove(0);
                }
            }
            oy2Var.P.setSelectedEmojis(oy2Var.o);
            if (reactionsWindow != null) {
                z63 z63Var = reactionsWindow.m;
                oy2Var.P.m(null, null, false);
                if (z63Var != null) {
                    z63Var.setSelectedReactions(oy2Var.o);
                    z63Var.setRecentReactions(oy2Var.P.W);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final void s() {
    }

    @Override
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
