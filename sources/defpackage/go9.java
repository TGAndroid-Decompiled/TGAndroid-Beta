package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class go9 extends fp9 implements jv5 {
    public final lyc a;
    public final uo9 b;
    public final int c;
    public final boolean d;

    public go9(uo9 uo9Var, lyc lycVar, int i, boolean z) {
        this.b = uo9Var;
        this.a = lycVar;
        this.c = i;
        this.d = z;
    }

    @Override
    public final void a(zyb zybVar, RectF rectF) {
        zybVar.b = true;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, sp9 sp9Var) {
        int b;
        boolean z;
        int M;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            vp9 W = recyclerView.W(view);
            zo9 adapter = recyclerView.getAdapter();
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
                        M = cn.M(4.0f);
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
        if (recyclerView instanceof uo9) {
            ((uo9) recyclerView).X0(canvas);
        }
    }
}
