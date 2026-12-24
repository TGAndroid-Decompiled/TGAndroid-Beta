package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class ry2 implements l18, gf9 {
    public final fz2 a;

    public ry2(fz2 fz2Var) {
        this.a = fz2Var;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        this.a.q = bm.J0(bhdVar, false);
        return bhdVar;
    }

    @Override
    public final void b(View view, vf9 vf9Var, boolean z, boolean z2) {
        if (vf9Var != null) {
            fz2 fz2Var = this.a;
            u73 reactionsWindow = fz2Var.P.getReactionsWindow();
            boolean contains = fz2Var.o.contains(vf9Var.f);
            ArrayList arrayList = fz2Var.o;
            if (contains) {
                if (arrayList.size() > 1) {
                    fz2Var.o.remove(vf9Var.f);
                } else {
                    return;
                }
            } else {
                arrayList.add(vf9Var.f);
                if (fz2Var.o.size() > 7) {
                    fz2Var.o.remove(0);
                }
            }
            fz2Var.P.setSelectedEmojis(fz2Var.o);
            if (reactionsWindow != null) {
                q73 q73Var = reactionsWindow.m;
                fz2Var.P.m(null, null, false);
                if (q73Var != null) {
                    q73Var.setSelectedReactions(fz2Var.o);
                    q73Var.setRecentReactions(fz2Var.P.W);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final boolean p() {
        return false;
    }

    @Override
    public final void y() {
    }

    @Override
    public final void w(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
