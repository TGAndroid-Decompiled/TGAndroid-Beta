package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class jd implements vv7, wpa {
    public final byte a;
    public final FrameLayout b;

    public jd(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                ub9 ub9Var = (ub9) recyclerView;
                fl0.a(ub9Var, canvas, rectF, ub9Var, frameLayout);
                return;
            default:
                ub9 ub9Var2 = (ub9) recyclerView;
                fl0.a(ub9Var2, canvas, rectF, ub9Var2, frameLayout);
                return;
        }
    }

    @Override
    public final f8d q0(View view, f8d f8dVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        c8d c8dVar = f8dVar.a;
        if (i >= 30) {
            kt5 f = c8dVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(c8dVar.i().a, c8dVar.i().b, c8dVar.i().c, c8dVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + gl.n);
        frameLayout.requestLayout();
        return f8dVar;
    }
}
