package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class fe implements wz7, hua {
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
                eg9 eg9Var = (eg9) recyclerView;
                em0.a(eg9Var, canvas, rectF, eg9Var, frameLayout);
                return;
            default:
                eg9 eg9Var2 = (eg9) recyclerView;
                em0.a(eg9Var2, canvas, rectF, eg9Var2, frameLayout);
                return;
        }
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        mdd mddVar = pddVar.a;
        if (i >= 30) {
            vw5 f = mddVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(mddVar.i().a, mddVar.i().b, mddVar.i().c, mddVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + bm.n);
        frameLayout.requestLayout();
        return pddVar;
    }
}
