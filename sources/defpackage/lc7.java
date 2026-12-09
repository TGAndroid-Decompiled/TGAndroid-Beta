package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class lc7 extends hf9 {
    public final ArrayList g3;
    public final gn h3;
    public final gn i3;
    public final xo3 j3;
    public final pc7 k3;

    public lc7(pc7 pc7Var, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.k3 = pc7Var;
        this.g3 = new ArrayList(10);
        t63 t63Var = t63.h;
        this.h3 = new gn(this, 0L, 360L, t63Var);
        this.i3 = new gn(this, 0L, 360L, t63Var);
        this.j3 = new xo3((byte) 8);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc7.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vd2 vd2Var;
        pc7 pc7Var = this.k3;
        if (pc7Var.w && ((view == (vd2Var = pc7Var.Q) && vd2Var != null && vd2Var.getCurrentPosition() == null) || view == pc7Var.X)) {
            return false;
        }
        if (!(view instanceof vd2)) {
            return true;
        }
        vd2 vd2Var2 = (vd2) view;
        vd2Var2.setInvalidatesParent(true);
        vd2Var2.R0(canvas);
        canvas.save();
        canvas.translate(vd2Var2.getX(), vd2Var2.getY());
        canvas.scale(vd2Var2.getScaleX(), vd2Var2.getScaleY(), vd2Var2.getPivotX(), vd2Var2.getPivotY());
        if (vd2Var2.K0() && vd2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, vd2Var2.getPaddingTop());
            vd2Var2.L0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(vd2Var2.getX(), vd2Var2.getY() + vd2Var2.getPaddingTop());
        canvas.scale(vd2Var2.getScaleX(), vd2Var2.getScaleY(), vd2Var2.getPivotX(), vd2Var2.getPivotY());
        if (vd2Var2.getCurrentPosition() != null && (((vd2Var2.getCurrentPosition().l & vd2Var2.B()) != 0 && (vd2Var2.getCurrentPosition().l & 1) != 0) || (vd2Var2.getCurrentMessagesGroup() != null && vd2Var2.getCurrentMessagesGroup().i))) {
            vd2Var2.P0(vd2Var2.getAlpha(), canvas, false);
        }
        if (vd2Var2.getCurrentPosition() != null && (((vd2Var2.getCurrentPosition().l & 8) != 0 && (vd2Var2.getCurrentPosition().l & 1) != 0) || (vd2Var2.getCurrentMessagesGroup() != null && vd2Var2.getCurrentMessagesGroup().i))) {
            vd2Var2.p1(canvas, vd2Var2.getAlpha(), null);
            vd2Var2.U0(canvas, vd2Var2.getAlpha());
        }
        if (vd2Var2.getCurrentPosition() != null) {
            vd2Var2.g1(canvas, vd2Var2.getAlpha());
        }
        if (vd2Var2.getCurrentPosition() == null || vd2Var2.getCurrentPosition().h) {
            vd2Var2.z1(vd2Var2.getAlpha(), canvas, true);
        }
        vd2Var2.h1(canvas);
        vd2Var2.getTransitionParams().d();
        canvas.restore();
        vd2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof oc7)) {
                oc7 oc7Var = (oc7) childAt;
                oc7Var.Nd = childAt.getTop();
                oc7Var.Od = childAt.getBottom();
                oc7Var.Pd = oc7Var.getMessageObject().f1();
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
        pc7 pc7Var = this.k3;
        if (pc7Var.N.isEmpty()) {
            f = -6.0f;
        } else {
            f = 48.0f;
        }
        int M = bm.M(f);
        ViewGroup viewGroup = pc7Var.Z;
        if (viewGroup == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = viewGroup.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((bm.q.y - (M + measuredHeight)) - bm.M(8.0f)) - pc7Var.d.b), Integer.MIN_VALUE));
        if (pc7Var.p0) {
            l = pc7Var.Y;
        } else {
            l = pc7Var.W.l();
        }
        int max = Math.max(bm.M(12.0f) + l, -((bm.M(7.0f) + pc7Var.r0[0]) - getMeasuredWidth()));
        int i4 = pc7Var.O;
        int measuredWidth = getMeasuredWidth() - max;
        if (pc7Var.P.i()) {
            i3 = 0;
        } else {
            i3 = 40;
        }
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - bm.M(8.0f)) + Math.max(0, i4 - (measuredWidth - bm.M(i3 + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
