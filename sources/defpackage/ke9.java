package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ke9 extends jf9 implements ko5 {
    public final ykc a;
    public final ye9 b;
    public final int c;
    public final boolean d;

    public ke9(ye9 ye9Var, ykc ykcVar, int i, boolean z) {
        this.b = ye9Var;
        this.a = ykcVar;
        this.c = i;
        this.d = z;
    }

    @Override
    public final void a(anb anbVar, RectF rectF) {
        anbVar.b = true;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, wf9 wf9Var) {
        int b;
        boolean z;
        int M;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            zf9 U = recyclerView.U(view);
            df9 adapter = recyclerView.getAdapter();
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
                        M = am.M(4.0f);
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
        if (recyclerView instanceof ye9) {
            ((ye9) recyclerView).V0(canvas);
        }
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.V0(canvas);
        canvas.restore();
    }
}
