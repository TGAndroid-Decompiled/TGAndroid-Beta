package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class jx2 implements st7, w69 {
    public final xx2 a;

    public jx2(xx2 xx2Var) {
        this.a = xx2Var;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        this.a.q = hm.H0(t5dVar, false);
        return t5dVar;
    }

    @Override
    public final void a(View view, l79 l79Var, boolean z, boolean z2) {
        if (l79Var != null) {
            xx2 xx2Var = this.a;
            l63 reactionsWindow = xx2Var.P.getReactionsWindow();
            boolean contains = xx2Var.o.contains(l79Var.f);
            ArrayList arrayList = xx2Var.o;
            if (contains) {
                if (arrayList.size() > 1) {
                    xx2Var.o.remove(l79Var.f);
                } else {
                    return;
                }
            } else {
                arrayList.add(l79Var.f);
                if (xx2Var.o.size() > 7) {
                    xx2Var.o.remove(0);
                }
            }
            xx2Var.P.setSelectedEmojis(xx2Var.o);
            if (reactionsWindow != null) {
                h63 h63Var = reactionsWindow.m;
                xx2Var.P.m(null, null, false);
                if (h63Var != null) {
                    h63Var.setSelectedReactions(xx2Var.o);
                    h63Var.setRecentReactions(xx2Var.P.W);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void m() {
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
