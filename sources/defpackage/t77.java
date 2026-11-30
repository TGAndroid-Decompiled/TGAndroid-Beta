package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class t77 extends l99 {
    public final ArrayList f3;
    public final lm g3;
    public final lm h3;
    public final zm3 i3;
    public final x77 j3;

    public t77(x77 x77Var, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.j3 = x77Var;
        this.f3 = new ArrayList(10);
        t43 t43Var = t43.h;
        this.g3 = new lm(this, 0L, 360L, t43Var);
        this.h3 = new lm(this, 0L, 360L, t43Var);
        this.i3 = new zm3((byte) 7);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t77.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ec2 ec2Var;
        x77 x77Var = this.j3;
        if (x77Var.w && ((view == (ec2Var = x77Var.Q) && ec2Var != null && ec2Var.getCurrentPosition() == null) || view == x77Var.X)) {
            return false;
        }
        if (!(view instanceof ec2)) {
            return true;
        }
        ec2 ec2Var2 = (ec2) view;
        ec2Var2.setInvalidatesParent(true);
        ec2Var2.S0(canvas);
        canvas.save();
        canvas.translate(ec2Var2.getX(), ec2Var2.getY());
        canvas.scale(ec2Var2.getScaleX(), ec2Var2.getScaleY(), ec2Var2.getPivotX(), ec2Var2.getPivotY());
        if (ec2Var2.L0() && ec2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, ec2Var2.getPaddingTop());
            ec2Var2.M0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(ec2Var2.getX(), ec2Var2.getY() + ec2Var2.getPaddingTop());
        canvas.scale(ec2Var2.getScaleX(), ec2Var2.getScaleY(), ec2Var2.getPivotX(), ec2Var2.getPivotY());
        if (ec2Var2.getCurrentPosition() != null && (((ec2Var2.getCurrentPosition().l & ec2Var2.G()) != 0 && (ec2Var2.getCurrentPosition().l & 1) != 0) || (ec2Var2.getCurrentMessagesGroup() != null && ec2Var2.getCurrentMessagesGroup().i))) {
            ec2Var2.Q0(ec2Var2.getAlpha(), canvas, false);
        }
        if (ec2Var2.getCurrentPosition() != null && (((ec2Var2.getCurrentPosition().l & 8) != 0 && (ec2Var2.getCurrentPosition().l & 1) != 0) || (ec2Var2.getCurrentMessagesGroup() != null && ec2Var2.getCurrentMessagesGroup().i))) {
            ec2Var2.q1(canvas, ec2Var2.getAlpha(), null);
            ec2Var2.V0(canvas, ec2Var2.getAlpha());
        }
        if (ec2Var2.getCurrentPosition() != null) {
            ec2Var2.h1(canvas, ec2Var2.getAlpha());
        }
        if (ec2Var2.getCurrentPosition() == null || ec2Var2.getCurrentPosition().h) {
            ec2Var2.A1(ec2Var2.getAlpha(), canvas, true);
        }
        ec2Var2.i1(canvas);
        ec2Var2.getTransitionParams().d();
        canvas.restore();
        ec2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof w77)) {
                w77 w77Var = (w77) childAt;
                w77Var.Md = childAt.getTop();
                w77Var.Nd = childAt.getBottom();
                w77Var.Od = w77Var.getMessageObject().e1();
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
        x77 x77Var = this.j3;
        if (x77Var.N.isEmpty()) {
            f = -6.0f;
        } else {
            f = 48.0f;
        }
        int M = gl.M(f);
        ViewGroup viewGroup = x77Var.Z;
        if (viewGroup == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = viewGroup.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((gl.q.y - (M + measuredHeight)) - gl.M(8.0f)) - x77Var.d.b), Integer.MIN_VALUE));
        if (x77Var.p0) {
            l = x77Var.Y;
        } else {
            l = x77Var.W.l();
        }
        int max = Math.max(gl.M(12.0f) + l, -((gl.M(7.0f) + x77Var.r0[0]) - getMeasuredWidth()));
        int i4 = x77Var.O;
        int measuredWidth = getMeasuredWidth() - max;
        if (x77Var.P.i()) {
            i3 = 0;
        } else {
            i3 = 40;
        }
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - gl.M(8.0f)) + Math.max(0, i4 - (measuredWidth - gl.M(i3 + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
