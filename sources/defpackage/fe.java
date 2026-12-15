package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class fe implements vz7, gua {
    public final byte a;
    public final FrameLayout b;

    public fe(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                dg9 dg9Var = (dg9) recyclerView;
                em0.a(dg9Var, canvas, rectF, dg9Var, frameLayout);
                return;
            default:
                dg9 dg9Var2 = (dg9) recyclerView;
                em0.a(dg9Var2, canvas, rectF, dg9Var2, frameLayout);
                return;
        }
    }

    @Override
    public final ndd r1(View view, ndd nddVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        kdd kddVar = nddVar.a;
        if (i >= 30) {
            uw5 f = kddVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(kddVar.i().a, kddVar.i().b, kddVar.i().c, kddVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + bm.n);
        frameLayout.requestLayout();
        return nddVar;
    }
}
