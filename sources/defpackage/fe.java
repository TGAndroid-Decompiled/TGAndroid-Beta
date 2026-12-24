package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class fe implements l18, awa {
    public final byte a;
    public final FrameLayout b;

    public fe(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        ygd ygdVar = bhdVar.a;
        if (i >= 30) {
            hx5 f = ygdVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(ygdVar.i().a, ygdVar.i().b, ygdVar.i().c, ygdVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + bm.n);
        frameLayout.requestLayout();
        return bhdVar;
    }

    @Override
    public final void b(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                bi9 bi9Var = (bi9) recyclerView;
                dm0.a(bi9Var, canvas, rectF, bi9Var, frameLayout);
                return;
            default:
                bi9 bi9Var2 = (bi9) recyclerView;
                dm0.a(bi9Var2, canvas, rectF, bi9Var2, frameLayout);
                return;
        }
    }
}
