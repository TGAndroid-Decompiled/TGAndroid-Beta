package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class kd implements qu7, ooa {
    public final byte a;
    public final FrameLayout b;

    public kd(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        x6d x6dVar = a7dVar.a;
        if (i >= 30) {
            os5 f = x6dVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(x6dVar.i().a, x6dVar.i().b, x6dVar.i().c, x6dVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + hl.n);
        frameLayout.requestLayout();
        return a7dVar;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                ra9 ra9Var = (ra9) recyclerView;
                uk0.a(ra9Var, canvas, rectF, ra9Var, frameLayout);
                return;
            default:
                ra9 ra9Var2 = (ra9) recyclerView;
                uk0.a(ra9Var2, canvas, rectF, ra9Var2, frameLayout);
                return;
        }
    }
}
