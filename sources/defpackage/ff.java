package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class ff implements s78, j3b {
    public final byte a;
    public final FrameLayout b;

    public ff(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        t9f t9fVar = w9fVar.a;
        if (i >= 30) {
            t26 f = t9fVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(t9fVar.i().a, t9fVar.i().b, t9fVar.i().c, t9fVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + an.n);
        frameLayout.requestLayout();
        return w9fVar;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                oo9 oo9Var = (oo9) recyclerView;
                rn0.a(oo9Var, canvas, rectF, oo9Var, frameLayout);
                return;
            default:
                oo9 oo9Var2 = (oo9) recyclerView;
                rn0.a(oo9Var2, canvas, rectF, oo9Var2, frameLayout);
                return;
        }
    }
}
