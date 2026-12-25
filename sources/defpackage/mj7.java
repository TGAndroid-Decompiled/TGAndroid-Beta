package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class mj7 extends un9 {
    public final ArrayList i3;
    public final io j3;
    public final io k3;
    public final z63 l3;
    public final qj7 m3;

    public mj7(qj7 qj7Var, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.m3 = qj7Var;
        this.i3 = new ArrayList(10);
        k93 k93Var = k93.h;
        this.j3 = new io(this, 0L, 360L, k93Var);
        this.k3 = new io(this, 0L, 360L, k93Var);
        this.l3 = new z63((byte) 13);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        dg2 dg2Var;
        qj7 qj7Var = this.m3;
        if (qj7Var.w && ((view == (dg2Var = qj7Var.T) && dg2Var != null && dg2Var.getCurrentPosition() == null) || view == qj7Var.a0)) {
            return false;
        }
        if (!(view instanceof dg2)) {
            return true;
        }
        dg2 dg2Var2 = (dg2) view;
        dg2Var2.setInvalidatesParent(true);
        dg2Var2.T0(canvas);
        canvas.save();
        canvas.translate(dg2Var2.getX(), dg2Var2.getY());
        canvas.scale(dg2Var2.getScaleX(), dg2Var2.getScaleY(), dg2Var2.getPivotX(), dg2Var2.getPivotY());
        if (dg2Var2.M0() && dg2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, dg2Var2.getPaddingTop());
            dg2Var2.N0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(dg2Var2.getX(), dg2Var2.getY() + dg2Var2.getPaddingTop());
        canvas.scale(dg2Var2.getScaleX(), dg2Var2.getScaleY(), dg2Var2.getPivotX(), dg2Var2.getPivotY());
        if (dg2Var2.getCurrentPosition() != null && (((dg2Var2.getCurrentPosition().l & dg2Var2.z()) != 0 && (dg2Var2.getCurrentPosition().l & 1) != 0) || (dg2Var2.getCurrentMessagesGroup() != null && dg2Var2.getCurrentMessagesGroup().i))) {
            dg2Var2.R0(dg2Var2.getAlpha(), canvas, false);
        }
        if (dg2Var2.getCurrentPosition() != null && (((dg2Var2.getCurrentPosition().l & 8) != 0 && (dg2Var2.getCurrentPosition().l & 1) != 0) || (dg2Var2.getCurrentMessagesGroup() != null && dg2Var2.getCurrentMessagesGroup().i))) {
            dg2Var2.r1(canvas, dg2Var2.getAlpha(), null);
            dg2Var2.W0(canvas, dg2Var2.getAlpha());
        }
        if (dg2Var2.getCurrentPosition() != null) {
            dg2Var2.i1(canvas, dg2Var2.getAlpha());
        }
        if (dg2Var2.getCurrentPosition() == null || dg2Var2.getCurrentPosition().h) {
            dg2Var2.B1(dg2Var2.getAlpha(), canvas, true);
        }
        dg2Var2.j1(canvas);
        dg2Var2.getTransitionParams().d();
        canvas.restore();
        dg2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof pj7)) {
                pj7 pj7Var = (pj7) childAt;
                pj7Var.Ke = childAt.getTop();
                pj7Var.Le = childAt.getBottom();
                pj7Var.Me = pj7Var.getMessageObject().i1();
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
        qj7 qj7Var = this.m3;
        if (qj7Var.Q.isEmpty()) {
            f = -6.0f;
        } else {
            f = 48.0f;
        }
        int M = cn.M(f);
        ViewGroup viewGroup = qj7Var.c0;
        if (viewGroup == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = viewGroup.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((cn.q.y - (M + measuredHeight)) - cn.M(8.0f)) - qj7Var.d.b), Integer.MIN_VALUE));
        if (qj7Var.s0) {
            l = qj7Var.b0;
        } else {
            l = qj7Var.Z.l();
        }
        int max = Math.max(cn.M(12.0f) + l, -((cn.M(7.0f) + qj7Var.u0[0]) - getMeasuredWidth()));
        int i4 = qj7Var.R;
        int measuredWidth = getMeasuredWidth() - max;
        if (qj7Var.S.i()) {
            i3 = 0;
        } else {
            i3 = 40;
        }
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - cn.M(8.0f)) + Math.max(0, i4 - (measuredWidth - cn.M(i3 + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
