package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class k1b extends tff {
    public final c3b c0;

    public k1b(c3b c3bVar, Context context) {
        super(context, null);
        this.c0 = c3bVar;
    }

    @Override
    public final void F(View view, float f) {
        View view2;
        j45 j45Var;
        j45 j45Var2;
        m1b m1bVar;
        m1b m1bVar2;
        m1b m1bVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        c3b c3bVar = this.c0;
        view.setTranslationX(((-i) * 2.0f * c3bVar.v0) + f);
        float f2 = 0.0f;
        if (i <= 0.0f) {
            f2 = view.getMeasuredWidth();
        }
        view.setPivotX(f2);
        view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
        view.setScaleX(1.0f - Math.abs(0.25f * i));
        view.setRotationY(i * 10.0f);
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            if (frameLayout.getChildCount() > 0) {
                view2 = frameLayout.getChildAt(0);
                j45Var = c3bVar.W1;
                if (j45Var != null && view2 == j45Var.S1 && (m1bVar3 = j45Var.Y1) != null) {
                    m1bVar3.invalidate();
                }
                if (view2 == c3bVar.S1 && (m1bVar2 = c3bVar.Y1) != null) {
                    m1bVar2.invalidate();
                }
                j45Var2 = c3bVar.X1;
                if (j45Var2 == null && view2 == j45Var2.S1 && (m1bVar = j45Var2.Y1) != null) {
                    m1bVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        j45Var = c3bVar.W1;
        if (j45Var != null) {
            m1bVar3.invalidate();
        }
        if (view2 == c3bVar.S1) {
            m1bVar2.invalidate();
        }
        j45Var2 = c3bVar.X1;
        if (j45Var2 == null) {
        }
    }

    @Override
    public final void G() {
        super.G();
        int i = this.b;
        c3b c3bVar = this.c0;
        boolean z = false;
        if (i != c3bVar.B1(false)) {
            if (this.b > c3bVar.B1(false)) {
                z = true;
            }
            nm.h3(new dc8(this, z, (byte) 15));
        }
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        e2b e2bVar = this.c0.c3;
        if (e2bVar != null && !e2bVar.c(0)) {
            return false;
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        c3b c3bVar = this.c0;
        canvas.clipRect(c3bVar.v0, -getHeight(), getWidth() - c3bVar.v0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.c0.v0 << 1));
    }
}
