package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class qi7 extends bn9 {
    public final ArrayList j3;
    public final hn k3;
    public final hn l3;
    public final re3 m3;
    public final ui7 n3;

    public qi7(ui7 ui7Var, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.n3 = ui7Var;
        this.j3 = new ArrayList(10);
        i83 i83Var = i83.h;
        this.k3 = new hn(this, 0L, 360L, i83Var);
        this.l3 = new hn(this, 0L, 360L, i83Var);
        this.m3 = new re3((byte) 12);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi7.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bf2 bf2Var;
        ui7 ui7Var = this.n3;
        if (ui7Var.w && ((view == (bf2Var = ui7Var.T) && bf2Var != null && bf2Var.getCurrentPosition() == null) || view == ui7Var.a0)) {
            return false;
        }
        if (!(view instanceof bf2)) {
            return true;
        }
        bf2 bf2Var2 = (bf2) view;
        bf2Var2.setInvalidatesParent(true);
        bf2Var2.R0(canvas);
        canvas.save();
        canvas.translate(bf2Var2.getX(), bf2Var2.getY());
        canvas.scale(bf2Var2.getScaleX(), bf2Var2.getScaleY(), bf2Var2.getPivotX(), bf2Var2.getPivotY());
        if (bf2Var2.K0() && bf2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, bf2Var2.getPaddingTop());
            bf2Var2.L0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(bf2Var2.getX(), bf2Var2.getY() + bf2Var2.getPaddingTop());
        canvas.scale(bf2Var2.getScaleX(), bf2Var2.getScaleY(), bf2Var2.getPivotX(), bf2Var2.getPivotY());
        if (bf2Var2.getCurrentPosition() != null && (((bf2Var2.getCurrentPosition().l & bf2Var2.z()) != 0 && (bf2Var2.getCurrentPosition().l & 1) != 0) || (bf2Var2.getCurrentMessagesGroup() != null && bf2Var2.getCurrentMessagesGroup().i))) {
            bf2Var2.P0(bf2Var2.getAlpha(), canvas, false);
        }
        if (bf2Var2.getCurrentPosition() != null && (((bf2Var2.getCurrentPosition().l & 8) != 0 && (bf2Var2.getCurrentPosition().l & 1) != 0) || (bf2Var2.getCurrentMessagesGroup() != null && bf2Var2.getCurrentMessagesGroup().i))) {
            bf2Var2.p1(canvas, bf2Var2.getAlpha(), null);
            bf2Var2.U0(canvas, bf2Var2.getAlpha());
        }
        if (bf2Var2.getCurrentPosition() != null) {
            bf2Var2.g1(canvas, bf2Var2.getAlpha());
        }
        if (bf2Var2.getCurrentPosition() == null || bf2Var2.getCurrentPosition().h) {
            bf2Var2.z1(bf2Var2.getAlpha(), canvas, true);
        }
        bf2Var2.h1(canvas);
        bf2Var2.getTransitionParams().d();
        canvas.restore();
        bf2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof ti7)) {
                ti7 ti7Var = (ti7) childAt;
                ti7Var.qe = childAt.getTop();
                ti7Var.re = childAt.getBottom();
                ti7Var.se = ti7Var.getMessageObject().f1();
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
        ui7 ui7Var = this.n3;
        if (ui7Var.Q.isEmpty()) {
            f = -6.0f;
        } else {
            f = 48.0f;
        }
        int M = cm.M(f);
        ViewGroup viewGroup = ui7Var.c0;
        if (viewGroup == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = viewGroup.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((cm.q.y - (M + measuredHeight)) - cm.M(8.0f)) - ui7Var.d.b), Integer.MIN_VALUE));
        if (ui7Var.s0) {
            l = ui7Var.b0;
        } else {
            l = ui7Var.Z.l();
        }
        int max = Math.max(cm.M(12.0f) + l, -((cm.M(7.0f) + ui7Var.u0[0]) - getMeasuredWidth()));
        int i4 = ui7Var.R;
        int measuredWidth = getMeasuredWidth() - max;
        if (ui7Var.S.i()) {
            i3 = 0;
        } else {
            i3 = 40;
        }
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - cm.M(8.0f)) + Math.max(0, i4 - (measuredWidth - cm.M(i3 + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
