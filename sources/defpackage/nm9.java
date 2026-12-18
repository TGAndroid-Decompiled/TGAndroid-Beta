package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class nm9 extends mn9 implements cu5 {
    public final zvc a;
    public final bn9 b;
    public final int c;
    public final boolean d;

    public nm9(bn9 bn9Var, zvc zvcVar, int i, boolean z) {
        this.b = bn9Var;
        this.a = zvcVar;
        this.c = i;
        this.d = z;
    }

    @Override
    public final void a(xwb xwbVar, RectF rectF) {
        xwbVar.b = true;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, zn9 zn9Var) {
        int b;
        boolean z;
        int M;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            co9 W = recyclerView.W(view);
            gn9 adapter = recyclerView.getAdapter();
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
                        M = cm.M(4.0f);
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
        if (recyclerView instanceof bn9) {
            ((bn9) recyclerView).W0(canvas);
        }
    }
}
