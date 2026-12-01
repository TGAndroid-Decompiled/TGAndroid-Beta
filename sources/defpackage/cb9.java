package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class cb9 extends ec9 implements yl5 {
    public final qhc a;
    public final qb9 b;
    public final int c;
    public final boolean d;

    public cb9(qb9 qb9Var, qhc qhcVar, int i, boolean z) {
        this.b = qb9Var;
        this.a = qhcVar;
        this.c = i;
        this.d = z;
    }

    @Override
    public final void a(qjb qjbVar, RectF rectF) {
        qjbVar.b = true;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, sc9 sc9Var) {
        int b;
        boolean z;
        int M;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            vc9 U = recyclerView.U(view);
            yb9 adapter = recyclerView.getAdapter();
            if (U != null && adapter != null && (b = U.b()) != -1) {
                boolean z2 = false;
                if (b == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (b == adapter.b() - 1) {
                    z2 = true;
                }
                if (z) {
                    if (this.d) {
                        M = i;
                    } else {
                        M = gl.M(4.0f);
                    }
                    rect.top = M;
                }
                if (z2) {
                    rect.bottom = i;
                }
            }
        }
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.U0(canvas);
        canvas.restore();
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof qb9) {
            ((qb9) recyclerView).U0(canvas);
        }
    }
}
