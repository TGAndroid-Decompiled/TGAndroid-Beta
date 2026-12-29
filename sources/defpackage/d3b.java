package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class d3b extends qjf {
    public final v4b c0;

    public d3b(v4b v4bVar, Context context) {
        super(context, null);
        this.c0 = v4bVar;
    }

    @Override
    public final void F(View view, float f) {
        View view2;
        k45 k45Var;
        k45 k45Var2;
        f3b f3bVar;
        f3b f3bVar2;
        f3b f3bVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        v4b v4bVar = this.c0;
        view.setTranslationX(((-i) * 2.0f * v4bVar.v0) + f);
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
                k45Var = v4bVar.W1;
                if (k45Var != null && view2 == k45Var.S1 && (f3bVar3 = k45Var.Y1) != null) {
                    f3bVar3.invalidate();
                }
                if (view2 == v4bVar.S1 && (f3bVar2 = v4bVar.Y1) != null) {
                    f3bVar2.invalidate();
                }
                k45Var2 = v4bVar.X1;
                if (k45Var2 == null && view2 == k45Var2.S1 && (f3bVar = k45Var2.Y1) != null) {
                    f3bVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        k45Var = v4bVar.W1;
        if (k45Var != null) {
            f3bVar3.invalidate();
        }
        if (view2 == v4bVar.S1) {
            f3bVar2.invalidate();
        }
        k45Var2 = v4bVar.X1;
        if (k45Var2 == null) {
        }
    }

    @Override
    public final void G() {
        super.G();
        int i = this.b;
        v4b v4bVar = this.c0;
        boolean z = false;
        if (i != v4bVar.B1(false)) {
            if (this.b > v4bVar.B1(false)) {
                z = true;
            }
            nm.h3(new f18(this, z, (byte) 17));
        }
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        x3b x3bVar = this.c0.c3;
        if (x3bVar != null && !x3bVar.c(0)) {
            return false;
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        v4b v4bVar = this.c0;
        canvas.clipRect(v4bVar.v0, -getHeight(), getWidth() - v4bVar.v0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.c0.v0 << 1));
    }
}
