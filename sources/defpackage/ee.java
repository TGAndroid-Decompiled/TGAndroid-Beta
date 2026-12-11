package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class ee implements ty7, usa {
    public final byte a;
    public final FrameLayout b;

    public ee(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        hbd hbdVar = kbdVar.a;
        if (i >= 30) {
            xv5 f = hbdVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(hbdVar.i().a, hbdVar.i().b, hbdVar.i().c, hbdVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + am.n);
        frameLayout.requestLayout();
        return kbdVar;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                ye9 ye9Var = (ye9) recyclerView;
                em0.a(ye9Var, canvas, rectF, ye9Var, frameLayout);
                return;
            default:
                ye9 ye9Var2 = (ye9) recyclerView;
                em0.a(ye9Var2, canvas, rectF, ye9Var2, frameLayout);
                return;
        }
    }
}
