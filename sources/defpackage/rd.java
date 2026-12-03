package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class rd implements kw7, lqa {
    public final byte a;
    public final FrameLayout b;

    public rd(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final void d(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                lc9 lc9Var = (lc9) recyclerView;
                rl0.a(lc9Var, canvas, rectF, lc9Var, frameLayout);
                return;
            default:
                lc9 lc9Var2 = (lc9) recyclerView;
                rl0.a(lc9Var2, canvas, rectF, lc9Var2, frameLayout);
                return;
        }
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        a9d a9dVar = d9dVar.a;
        if (i >= 30) {
            eu5 f = a9dVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(a9dVar.i().a, a9dVar.i().b, a9dVar.i().c, a9dVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + ol.n);
        frameLayout.requestLayout();
        return d9dVar;
    }
}
