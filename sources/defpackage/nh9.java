package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class nh9 extends mi9 implements vp5 {
    public final dqc a;
    public final bi9 b;
    public final int c;
    public final boolean d;

    public nh9(bi9 bi9Var, dqc dqcVar, int i, boolean z) {
        this.b = bi9Var;
        this.a = dqcVar;
        this.c = i;
        this.d = z;
    }

    @Override
    public final void a(erb erbVar, RectF rectF) {
        erbVar.b = true;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, zi9 zi9Var) {
        int b;
        boolean z;
        int M;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            cj9 W = recyclerView.W(view);
            gi9 adapter = recyclerView.getAdapter();
            if (W != null && adapter != null && (b = W.b()) != -1) {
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
        this.b.X0(canvas);
        canvas.restore();
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof bi9) {
            ((bi9) recyclerView).X0(canvas);
        }
    }
}
