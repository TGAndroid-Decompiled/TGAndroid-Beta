package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class bk7 extends uo9 {
    public final ArrayList i3;
    public final io j3;
    public final io k3;
    public final b73 l3;
    public final fk7 m3;

    public bk7(fk7 fk7Var, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.m3 = fk7Var;
        this.i3 = new ArrayList(10);
        m93 m93Var = m93.h;
        this.j3 = new io(this, 0L, 360L, m93Var);
        this.k3 = new io(this, 0L, 360L, m93Var);
        this.l3 = new b73((byte) 13);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bk7.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        eg2 eg2Var;
        fk7 fk7Var = this.m3;
        if (fk7Var.w && ((view == (eg2Var = fk7Var.T) && eg2Var != null && eg2Var.getCurrentPosition() == null) || view == fk7Var.a0)) {
            return false;
        }
        if (!(view instanceof eg2)) {
            return true;
        }
        eg2 eg2Var2 = (eg2) view;
        eg2Var2.setInvalidatesParent(true);
        eg2Var2.T0(canvas);
        canvas.save();
        canvas.translate(eg2Var2.getX(), eg2Var2.getY());
        canvas.scale(eg2Var2.getScaleX(), eg2Var2.getScaleY(), eg2Var2.getPivotX(), eg2Var2.getPivotY());
        if (eg2Var2.M0() && eg2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, eg2Var2.getPaddingTop());
            eg2Var2.N0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(eg2Var2.getX(), eg2Var2.getY() + eg2Var2.getPaddingTop());
        canvas.scale(eg2Var2.getScaleX(), eg2Var2.getScaleY(), eg2Var2.getPivotX(), eg2Var2.getPivotY());
        if (eg2Var2.getCurrentPosition() != null && (((eg2Var2.getCurrentPosition().l & eg2Var2.z()) != 0 && (eg2Var2.getCurrentPosition().l & 1) != 0) || (eg2Var2.getCurrentMessagesGroup() != null && eg2Var2.getCurrentMessagesGroup().i))) {
            eg2Var2.R0(eg2Var2.getAlpha(), canvas, false);
        }
        if (eg2Var2.getCurrentPosition() != null && (((eg2Var2.getCurrentPosition().l & 8) != 0 && (eg2Var2.getCurrentPosition().l & 1) != 0) || (eg2Var2.getCurrentMessagesGroup() != null && eg2Var2.getCurrentMessagesGroup().i))) {
            eg2Var2.r1(canvas, eg2Var2.getAlpha(), null);
            eg2Var2.W0(canvas, eg2Var2.getAlpha());
        }
        if (eg2Var2.getCurrentPosition() != null) {
            eg2Var2.i1(canvas, eg2Var2.getAlpha());
        }
        if (eg2Var2.getCurrentPosition() == null || eg2Var2.getCurrentPosition().h) {
            eg2Var2.B1(eg2Var2.getAlpha(), canvas, true);
        }
        eg2Var2.j1(canvas);
        eg2Var2.getTransitionParams().d();
        canvas.restore();
        eg2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof ek7)) {
                ek7 ek7Var = (ek7) childAt;
                ek7Var.Ke = childAt.getTop();
                ek7Var.Le = childAt.getBottom();
                ek7Var.Me = ek7Var.getMessageObject().i1();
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
        fk7 fk7Var = this.m3;
        if (fk7Var.Q.isEmpty()) {
            f = -6.0f;
        } else {
            f = 48.0f;
        }
        int M = cn.M(f);
        ViewGroup viewGroup = fk7Var.c0;
        if (viewGroup == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = viewGroup.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((cn.q.y - (M + measuredHeight)) - cn.M(8.0f)) - fk7Var.d.b), Integer.MIN_VALUE));
        if (fk7Var.s0) {
            l = fk7Var.b0;
        } else {
            l = fk7Var.Z.l();
        }
        int max = Math.max(cn.M(12.0f) + l, -((cn.M(7.0f) + fk7Var.u0[0]) - getMeasuredWidth()));
        int i4 = fk7Var.R;
        int measuredWidth = getMeasuredWidth() - max;
        if (fk7Var.S.i()) {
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
