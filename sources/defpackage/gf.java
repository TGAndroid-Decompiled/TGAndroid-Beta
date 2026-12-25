package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class gf implements a78, r2b {
    public final byte a;
    public final FrameLayout b;

    public gf(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final void c(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                un9 un9Var = (un9) recyclerView;
                un0.a(un9Var, canvas, rectF, un9Var, frameLayout);
                return;
            default:
                un9 un9Var2 = (un9) recyclerView;
                un0.a(un9Var2, canvas, rectF, un9Var2, frameLayout);
                return;
        }
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        fpd fpdVar = ipdVar.a;
        if (i >= 30) {
            x26 f = fpdVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(fpdVar.i().a, fpdVar.i().b, fpdVar.i().c, fpdVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + cn.n);
        frameLayout.requestLayout();
        return ipdVar;
    }
}
