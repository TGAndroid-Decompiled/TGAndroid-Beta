package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class fd9 extends ee9 implements bn5 {
    public final gkc a;
    public final td9 b;
    public final int c;
    public final boolean d;

    public fd9(td9 td9Var, gkc gkcVar, int i, boolean z) {
        this.b = td9Var;
        this.a = gkcVar;
        this.c = i;
        this.d = z;
    }

    @Override
    public final void a(amb ambVar, RectF rectF) {
        ambVar.b = true;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, re9 re9Var) {
        int b;
        boolean z;
        int M;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            ue9 U = recyclerView.U(view);
            yd9 adapter = recyclerView.getAdapter();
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
                        M = pl.M(4.0f);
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
        if (recyclerView instanceof td9) {
            ((td9) recyclerView).U0(canvas);
        }
    }
}
