package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class fe implements gz7, bta {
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
                hf9 hf9Var = (hf9) recyclerView;
                dm0.a(hf9Var, canvas, rectF, hf9Var, frameLayout);
                return;
            default:
                hf9 hf9Var2 = (hf9) recyclerView;
                dm0.a(hf9Var2, canvas, rectF, hf9Var2, frameLayout);
                return;
        }
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        pbd pbdVar = sbdVar.a;
        if (i >= 30) {
            yv5 f = pbdVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(pbdVar.i().a, pbdVar.i().b, pbdVar.i().c, pbdVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + bm.n);
        frameLayout.requestLayout();
        return sbdVar;
    }
}
