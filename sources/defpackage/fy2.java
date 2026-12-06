package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class fy2 implements by7, hb9 {
    public final ty2 a;

    public fy2(ty2 ty2Var) {
        this.a = ty2Var;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void p(View view, wb9 wb9Var, boolean z, boolean z2) {
        if (wb9Var != null) {
            ty2 ty2Var = this.a;
            h73 reactionsWindow = ty2Var.P.getReactionsWindow();
            boolean contains = ty2Var.o.contains(wb9Var.f);
            ArrayList arrayList = ty2Var.o;
            if (contains) {
                if (arrayList.size() > 1) {
                    ty2Var.o.remove(wb9Var.f);
                } else {
                    return;
                }
            } else {
                arrayList.add(wb9Var.f);
                if (ty2Var.o.size() > 7) {
                    ty2Var.o.remove(0);
                }
            }
            ty2Var.P.setSelectedEmojis(ty2Var.o);
            if (reactionsWindow != null) {
                d73 d73Var = reactionsWindow.m;
                ty2Var.P.m(null, null, false);
                if (d73Var != null) {
                    d73Var.setSelectedReactions(ty2Var.o);
                    d73Var.setRecentReactions(ty2Var.P.W);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override
    public final boolean r() {
        return true;
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        this.a.q = ul.I0(zadVar, false);
        return zadVar;
    }

    @Override
    public final void z() {
    }

    @Override
    public final void v(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
