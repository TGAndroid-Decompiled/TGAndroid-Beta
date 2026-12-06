package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class gb7 extends ce9 {
    public final ArrayList g3;
    public final zm h3;
    public final zm i3;
    public final uo3 j3;
    public final kb7 k3;

    public gb7(kb7 kb7Var, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.k3 = kb7Var;
        this.g3 = new ArrayList(10);
        n63 n63Var = n63.h;
        this.h3 = new zm(this, 0L, 360L, n63Var);
        this.i3 = new zm(this, 0L, 360L, n63Var);
        this.j3 = new uo3((byte) 8);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gb7.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qd2 qd2Var;
        kb7 kb7Var = this.k3;
        if (kb7Var.w && ((view == (qd2Var = kb7Var.Q) && qd2Var != null && qd2Var.getCurrentPosition() == null) || view == kb7Var.X)) {
            return false;
        }
        if (!(view instanceof qd2)) {
            return true;
        }
        qd2 qd2Var2 = (qd2) view;
        qd2Var2.setInvalidatesParent(true);
        qd2Var2.R0(canvas);
        canvas.save();
        canvas.translate(qd2Var2.getX(), qd2Var2.getY());
        canvas.scale(qd2Var2.getScaleX(), qd2Var2.getScaleY(), qd2Var2.getPivotX(), qd2Var2.getPivotY());
        if (qd2Var2.K0() && qd2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, qd2Var2.getPaddingTop());
            qd2Var2.L0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(qd2Var2.getX(), qd2Var2.getY() + qd2Var2.getPaddingTop());
        canvas.scale(qd2Var2.getScaleX(), qd2Var2.getScaleY(), qd2Var2.getPivotX(), qd2Var2.getPivotY());
        if (qd2Var2.getCurrentPosition() != null && (((qd2Var2.getCurrentPosition().l & qd2Var2.F()) != 0 && (qd2Var2.getCurrentPosition().l & 1) != 0) || (qd2Var2.getCurrentMessagesGroup() != null && qd2Var2.getCurrentMessagesGroup().i))) {
            qd2Var2.P0(qd2Var2.getAlpha(), canvas, false);
        }
        if (qd2Var2.getCurrentPosition() != null && (((qd2Var2.getCurrentPosition().l & 8) != 0 && (qd2Var2.getCurrentPosition().l & 1) != 0) || (qd2Var2.getCurrentMessagesGroup() != null && qd2Var2.getCurrentMessagesGroup().i))) {
            qd2Var2.p1(canvas, qd2Var2.getAlpha(), null);
            qd2Var2.U0(canvas, qd2Var2.getAlpha());
        }
        if (qd2Var2.getCurrentPosition() != null) {
            qd2Var2.g1(canvas, qd2Var2.getAlpha());
        }
        if (qd2Var2.getCurrentPosition() == null || qd2Var2.getCurrentPosition().h) {
            qd2Var2.z1(qd2Var2.getAlpha(), canvas, true);
        }
        qd2Var2.h1(canvas);
        qd2Var2.getTransitionParams().d();
        canvas.restore();
        qd2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof jb7)) {
                jb7 jb7Var = (jb7) childAt;
                jb7Var.Nd = childAt.getTop();
                jb7Var.Od = childAt.getBottom();
                jb7Var.Pd = jb7Var.getMessageObject().f1();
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
        kb7 kb7Var = this.k3;
        if (kb7Var.N.isEmpty()) {
            f = -6.0f;
        } else {
            f = 48.0f;
        }
        int M = ul.M(f);
        ViewGroup viewGroup = kb7Var.Z;
        if (viewGroup == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = viewGroup.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((ul.q.y - (M + measuredHeight)) - ul.M(8.0f)) - kb7Var.d.b), Integer.MIN_VALUE));
        if (kb7Var.p0) {
            l = kb7Var.Y;
        } else {
            l = kb7Var.W.l();
        }
        int max = Math.max(ul.M(12.0f) + l, -((ul.M(7.0f) + kb7Var.r0[0]) - getMeasuredWidth()));
        int i4 = kb7Var.O;
        int measuredWidth = getMeasuredWidth() - max;
        if (kb7Var.P.i()) {
            i3 = 0;
        } else {
            i3 = 40;
        }
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - ul.M(8.0f)) + Math.max(0, i4 - (measuredWidth - ul.M(i3 + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
