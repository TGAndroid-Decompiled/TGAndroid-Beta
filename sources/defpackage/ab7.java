package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ab7 extends td9 {
    public final ArrayList f3;
    public final um g3;
    public final um h3;
    public final oo3 i3;
    public final eb7 j3;

    public ab7(eb7 eb7Var, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.j3 = eb7Var;
        this.f3 = new ArrayList(10);
        j63 j63Var = j63.h;
        this.g3 = new um(this, 0L, 360L, j63Var);
        this.h3 = new um(this, 0L, 360L, j63Var);
        this.i3 = new oo3((byte) 8);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab7.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ld2 ld2Var;
        eb7 eb7Var = this.j3;
        if (eb7Var.w && ((view == (ld2Var = eb7Var.Q) && ld2Var != null && ld2Var.getCurrentPosition() == null) || view == eb7Var.X)) {
            return false;
        }
        if (!(view instanceof ld2)) {
            return true;
        }
        ld2 ld2Var2 = (ld2) view;
        ld2Var2.setInvalidatesParent(true);
        ld2Var2.S0(canvas);
        canvas.save();
        canvas.translate(ld2Var2.getX(), ld2Var2.getY());
        canvas.scale(ld2Var2.getScaleX(), ld2Var2.getScaleY(), ld2Var2.getPivotX(), ld2Var2.getPivotY());
        if (ld2Var2.L0() && ld2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, ld2Var2.getPaddingTop());
            ld2Var2.M0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(ld2Var2.getX(), ld2Var2.getY() + ld2Var2.getPaddingTop());
        canvas.scale(ld2Var2.getScaleX(), ld2Var2.getScaleY(), ld2Var2.getPivotX(), ld2Var2.getPivotY());
        if (ld2Var2.getCurrentPosition() != null && (((ld2Var2.getCurrentPosition().l & ld2Var2.D()) != 0 && (ld2Var2.getCurrentPosition().l & 1) != 0) || (ld2Var2.getCurrentMessagesGroup() != null && ld2Var2.getCurrentMessagesGroup().i))) {
            ld2Var2.Q0(ld2Var2.getAlpha(), canvas, false);
        }
        if (ld2Var2.getCurrentPosition() != null && (((ld2Var2.getCurrentPosition().l & 8) != 0 && (ld2Var2.getCurrentPosition().l & 1) != 0) || (ld2Var2.getCurrentMessagesGroup() != null && ld2Var2.getCurrentMessagesGroup().i))) {
            ld2Var2.q1(canvas, ld2Var2.getAlpha(), null);
            ld2Var2.V0(canvas, ld2Var2.getAlpha());
        }
        if (ld2Var2.getCurrentPosition() != null) {
            ld2Var2.h1(canvas, ld2Var2.getAlpha());
        }
        if (ld2Var2.getCurrentPosition() == null || ld2Var2.getCurrentPosition().h) {
            ld2Var2.A1(ld2Var2.getAlpha(), canvas, true);
        }
        ld2Var2.i1(canvas);
        ld2Var2.getTransitionParams().d();
        canvas.restore();
        ld2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof db7)) {
                db7 db7Var = (db7) childAt;
                db7Var.Pd = childAt.getTop();
                db7Var.Qd = childAt.getBottom();
                db7Var.Rd = db7Var.getMessageObject().f1();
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
        eb7 eb7Var = this.j3;
        if (eb7Var.N.isEmpty()) {
            f = -6.0f;
        } else {
            f = 48.0f;
        }
        int M = pl.M(f);
        ViewGroup viewGroup = eb7Var.Z;
        if (viewGroup == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = viewGroup.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((pl.q.y - (M + measuredHeight)) - pl.M(8.0f)) - eb7Var.d.b), Integer.MIN_VALUE));
        if (eb7Var.p0) {
            l = eb7Var.Y;
        } else {
            l = eb7Var.W.l();
        }
        int max = Math.max(pl.M(12.0f) + l, -((pl.M(7.0f) + eb7Var.r0[0]) - getMeasuredWidth()));
        int i4 = eb7Var.O;
        int measuredWidth = getMeasuredWidth() - max;
        if (eb7Var.P.i()) {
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
