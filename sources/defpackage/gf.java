package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class gf implements x78, r3b {
    public final byte a;
    public final FrameLayout b;

    public gf(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        oqd oqdVar = rqdVar.a;
        if (i >= 30) {
            b36 f = oqdVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(oqdVar.i().a, oqdVar.i().b, oqdVar.i().c, oqdVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + cn.n);
        frameLayout.requestLayout();
        return rqdVar;
    }

    @Override
    public final void c(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                uo9 uo9Var = (uo9) recyclerView;
                vn0.a(uo9Var, canvas, rectF, uo9Var, frameLayout);
                return;
            default:
                uo9 uo9Var2 = (uo9) recyclerView;
                vn0.a(uo9Var2, canvas, rectF, uo9Var2, frameLayout);
                return;
        }
    }
}
