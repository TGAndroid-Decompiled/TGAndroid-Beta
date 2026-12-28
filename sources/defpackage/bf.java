package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class bf implements c08, lsa {
    public final byte a;
    public final FrameLayout b;

    public bf(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final void d(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                kf9 kf9Var = (kf9) recyclerView;
                vm0.a(kf9Var, canvas, rectF, kf9Var, frameLayout);
                return;
            default:
                kf9 kf9Var2 = (kf9) recyclerView;
                vm0.a(kf9Var2, canvas, rectF, kf9Var2, frameLayout);
                return;
        }
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        d0g d0gVar = g0gVar.a;
        if (i >= 30) {
            dx5 f = d0gVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(d0gVar.i().a, d0gVar.i().b, d0gVar.i().c, d0gVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + nm.n);
        frameLayout.requestLayout();
        return g0gVar;
    }
}
