package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class hy2 implements ty7, dc9 {
    public final vy2 a;

    public hy2(vy2 vy2Var) {
        this.a = vy2Var;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        this.a.q = am.I0(kbdVar, false);
        return kbdVar;
    }

    @Override
    public final void l(View view, sc9 sc9Var, boolean z, boolean z2) {
        if (sc9Var != null) {
            vy2 vy2Var = this.a;
            l73 reactionsWindow = vy2Var.P.getReactionsWindow();
            boolean contains = vy2Var.o.contains(sc9Var.f);
            ArrayList arrayList = vy2Var.o;
            if (contains) {
                if (arrayList.size() > 1) {
                    vy2Var.o.remove(sc9Var.f);
                } else {
                    return;
                }
            } else {
                arrayList.add(sc9Var.f);
                if (vy2Var.o.size() > 7) {
                    vy2Var.o.remove(0);
                }
            }
            vy2Var.P.setSelectedEmojis(vy2Var.o);
            if (reactionsWindow != null) {
                h73 h73Var = reactionsWindow.m;
                vy2Var.P.m(null, null, false);
                if (h73Var != null) {
                    h73Var.setSelectedReactions(vy2Var.o);
                    h73Var.setRecentReactions(vy2Var.P.W);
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
    public final boolean y() {
        return false;
    }

    @Override
    public final void t() {
    }

    @Override
    public final void r(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
