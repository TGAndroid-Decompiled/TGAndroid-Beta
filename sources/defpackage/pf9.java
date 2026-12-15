package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class pf9 extends og9 implements hp5 {
    public final ymc a;
    public final dg9 b;
    public final int c;
    public final boolean d;

    public pf9(dg9 dg9Var, ymc ymcVar, int i, boolean z) {
        this.b = dg9Var;
        this.a = ymcVar;
        this.c = i;
        this.d = z;
    }

    @Override
    public final void a(sob sobVar, RectF rectF) {
        sobVar.b = true;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, bh9 bh9Var) {
        int b;
        boolean z;
        int M;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            eh9 V = recyclerView.V(view);
            ig9 adapter = recyclerView.getAdapter();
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
        if (recyclerView instanceof dg9) {
            ((dg9) recyclerView).W0(canvas);
        }
    }
}
