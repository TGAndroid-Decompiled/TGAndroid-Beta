package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class fe implements sz7, dua {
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
                ag9 ag9Var = (ag9) recyclerView;
                em0.a(ag9Var, canvas, rectF, ag9Var, frameLayout);
                return;
            default:
                ag9 ag9Var2 = (ag9) recyclerView;
                em0.a(ag9Var2, canvas, rectF, ag9Var2, frameLayout);
                return;
        }
    }

    @Override
    public final edd r1(View view, edd eddVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        bdd bddVar = eddVar.a;
        if (i >= 30) {
            sw5 f = bddVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(bddVar.i().a, bddVar.i().b, bddVar.i().c, bddVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + bm.n);
        frameLayout.requestLayout();
        return eddVar;
    }
}
