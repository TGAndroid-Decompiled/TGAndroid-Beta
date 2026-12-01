package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class jd implements rv7, spa {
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
                qb9 qb9Var = (qb9) recyclerView;
                fl0.a(qb9Var, canvas, rectF, qb9Var, frameLayout);
                return;
            default:
                qb9 qb9Var2 = (qb9) recyclerView;
                fl0.a(qb9Var2, canvas, rectF, qb9Var2, frameLayout);
                return;
        }
    }

    @Override
    public final b8d q0(View view, b8d b8dVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        y7d y7dVar = b8dVar.a;
        if (i >= 30) {
            kt5 f = y7dVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(y7dVar.i().a, y7dVar.i().b, y7dVar.i().c, y7dVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + gl.n);
        frameLayout.requestLayout();
        return b8dVar;
    }
}
