package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class df implements lx7, nna {
    public final byte a;
    public final FrameLayout b;

    public df(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        nbg nbgVar = qbgVar.a;
        if (i >= 30) {
            ut5 f = nbgVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(nbgVar.i().a, nbgVar.i().b, nbgVar.i().c, nbgVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + pm.n);
        frameLayout.requestLayout();
        return qbgVar;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                rb9 rb9Var = (rb9) recyclerView;
                pm0.a(rb9Var, canvas, rectF, rb9Var, frameLayout);
                return;
            default:
                rb9 rb9Var2 = (rb9) recyclerView;
                pm0.a(rb9Var2, canvas, rectF, rb9Var2, frameLayout);
                return;
        }
    }
}
