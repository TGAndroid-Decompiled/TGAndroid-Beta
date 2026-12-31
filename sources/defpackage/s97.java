package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class s97 extends rb9 {
    public final ArrayList i3;
    public final un j3;
    public final un k3;
    public final oh2 l3;
    public final w97 m3;

    public s97(w97 w97Var, Context context, wue wueVar) {
        super(context, wueVar);
        this.m3 = w97Var;
        this.i3 = new ArrayList(10);
        t43 t43Var = t43.h;
        this.j3 = new un(this, 0L, 360L, t43Var);
        this.k3 = new un(this, 0L, 360L, t43Var);
        this.l3 = new oh2((byte) 20);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s97.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hc2 hc2Var;
        w97 w97Var = this.m3;
        if (w97Var.w && ((view == (hc2Var = w97Var.T) && hc2Var != null && hc2Var.getCurrentPosition() == null) || view == w97Var.a0)) {
            return false;
        }
        if (!(view instanceof hc2)) {
            return true;
        }
        hc2 hc2Var2 = (hc2) view;
        hc2Var2.setInvalidatesParent(true);
        hc2Var2.T0(canvas);
        canvas.save();
        canvas.translate(hc2Var2.getX(), hc2Var2.getY());
        canvas.scale(hc2Var2.getScaleX(), hc2Var2.getScaleY(), hc2Var2.getPivotX(), hc2Var2.getPivotY());
        if (hc2Var2.M0() && hc2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, hc2Var2.getPaddingTop());
            hc2Var2.N0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(hc2Var2.getX(), hc2Var2.getY() + hc2Var2.getPaddingTop());
        canvas.scale(hc2Var2.getScaleX(), hc2Var2.getScaleY(), hc2Var2.getPivotX(), hc2Var2.getPivotY());
        if (hc2Var2.getCurrentPosition() != null && (((hc2Var2.getCurrentPosition().l & hc2Var2.y()) != 0 && (hc2Var2.getCurrentPosition().l & 1) != 0) || (hc2Var2.getCurrentMessagesGroup() != null && hc2Var2.getCurrentMessagesGroup().i))) {
            hc2Var2.R0(hc2Var2.getAlpha(), canvas, false);
        }
        if (hc2Var2.getCurrentPosition() != null && (((hc2Var2.getCurrentPosition().l & 8) != 0 && (hc2Var2.getCurrentPosition().l & 1) != 0) || (hc2Var2.getCurrentMessagesGroup() != null && hc2Var2.getCurrentMessagesGroup().i))) {
            hc2Var2.s1(canvas, hc2Var2.getAlpha(), null);
            hc2Var2.W0(canvas, hc2Var2.getAlpha());
        }
        if (hc2Var2.getCurrentPosition() != null) {
            hc2Var2.j1(canvas, hc2Var2.getAlpha());
        }
        if (hc2Var2.getCurrentPosition() == null || hc2Var2.getCurrentPosition().h) {
            hc2Var2.D1(hc2Var2.getAlpha(), canvas, true);
        }
        hc2Var2.k1(canvas);
        hc2Var2.getTransitionParams().d();
        canvas.restore();
        hc2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof v97)) {
                v97 v97Var = (v97) childAt;
                v97Var.Ye = childAt.getTop();
                v97Var.Ze = childAt.getBottom();
                v97Var.af = v97Var.getMessageObject().j1();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int measuredHeight;
        int l;
        int i3;
        w97 w97Var = this.m3;
        if (w97Var.Q.isEmpty()) {
            f = -6.0f;
        } else {
            f = 48.0f;
        }
        int M = pm.M(f);
        ViewGroup viewGroup = w97Var.c0;
        if (viewGroup == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = viewGroup.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((pm.q.y - (M + measuredHeight)) - pm.M(8.0f)) - w97Var.d.b), Integer.MIN_VALUE));
        if (w97Var.s0) {
            l = w97Var.b0;
        } else {
            l = w97Var.Z.l();
        }
        int max = Math.max(pm.M(12.0f) + l, -((pm.M(7.0f) + w97Var.u0[0]) - getMeasuredWidth()));
        int i4 = w97Var.R;
        int measuredWidth = getMeasuredWidth() - max;
        if (w97Var.S.i()) {
            i3 = 0;
        } else {
            i3 = 40;
        }
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - pm.M(8.0f)) + Math.max(0, i4 - (measuredWidth - pm.M(i3 + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
