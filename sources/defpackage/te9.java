package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class te9 extends sf9 implements lo5 {
    public final hlc a;
    public final hf9 b;
    public final int c;
    public final boolean d;

    public te9(hf9 hf9Var, hlc hlcVar, int i, boolean z) {
        this.b = hf9Var;
        this.a = hlcVar;
        this.c = i;
        this.d = z;
    }

    @Override
    public final void a(enb enbVar, RectF rectF) {
        enbVar.b = true;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, fg9 fg9Var) {
        int b;
        boolean z;
        int M;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            ig9 U = recyclerView.U(view);
            mf9 adapter = recyclerView.getAdapter();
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
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof hf9) {
            ((hf9) recyclerView).V0(canvas);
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
