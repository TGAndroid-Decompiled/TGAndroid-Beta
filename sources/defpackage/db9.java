package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class db9 extends bc9 implements hm5 {
    public final zjf a;
    public final rb9 b;
    public final int c;
    public final boolean d;

    public db9(rb9 rb9Var, zjf zjfVar, int i, boolean z) {
        this.b = rb9Var;
        this.a = zjfVar;
        this.c = i;
        this.d = z;
    }

    @Override
    public final void a(thb thbVar, RectF rectF) {
        thbVar.b = true;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, oc9 oc9Var) {
        int b;
        boolean z;
        int M;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            rc9 W = recyclerView.W(view);
            vb9 adapter = recyclerView.getAdapter();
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
                        M = pm.M(4.0f);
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
        if (recyclerView instanceof rb9) {
            ((rb9) recyclerView).X0(canvas);
        }
    }
}
