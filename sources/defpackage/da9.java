package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class da9 extends db9 implements bl5 {
    public final ogc a;
    public final ra9 b;
    public final int c;
    public final boolean d;

    public da9(ra9 ra9Var, ogc ogcVar, int i, boolean z) {
        this.b = ra9Var;
        this.a = ogcVar;
        this.c = i;
        this.d = z;
    }

    @Override
    public final void a(oib oibVar, RectF rectF) {
        oibVar.b = true;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, rb9 rb9Var) {
        int b;
        boolean z;
        int M;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            ub9 U = recyclerView.U(view);
            xa9 adapter = recyclerView.getAdapter();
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
                        M = hl.M(4.0f);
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
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof ra9) {
            ((ra9) recyclerView).T0(canvas);
        }
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.T0(canvas);
        canvas.restore();
    }
}
