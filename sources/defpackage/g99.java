package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class g99 extends ga9 implements sk5 {
    public final sfc a;
    public final u99 b;
    public final int c;
    public final boolean d;

    public g99(u99 u99Var, sfc sfcVar, int i, boolean z) {
        this.b = u99Var;
        this.a = sfcVar;
        this.c = i;
        this.d = z;
    }

    @Override
    public final void a(rhb rhbVar, RectF rectF) {
        rhbVar.b = true;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        int b;
        boolean z;
        int L;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            xa9 U = recyclerView.U(view);
            aa9 adapter = recyclerView.getAdapter();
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
                        L = i;
                    } else {
                        L = hm.L(4.0f);
                    }
                    rect.top = L;
                }
                if (z2) {
                    rect.bottom = i;
                }
            }
        }
    }

    @Override
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof u99) {
            ((u99) recyclerView).S0(canvas);
        }
    }

    @Override
    public final void g(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.S0(canvas);
        canvas.restore();
    }
}
