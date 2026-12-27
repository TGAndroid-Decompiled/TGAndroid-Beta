package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ao9 extends zo9 implements av5 {
    public final rhe a;
    public final oo9 b;
    public final int c;
    public final boolean d;

    public ao9(oo9 oo9Var, rhe rheVar, int i, boolean z) {
        this.b = oo9Var;
        this.a = rheVar;
        this.c = i;
        this.d = z;
    }

    @Override
    public final void a(tyb tybVar, RectF rectF) {
        tybVar.b = true;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, mp9 mp9Var) {
        int b;
        boolean z;
        int M;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            pp9 W = recyclerView.W(view);
            to9 adapter = recyclerView.getAdapter();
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
                        M = an.M(4.0f);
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
        if (recyclerView instanceof oo9) {
            ((oo9) recyclerView).X0(canvas);
        }
    }
}
