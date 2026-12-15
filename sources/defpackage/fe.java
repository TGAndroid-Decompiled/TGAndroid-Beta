package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class fe implements yz7, jua {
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
                gg9 gg9Var = (gg9) recyclerView;
                em0.a(gg9Var, canvas, rectF, gg9Var, frameLayout);
                return;
            default:
                gg9 gg9Var2 = (gg9) recyclerView;
                em0.a(gg9Var2, canvas, rectF, gg9Var2, frameLayout);
                return;
        }
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        odd oddVar = rddVar.a;
        if (i >= 30) {
            xw5 f = oddVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(oddVar.i().a, oddVar.i().b, oddVar.i().c, oddVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + bm.n);
        frameLayout.requestLayout();
        return rddVar;
    }
}
