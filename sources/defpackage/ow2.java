package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class ow2 implements qu7, v79 {
    public final cx2 a;

    public ow2(cx2 cx2Var) {
        this.a = cx2Var;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        this.a.q = hl.I0(a7dVar, false);
        return a7dVar;
    }

    @Override
    public final void a(View view, k89 k89Var, boolean z, boolean z2) {
        if (k89Var != null) {
            cx2 cx2Var = this.a;
            p53 reactionsWindow = cx2Var.P.getReactionsWindow();
            boolean contains = cx2Var.o.contains(k89Var.f);
            ArrayList arrayList = cx2Var.o;
            if (contains) {
                if (arrayList.size() > 1) {
                    cx2Var.o.remove(k89Var.f);
                } else {
                    return;
                }
            } else {
                arrayList.add(k89Var.f);
                if (cx2Var.o.size() > 7) {
                    cx2Var.o.remove(0);
                }
            }
            cx2Var.P.setSelectedEmojis(cx2Var.o);
            if (reactionsWindow != null) {
                l53 l53Var = reactionsWindow.m;
                cx2Var.P.m(null, null, false);
                if (l53Var != null) {
                    l53Var.setSelectedReactions(cx2Var.o);
                    l53Var.setRecentReactions(cx2Var.P.W);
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
    public final boolean q() {
        return false;
    }

    @Override
    public final void n() {
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
