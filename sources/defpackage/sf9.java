package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class sf9 extends rg9 implements kp5 {
    public final dnc a;
    public final gg9 b;
    public final int c;
    public final boolean d;

    public sf9(gg9 gg9Var, dnc dncVar, int i, boolean z) {
        this.b = gg9Var;
        this.a = dncVar;
        this.c = i;
        this.d = z;
    }

    @Override
    public final void a(xob xobVar, RectF rectF) {
        xobVar.b = true;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, eh9 eh9Var) {
        int b;
        boolean z;
        int M;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            hh9 V = recyclerView.V(view);
            lg9 adapter = recyclerView.getAdapter();
            if (V != null && adapter != null && (b = V.b()) != -1) {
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
                        M = bm.M(4.0f);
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
        this.b.W0(canvas);
        canvas.restore();
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof gg9) {
            ((gg9) recyclerView).W0(canvas);
        }
    }
}
