package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class mw2 implements lx7, b99 {
    public final zw2 a;

    public mw2(zw2 zw2Var) {
        this.a = zw2Var;
    }

    @Override
    public final boolean C0() {
        return false;
    }

    @Override
    public final boolean O1() {
        return false;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        this.a.q = pm.J0(qbgVar, false);
        return qbgVar;
    }

    @Override
    public final void o0(View view, p99 p99Var, boolean z, boolean z2) {
        if (p99Var != null) {
            zw2 zw2Var = this.a;
            n53 reactionsWindow = zw2Var.P.getReactionsWindow();
            boolean contains = zw2Var.o.contains(p99Var.f);
            ArrayList arrayList = zw2Var.o;
            if (contains) {
                if (arrayList.size() > 1) {
                    zw2Var.o.remove(p99Var.f);
                } else {
                    return;
                }
            } else {
                arrayList.add(p99Var.f);
                if (zw2Var.o.size() > 7) {
                    zw2Var.o.remove(0);
                }
            }
            zw2Var.P.setSelectedEmojis(zw2Var.o);
            if (reactionsWindow != null) {
                j53 j53Var = reactionsWindow.m;
                zw2Var.P.m(null, null, false);
                if (j53Var != null) {
                    j53Var.setSelectedReactions(zw2Var.o);
                    j53Var.setRecentReactions(zw2Var.P.c0);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override
    public final boolean p0() {
        return true;
    }

    @Override
    public final void p1() {
    }

    @Override
    public final void o1(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
