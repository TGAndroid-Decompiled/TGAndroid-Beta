package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class mf9 extends lg9 implements fp5 {
    public final rmc a;
    public final ag9 b;
    public final int c;
    public final boolean d;

    public mf9(ag9 ag9Var, rmc rmcVar, int i, boolean z) {
        this.b = ag9Var;
        this.a = rmcVar;
        this.c = i;
        this.d = z;
    }

    @Override
    public final void a(lob lobVar, RectF rectF) {
        lobVar.b = true;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, yg9 yg9Var) {
        int b;
        boolean z;
        int M;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            bh9 V = recyclerView.V(view);
            fg9 adapter = recyclerView.getAdapter();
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
        if (recyclerView instanceof ag9) {
            ((ag9) recyclerView).W0(canvas);
        }
    }
}
