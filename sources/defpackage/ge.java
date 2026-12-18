package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class ge implements i68, d2b {
    public final byte a;
    public final FrameLayout b;

    public ge(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        znd zndVar = codVar.a;
        if (i >= 30) {
            u16 f = zndVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(zndVar.i().a, zndVar.i().b, zndVar.i().c, zndVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + cm.n);
        frameLayout.requestLayout();
        return codVar;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                bn9 bn9Var = (bn9) recyclerView;
                um0.a(bn9Var, canvas, rectF, bn9Var, frameLayout);
                return;
            default:
                bn9 bn9Var2 = (bn9) recyclerView;
                um0.a(bn9Var2, canvas, rectF, bn9Var2, frameLayout);
                return;
        }
    }
}
