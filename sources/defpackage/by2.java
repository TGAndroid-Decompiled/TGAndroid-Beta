package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class by2 implements t18, me9 {
    public final oy2 a;

    public by2(oy2 oy2Var) {
        this.a = oy2Var;
    }

    @Override
    public final void B(View view, af9 af9Var, boolean z, boolean z2) {
        if (af9Var != null) {
            oy2 oy2Var = this.a;
            c73 reactionsWindow = oy2Var.P.getReactionsWindow();
            boolean contains = oy2Var.o.contains(af9Var.f);
            ArrayList arrayList = oy2Var.o;
            if (contains) {
                if (arrayList.size() > 1) {
                    oy2Var.o.remove(af9Var.f);
                } else {
                    return;
                }
            } else {
                arrayList.add(af9Var.f);
                if (oy2Var.o.size() > 7) {
                    oy2Var.o.remove(0);
                }
            }
            oy2Var.P.setSelectedEmojis(oy2Var.o);
            if (reactionsWindow != null) {
                y63 y63Var = reactionsWindow.m;
                oy2Var.P.m(null, null, false);
                if (y63Var != null) {
                    y63Var.setSelectedReactions(oy2Var.o);
                    y63Var.setRecentReactions(oy2Var.P.c0);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override
    public final boolean J() {
        return true;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean n0() {
        return false;
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        this.a.q = nm.J0(b4gVar, false);
        return b4gVar;
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void a0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
