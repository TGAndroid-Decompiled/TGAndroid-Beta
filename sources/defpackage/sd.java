package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class sd implements lw7, mqa {
    public final byte a;
    public final FrameLayout b;

    public sd(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final void d(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                mc9 mc9Var = (mc9) recyclerView;
                sl0.a(mc9Var, canvas, rectF, mc9Var, frameLayout);
                return;
            default:
                mc9 mc9Var2 = (mc9) recyclerView;
                sl0.a(mc9Var2, canvas, rectF, mc9Var2, frameLayout);
                return;
        }
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        a9d a9dVar = d9dVar.a;
        if (i >= 30) {
            gu5 f = a9dVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(a9dVar.i().a, a9dVar.i().b, a9dVar.i().c, a9dVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + pl.n);
        frameLayout.requestLayout();
        return d9dVar;
    }
}
