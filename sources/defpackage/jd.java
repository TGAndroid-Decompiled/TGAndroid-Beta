package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class jd implements uv7, vpa {
    public final byte a;
    public final FrameLayout b;

    public jd(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                tb9 tb9Var = (tb9) recyclerView;
                fl0.a(tb9Var, canvas, rectF, tb9Var, frameLayout);
                return;
            default:
                tb9 tb9Var2 = (tb9) recyclerView;
                fl0.a(tb9Var2, canvas, rectF, tb9Var2, frameLayout);
                return;
        }
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        b8d b8dVar = e8dVar.a;
        if (i >= 30) {
            lt5 f = b8dVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(b8dVar.i().a, b8dVar.i().b, b8dVar.i().c, b8dVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + gl.n);
        frameLayout.requestLayout();
        return e8dVar;
    }
}
