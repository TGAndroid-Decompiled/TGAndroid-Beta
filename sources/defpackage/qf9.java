package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class qf9 extends pg9 implements ip5 {
    public final anc a;
    public final eg9 b;
    public final int c;
    public final boolean d;

    public qf9(eg9 eg9Var, anc ancVar, int i, boolean z) {
        this.b = eg9Var;
        this.a = ancVar;
        this.c = i;
        this.d = z;
    }

    @Override
    public final void a(vob vobVar, RectF rectF) {
        vobVar.b = true;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ch9 ch9Var) {
        int b;
        boolean z;
        int M;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            fh9 V = recyclerView.V(view);
            jg9 adapter = recyclerView.getAdapter();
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
        if (recyclerView instanceof eg9) {
            ((eg9) recyclerView).W0(canvas);
        }
    }
}
