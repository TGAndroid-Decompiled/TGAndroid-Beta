package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class mw2 implements it7, p69 {
    public final ax2 a;

    public mw2(ax2 ax2Var) {
        this.a = ax2Var;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        this.a.q = gl.I0(i5dVar, false);
        return i5dVar;
    }

    @Override
    public final void a(View view, e79 e79Var, boolean z, boolean z2) {
        if (e79Var != null) {
            ax2 ax2Var = this.a;
            n53 reactionsWindow = ax2Var.P.getReactionsWindow();
            boolean contains = ax2Var.o.contains(e79Var.f);
            ArrayList arrayList = ax2Var.o;
            if (contains) {
                if (arrayList.size() > 1) {
                    ax2Var.o.remove(e79Var.f);
                } else {
                    return;
                }
            } else {
                arrayList.add(e79Var.f);
                if (ax2Var.o.size() > 7) {
                    ax2Var.o.remove(0);
                }
            }
            ax2Var.P.setSelectedEmojis(ax2Var.o);
            if (reactionsWindow != null) {
                j53 j53Var = reactionsWindow.m;
                ax2Var.P.m(null, null, false);
                if (j53Var != null) {
                    j53Var.setSelectedReactions(ax2Var.o);
                    j53Var.setRecentReactions(ax2Var.P.W);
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
    public final void k() {
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
