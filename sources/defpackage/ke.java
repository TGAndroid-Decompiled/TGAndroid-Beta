package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class ke implements st7, qna {
    public final byte a;
    public final FrameLayout b;

    public ke(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        q5d q5dVar = t5dVar.a;
        if (i >= 30) {
            gs5 f = q5dVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(q5dVar.i().a, q5dVar.i().b, q5dVar.i().c, q5dVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + hm.n);
        frameLayout.requestLayout();
        return t5dVar;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                u99 u99Var = (u99) recyclerView;
                ul0.a(u99Var, canvas, rectF, u99Var, frameLayout);
                return;
            default:
                u99 u99Var2 = (u99) recyclerView;
                ul0.a(u99Var2, canvas, rectF, u99Var2, frameLayout);
                return;
        }
    }
}
