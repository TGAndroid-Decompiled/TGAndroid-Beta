package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class rj7 extends oo9 {
    public final ArrayList i3;
    public final go j3;
    public final go k3;
    public final t63 l3;
    public final vj7 m3;

    public rj7(vj7 vj7Var, Context context, krd krdVar) {
        super(context, krdVar);
        this.m3 = vj7Var;
        this.i3 = new ArrayList(10);
        d93 d93Var = d93.h;
        this.j3 = new go(this, 0L, 360L, d93Var);
        this.k3 = new go(this, 0L, 360L, d93Var);
        this.l3 = new t63((byte) 13);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj7.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        wf2 wf2Var;
        vj7 vj7Var = this.m3;
        if (vj7Var.w && ((view == (wf2Var = vj7Var.T) && wf2Var != null && wf2Var.getCurrentPosition() == null) || view == vj7Var.a0)) {
            return false;
        }
        if (!(view instanceof wf2)) {
            return true;
        }
        wf2 wf2Var2 = (wf2) view;
        wf2Var2.setInvalidatesParent(true);
        wf2Var2.T0(canvas);
        canvas.save();
        canvas.translate(wf2Var2.getX(), wf2Var2.getY());
        canvas.scale(wf2Var2.getScaleX(), wf2Var2.getScaleY(), wf2Var2.getPivotX(), wf2Var2.getPivotY());
        if (wf2Var2.M0() && wf2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, wf2Var2.getPaddingTop());
            wf2Var2.N0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(wf2Var2.getX(), wf2Var2.getY() + wf2Var2.getPaddingTop());
        canvas.scale(wf2Var2.getScaleX(), wf2Var2.getScaleY(), wf2Var2.getPivotX(), wf2Var2.getPivotY());
        if (wf2Var2.getCurrentPosition() != null && (((wf2Var2.getCurrentPosition().l & wf2Var2.x()) != 0 && (wf2Var2.getCurrentPosition().l & 1) != 0) || (wf2Var2.getCurrentMessagesGroup() != null && wf2Var2.getCurrentMessagesGroup().i))) {
            wf2Var2.R0(wf2Var2.getAlpha(), canvas, false);
        }
        if (wf2Var2.getCurrentPosition() != null && (((wf2Var2.getCurrentPosition().l & 8) != 0 && (wf2Var2.getCurrentPosition().l & 1) != 0) || (wf2Var2.getCurrentMessagesGroup() != null && wf2Var2.getCurrentMessagesGroup().i))) {
            wf2Var2.s1(canvas, wf2Var2.getAlpha(), null);
            wf2Var2.W0(canvas, wf2Var2.getAlpha());
        }
        if (wf2Var2.getCurrentPosition() != null) {
            wf2Var2.j1(canvas, wf2Var2.getAlpha());
        }
        if (wf2Var2.getCurrentPosition() == null || wf2Var2.getCurrentPosition().h) {
            wf2Var2.C1(wf2Var2.getAlpha(), canvas, true);
        }
        wf2Var2.k1(canvas);
        wf2Var2.getTransitionParams().d();
        canvas.restore();
        wf2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof uj7)) {
                uj7 uj7Var = (uj7) childAt;
                uj7Var.Ke = childAt.getTop();
                uj7Var.Le = childAt.getBottom();
                uj7Var.Me = uj7Var.getMessageObject().i1();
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
        vj7 vj7Var = this.m3;
        if (vj7Var.Q.isEmpty()) {
            f = -6.0f;
        } else {
            f = 48.0f;
        }
        int M = an.M(f);
        ViewGroup viewGroup = vj7Var.c0;
        if (viewGroup == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = viewGroup.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((an.q.y - (M + measuredHeight)) - an.M(8.0f)) - vj7Var.d.b), Integer.MIN_VALUE));
        if (vj7Var.s0) {
            l = vj7Var.b0;
        } else {
            l = vj7Var.Z.l();
        }
        int max = Math.max(an.M(12.0f) + l, -((an.M(7.0f) + vj7Var.u0[0]) - getMeasuredWidth()));
        int i4 = vj7Var.R;
        int measuredWidth = getMeasuredWidth() - max;
        if (vj7Var.S.i()) {
            i3 = 0;
        } else {
            i3 = 40;
        }
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - an.M(8.0f)) + Math.max(0, i4 - (measuredWidth - an.M(i3 + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
