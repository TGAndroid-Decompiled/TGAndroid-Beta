package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class jd implements it7, hna {
    public final byte a;
    public final FrameLayout b;

    public jd(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        f5d f5dVar = i5dVar.a;
        if (i >= 30) {
            lr5 f = f5dVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(f5dVar.i().a, f5dVar.i().b, f5dVar.i().c, f5dVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + gl.n);
        frameLayout.requestLayout();
        return i5dVar;
    }

    @Override
    public final void b(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                l99 l99Var = (l99) recyclerView;
                uk0.a(l99Var, canvas, rectF, l99Var, frameLayout);
                return;
            default:
                l99 l99Var2 = (l99) recyclerView;
                uk0.a(l99Var2, canvas, rectF, l99Var2, frameLayout);
                return;
        }
    }
}
