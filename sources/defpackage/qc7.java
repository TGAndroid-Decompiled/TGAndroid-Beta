package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class qc7 extends kf9 {
    public final ArrayList i3;
    public final sn j3;
    public final sn k3;
    public final bl2 l3;
    public final vc7 m3;

    public qc7(vc7 vc7Var, Context context, wie wieVar) {
        super(context, wieVar);
        this.m3 = vc7Var;
        this.i3 = new ArrayList(10);
        h63 h63Var = h63.h;
        this.j3 = new sn(this, 0L, 360L, h63Var);
        this.k3 = new sn(this, 0L, 360L, h63Var);
        this.l3 = new bl2((byte) 17);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc7.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        od2 od2Var;
        vc7 vc7Var = this.m3;
        if (vc7Var.w && ((view == (od2Var = vc7Var.T) && od2Var != null && od2Var.getCurrentPosition() == null) || view == vc7Var.a0)) {
            return false;
        }
        if (!(view instanceof od2)) {
            return true;
        }
        od2 od2Var2 = (od2) view;
        od2Var2.setInvalidatesParent(true);
        od2Var2.T0(canvas);
        canvas.save();
        canvas.translate(od2Var2.getX(), od2Var2.getY());
        canvas.scale(od2Var2.getScaleX(), od2Var2.getScaleY(), od2Var2.getPivotX(), od2Var2.getPivotY());
        if (od2Var2.M0() && od2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, od2Var2.getPaddingTop());
            od2Var2.N0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(od2Var2.getX(), od2Var2.getY() + od2Var2.getPaddingTop());
        canvas.scale(od2Var2.getScaleX(), od2Var2.getScaleY(), od2Var2.getPivotX(), od2Var2.getPivotY());
        if (od2Var2.getCurrentPosition() != null && (((od2Var2.getCurrentPosition().l & od2Var2.z()) != 0 && (od2Var2.getCurrentPosition().l & 1) != 0) || (od2Var2.getCurrentMessagesGroup() != null && od2Var2.getCurrentMessagesGroup().i))) {
            od2Var2.R0(od2Var2.getAlpha(), canvas, false);
        }
        if (od2Var2.getCurrentPosition() != null && (((od2Var2.getCurrentPosition().l & 8) != 0 && (od2Var2.getCurrentPosition().l & 1) != 0) || (od2Var2.getCurrentMessagesGroup() != null && od2Var2.getCurrentMessagesGroup().i))) {
            od2Var2.s1(canvas, od2Var2.getAlpha(), null);
            od2Var2.W0(canvas, od2Var2.getAlpha());
        }
        if (od2Var2.getCurrentPosition() != null) {
            od2Var2.j1(canvas, od2Var2.getAlpha());
        }
        if (od2Var2.getCurrentPosition() == null || od2Var2.getCurrentPosition().h) {
            od2Var2.C1(od2Var2.getAlpha(), canvas, true);
        }
        od2Var2.k1(canvas);
        od2Var2.getTransitionParams().d();
        canvas.restore();
        od2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof uc7)) {
                uc7 uc7Var = (uc7) childAt;
                uc7Var.Ke = childAt.getTop();
                uc7Var.Le = childAt.getBottom();
                uc7Var.Me = uc7Var.getMessageObject().j1();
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
        vc7 vc7Var = this.m3;
        if (vc7Var.Q.isEmpty()) {
            f = -6.0f;
        } else {
            f = 48.0f;
        }
        int M = nm.M(f);
        ViewGroup viewGroup = vc7Var.c0;
        if (viewGroup == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = viewGroup.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((nm.q.y - (M + measuredHeight)) - nm.M(8.0f)) - vc7Var.d.b), Integer.MIN_VALUE));
        if (vc7Var.s0) {
            l = vc7Var.b0;
        } else {
            l = vc7Var.Z.l();
        }
        int max = Math.max(nm.M(12.0f) + l, -((nm.M(7.0f) + vc7Var.u0[0]) - getMeasuredWidth()));
        int i4 = vc7Var.R;
        int measuredWidth = getMeasuredWidth() - max;
        if (vc7Var.S.i()) {
            i3 = 0;
        } else {
            i3 = 40;
        }
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - nm.M(8.0f)) + Math.max(0, i4 - (measuredWidth - nm.M(i3 + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
