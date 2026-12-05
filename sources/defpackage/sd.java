package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class sd implements ux7, sra {
    public final byte a;
    public final FrameLayout b;

    public sd(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        qad qadVar = tadVar.a;
        if (i >= 30) {
            nu5 f = qadVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(qadVar.i().a, qadVar.i().b, qadVar.i().c, qadVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + pl.n);
        frameLayout.requestLayout();
        return tadVar;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                td9 td9Var = (td9) recyclerView;
                sl0.a(td9Var, canvas, rectF, td9Var, frameLayout);
                return;
            default:
                td9 td9Var2 = (td9) recyclerView;
                sl0.a(td9Var2, canvas, rectF, td9Var2, frameLayout);
                return;
        }
    }
}
