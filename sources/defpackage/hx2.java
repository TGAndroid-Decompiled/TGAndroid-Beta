package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class hx2 implements uv7, x89 {
    public final vx2 a;

    public hx2(vx2 vx2Var) {
        this.a = vx2Var;
    }

    @Override
    public final void j(View view, m99 m99Var, boolean z, boolean z2) {
        if (m99Var != null) {
            vx2 vx2Var = this.a;
            k63 reactionsWindow = vx2Var.P.getReactionsWindow();
            boolean contains = vx2Var.o.contains(m99Var.f);
            ArrayList arrayList = vx2Var.o;
            if (contains) {
                if (arrayList.size() > 1) {
                    vx2Var.o.remove(m99Var.f);
                } else {
                    return;
                }
            } else {
                arrayList.add(m99Var.f);
                if (vx2Var.o.size() > 7) {
                    vx2Var.o.remove(0);
                }
            }
            vx2Var.P.setSelectedEmojis(vx2Var.o);
            if (reactionsWindow != null) {
                g63 g63Var = reactionsWindow.m;
                vx2Var.P.m(null, null, false);
                if (g63Var != null) {
                    g63Var.setSelectedReactions(vx2Var.o);
                    g63Var.setRecentReactions(vx2Var.P.W);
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
    public final boolean l() {
        return false;
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        this.a.q = gl.I0(e8dVar, false);
        return e8dVar;
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final void r() {
    }

    @Override
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
