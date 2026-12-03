package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class qa7 extends mc9 {
    public final ArrayList f3;
    public final um g3;
    public final um h3;
    public final oo3 i3;
    public final ua7 j3;

    public qa7(ua7 ua7Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.j3 = ua7Var;
        this.f3 = new ArrayList(10);
        k63 k63Var = k63.h;
        this.g3 = new um(this, 0L, 360L, k63Var);
        this.h3 = new um(this, 0L, 360L, k63Var);
        this.i3 = new oo3((byte) 8);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qa7.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        md2 md2Var;
        ua7 ua7Var = this.j3;
        if (ua7Var.w && ((view == (md2Var = ua7Var.Q) && md2Var != null && md2Var.getCurrentPosition() == null) || view == ua7Var.X)) {
            return false;
        }
        if (!(view instanceof md2)) {
            return true;
        }
        md2 md2Var2 = (md2) view;
        md2Var2.setInvalidatesParent(true);
        md2Var2.S0(canvas);
        canvas.save();
        canvas.translate(md2Var2.getX(), md2Var2.getY());
        canvas.scale(md2Var2.getScaleX(), md2Var2.getScaleY(), md2Var2.getPivotX(), md2Var2.getPivotY());
        if (md2Var2.L0() && md2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, md2Var2.getPaddingTop());
            md2Var2.M0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(md2Var2.getX(), md2Var2.getY() + md2Var2.getPaddingTop());
        canvas.scale(md2Var2.getScaleX(), md2Var2.getScaleY(), md2Var2.getPivotX(), md2Var2.getPivotY());
        if (md2Var2.getCurrentPosition() != null && (((md2Var2.getCurrentPosition().l & md2Var2.F()) != 0 && (md2Var2.getCurrentPosition().l & 1) != 0) || (md2Var2.getCurrentMessagesGroup() != null && md2Var2.getCurrentMessagesGroup().i))) {
            md2Var2.Q0(md2Var2.getAlpha(), canvas, false);
        }
        if (md2Var2.getCurrentPosition() != null && (((md2Var2.getCurrentPosition().l & 8) != 0 && (md2Var2.getCurrentPosition().l & 1) != 0) || (md2Var2.getCurrentMessagesGroup() != null && md2Var2.getCurrentMessagesGroup().i))) {
            md2Var2.q1(canvas, md2Var2.getAlpha(), null);
            md2Var2.V0(canvas, md2Var2.getAlpha());
        }
        if (md2Var2.getCurrentPosition() != null) {
            md2Var2.h1(canvas, md2Var2.getAlpha());
        }
        if (md2Var2.getCurrentPosition() == null || md2Var2.getCurrentPosition().h) {
            md2Var2.A1(md2Var2.getAlpha(), canvas, true);
        }
        md2Var2.i1(canvas);
        md2Var2.getTransitionParams().d();
        canvas.restore();
        md2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof ta7)) {
                ta7 ta7Var = (ta7) childAt;
                ta7Var.Pd = childAt.getTop();
                ta7Var.Qd = childAt.getBottom();
                ta7Var.Rd = ta7Var.getMessageObject().f1();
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
        ua7 ua7Var = this.j3;
        if (ua7Var.N.isEmpty()) {
            f = -6.0f;
        } else {
            f = 48.0f;
        }
        int M = pl.M(f);
        ViewGroup viewGroup = ua7Var.Z;
        if (viewGroup == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = viewGroup.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((pl.q.y - (M + measuredHeight)) - pl.M(8.0f)) - ua7Var.d.b), Integer.MIN_VALUE));
        if (ua7Var.p0) {
            l = ua7Var.Y;
        } else {
            l = ua7Var.W.l();
        }
        int max = Math.max(pl.M(12.0f) + l, -((pl.M(7.0f) + ua7Var.r0[0]) - getMeasuredWidth()));
        int i4 = ua7Var.O;
        int measuredWidth = getMeasuredWidth() - max;
        if (ua7Var.P.i()) {
            i3 = 0;
        } else {
            i3 = 40;
        }
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - pl.M(8.0f)) + Math.max(0, i4 - (measuredWidth - pl.M(i3 + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
