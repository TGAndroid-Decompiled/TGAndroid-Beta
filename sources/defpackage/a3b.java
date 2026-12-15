package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class a3b extends ftc {
    public final t4b W;

    public a3b(t4b t4bVar, Context context) {
        super(context, null);
        this.W = t4bVar;
    }

    @Override
    public final void F(View view, float f) {
        View view2;
        e35 e35Var;
        e35 e35Var2;
        c3b c3bVar;
        c3b c3bVar2;
        c3b c3bVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        t4b t4bVar = this.W;
        view.setTranslationX(((-i) * 2.0f * t4bVar.s0) + f);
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
                e35Var = t4bVar.T1;
                if (e35Var != null && view2 == e35Var.P1 && (c3bVar3 = e35Var.V1) != null) {
                    c3bVar3.invalidate();
                }
                if (view2 == t4bVar.P1 && (c3bVar2 = t4bVar.V1) != null) {
                    c3bVar2.invalidate();
                }
                e35Var2 = t4bVar.U1;
                if (e35Var2 == null && view2 == e35Var2.P1 && (c3bVar = e35Var2.V1) != null) {
                    c3bVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        e35Var = t4bVar.T1;
        if (e35Var != null) {
            c3bVar3.invalidate();
        }
        if (view2 == t4bVar.P1) {
            c3bVar2.invalidate();
        }
        e35Var2 = t4bVar.U1;
        if (e35Var2 == null) {
        }
    }

    @Override
    public final void G() {
        super.G();
        int i = this.b;
        t4b t4bVar = this.W;
        boolean z = false;
        if (i != t4bVar.y1(false)) {
            if (this.b > t4bVar.y1(false)) {
                z = true;
            }
            bm.f3(new ic8((byte) 16, this, z));
        }
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        u3b u3bVar = this.W.W2;
        if (u3bVar != null && !u3bVar.c(0)) {
            return false;
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        t4b t4bVar = this.W;
        canvas.clipRect(t4bVar.s0, -getHeight(), getWidth() - t4bVar.s0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.s0 << 1));
    }
}
