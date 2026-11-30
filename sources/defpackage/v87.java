package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class v87 extends ra9 {
    public final ArrayList f3;
    public final mm g3;
    public final mm h3;
    public final cn3 i3;
    public final z87 j3;

    public v87(z87 z87Var, Context context, trb trbVar) {
        super(context, trbVar);
        this.j3 = z87Var;
        this.f3 = new ArrayList(10);
        v43 v43Var = v43.h;
        this.g3 = new mm(this, 0L, 360L, v43Var);
        this.h3 = new mm(this, 0L, 360L, v43Var);
        this.i3 = new cn3((byte) 8);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v87.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        fc2 fc2Var;
        z87 z87Var = this.j3;
        if (z87Var.w && ((view == (fc2Var = z87Var.Q) && fc2Var != null && fc2Var.getCurrentPosition() == null) || view == z87Var.X)) {
            return false;
        }
        if (!(view instanceof fc2)) {
            return true;
        }
        fc2 fc2Var2 = (fc2) view;
        fc2Var2.setInvalidatesParent(true);
        fc2Var2.S0(canvas);
        canvas.save();
        canvas.translate(fc2Var2.getX(), fc2Var2.getY());
        canvas.scale(fc2Var2.getScaleX(), fc2Var2.getScaleY(), fc2Var2.getPivotX(), fc2Var2.getPivotY());
        if (fc2Var2.L0() && fc2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, fc2Var2.getPaddingTop());
            fc2Var2.M0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(fc2Var2.getX(), fc2Var2.getY() + fc2Var2.getPaddingTop());
        canvas.scale(fc2Var2.getScaleX(), fc2Var2.getScaleY(), fc2Var2.getPivotX(), fc2Var2.getPivotY());
        if (fc2Var2.getCurrentPosition() != null && (((fc2Var2.getCurrentPosition().l & fc2Var2.F()) != 0 && (fc2Var2.getCurrentPosition().l & 1) != 0) || (fc2Var2.getCurrentMessagesGroup() != null && fc2Var2.getCurrentMessagesGroup().i))) {
            fc2Var2.Q0(fc2Var2.getAlpha(), canvas, false);
        }
        if (fc2Var2.getCurrentPosition() != null && (((fc2Var2.getCurrentPosition().l & 8) != 0 && (fc2Var2.getCurrentPosition().l & 1) != 0) || (fc2Var2.getCurrentMessagesGroup() != null && fc2Var2.getCurrentMessagesGroup().i))) {
            fc2Var2.q1(canvas, fc2Var2.getAlpha(), null);
            fc2Var2.V0(canvas, fc2Var2.getAlpha());
        }
        if (fc2Var2.getCurrentPosition() != null) {
            fc2Var2.h1(canvas, fc2Var2.getAlpha());
        }
        if (fc2Var2.getCurrentPosition() == null || fc2Var2.getCurrentPosition().h) {
            fc2Var2.A1(fc2Var2.getAlpha(), canvas, true);
        }
        fc2Var2.i1(canvas);
        fc2Var2.getTransitionParams().d();
        canvas.restore();
        fc2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof y87)) {
                y87 y87Var = (y87) childAt;
                y87Var.Md = childAt.getTop();
                y87Var.Nd = childAt.getBottom();
                y87Var.Od = y87Var.getMessageObject().e1();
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
        z87 z87Var = this.j3;
        if (z87Var.N.isEmpty()) {
            f = -6.0f;
        } else {
            f = 48.0f;
        }
        int M = hl.M(f);
        ViewGroup viewGroup = z87Var.Z;
        if (viewGroup == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = viewGroup.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((hl.q.y - (M + measuredHeight)) - hl.M(8.0f)) - z87Var.d.b), Integer.MIN_VALUE));
        if (z87Var.p0) {
            l = z87Var.Y;
        } else {
            l = z87Var.W.l();
        }
        int max = Math.max(hl.M(12.0f) + l, -((hl.M(7.0f) + z87Var.r0[0]) - getMeasuredWidth()));
        int i4 = z87Var.O;
        int measuredWidth = getMeasuredWidth() - max;
        if (z87Var.P.i()) {
            i3 = 0;
        } else {
            i3 = 40;
        }
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - hl.M(8.0f)) + Math.max(0, i4 - (measuredWidth - hl.M(i3 + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
