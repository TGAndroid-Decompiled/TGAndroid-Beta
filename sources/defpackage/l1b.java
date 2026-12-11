package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class l1b extends crc {
    public final d3b W;

    public l1b(d3b d3bVar, Context context) {
        super(context, null);
        this.W = d3bVar;
    }

    @Override
    public final void D(View view, float f) {
        View view2;
        o25 o25Var;
        o25 o25Var2;
        n1b n1bVar;
        n1b n1bVar2;
        n1b n1bVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        d3b d3bVar = this.W;
        view.setTranslationX(((-i) * 2.0f * d3bVar.s0) + f);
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
                o25Var = d3bVar.T1;
                if (o25Var != null && view2 == o25Var.P1 && (n1bVar3 = o25Var.V1) != null) {
                    n1bVar3.invalidate();
                }
                if (view2 == d3bVar.P1 && (n1bVar2 = d3bVar.V1) != null) {
                    n1bVar2.invalidate();
                }
                o25Var2 = d3bVar.U1;
                if (o25Var2 == null && view2 == o25Var2.P1 && (n1bVar = o25Var2.V1) != null) {
                    n1bVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        o25Var = d3bVar.T1;
        if (o25Var != null) {
            n1bVar3.invalidate();
        }
        if (view2 == d3bVar.P1) {
            n1bVar2.invalidate();
        }
        o25Var2 = d3bVar.U1;
        if (o25Var2 == null) {
        }
    }

    @Override
    public final void E() {
        super.E();
        int i = this.b;
        d3b d3bVar = this.W;
        boolean z = false;
        if (i != d3bVar.y1(false)) {
            if (this.b > d3bVar.y1(false)) {
                z = true;
            }
            am.f3(new cb8((byte) 16, this, z));
        }
    }

    @Override
    public final boolean c(MotionEvent motionEvent) {
        e2b e2bVar = this.W.W2;
        if (e2bVar != null && !e2bVar.c(0)) {
            return false;
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        d3b d3bVar = this.W;
        canvas.clipRect(d3bVar.s0, -getHeight(), getWidth() - d3bVar.s0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.s0 << 1));
    }
}
