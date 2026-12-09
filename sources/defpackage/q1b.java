package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class q1b extends mrc {
    public final h3b W;

    public q1b(h3b h3bVar, Context context) {
        super(context, null);
        this.W = h3bVar;
    }

    @Override
    public final void F(View view, float f) {
        View view2;
        o25 o25Var;
        o25 o25Var2;
        s1b s1bVar;
        s1b s1bVar2;
        s1b s1bVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        h3b h3bVar = this.W;
        view.setTranslationX(((-i) * 2.0f * h3bVar.s0) + f);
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
                o25Var = h3bVar.T1;
                if (o25Var != null && view2 == o25Var.P1 && (s1bVar3 = o25Var.V1) != null) {
                    s1bVar3.invalidate();
                }
                if (view2 == h3bVar.P1 && (s1bVar2 = h3bVar.V1) != null) {
                    s1bVar2.invalidate();
                }
                o25Var2 = h3bVar.U1;
                if (o25Var2 == null && view2 == o25Var2.P1 && (s1bVar = o25Var2.V1) != null) {
                    s1bVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        o25Var = h3bVar.T1;
        if (o25Var != null) {
            s1bVar3.invalidate();
        }
        if (view2 == h3bVar.P1) {
            s1bVar2.invalidate();
        }
        o25Var2 = h3bVar.U1;
        if (o25Var2 == null) {
        }
    }

    @Override
    public final void G() {
        super.G();
        int i = this.b;
        h3b h3bVar = this.W;
        boolean z = false;
        if (i != h3bVar.w1(false)) {
            if (this.b > h3bVar.w1(false)) {
                z = true;
            }
            bm.f3(new lb8((byte) 16, this, z));
        }
    }

    @Override
    public final boolean c(MotionEvent motionEvent) {
        j2b j2bVar = this.W.T2;
        if (j2bVar != null && !j2bVar.c(0)) {
            return false;
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        h3b h3bVar = this.W;
        canvas.clipRect(h3bVar.s0, -getHeight(), getWidth() - h3bVar.s0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.s0 << 1));
    }
}
