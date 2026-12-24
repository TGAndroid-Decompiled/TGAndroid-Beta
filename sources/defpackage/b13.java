package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class b13 implements x78, am9 {
    public final p13 a;

    public b13(p13 p13Var) {
        this.a = p13Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        this.a.q = cn.J0(rqdVar, false);
        return rqdVar;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final void y(View view, pm9 pm9Var, boolean z, boolean z2) {
        if (pm9Var != null) {
            p13 p13Var = this.a;
            ga3 reactionsWindow = p13Var.P.getReactionsWindow();
            boolean contains = p13Var.o.contains(pm9Var.f);
            ArrayList arrayList = p13Var.o;
            if (contains) {
                if (arrayList.size() > 1) {
                    p13Var.o.remove(pm9Var.f);
                } else {
                    return;
                }
            } else {
                arrayList.add(pm9Var.f);
                if (p13Var.o.size() > 7) {
                    p13Var.o.remove(0);
                }
            }
            p13Var.P.setSelectedEmojis(p13Var.o);
            if (reactionsWindow != null) {
                ca3 ca3Var = reactionsWindow.m;
                p13Var.P.m(null, null, false);
                if (ca3Var != null) {
                    ca3Var.setSelectedReactions(p13Var.o);
                    ca3Var.setRecentReactions(p13Var.P.c0);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override
    public final boolean z() {
        return true;
    }

    @Override
    public final void M() {
    }

    @Override
    public final void H(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
