package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class n87 extends u99 {
    public final ArrayList f3;
    public final mn g3;
    public final mn h3;
    public final wn3 i3;
    public final r87 j3;

    public n87(r87 r87Var, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.j3 = r87Var;
        this.f3 = new ArrayList(10);
        r53 r53Var = r53.h;
        this.g3 = new mn(this, 0L, 360L, r53Var);
        this.h3 = new mn(this, 0L, 360L, r53Var);
        this.i3 = new wn3((byte) 8);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n87.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bd2 bd2Var;
        r87 r87Var = this.j3;
        if (r87Var.w && ((view == (bd2Var = r87Var.Q) && bd2Var != null && bd2Var.getCurrentPosition() == null) || view == r87Var.X)) {
            return false;
        }
        if (!(view instanceof bd2)) {
            return true;
        }
        bd2 bd2Var2 = (bd2) view;
        bd2Var2.setInvalidatesParent(true);
        bd2Var2.S0(canvas);
        canvas.save();
        canvas.translate(bd2Var2.getX(), bd2Var2.getY());
        canvas.scale(bd2Var2.getScaleX(), bd2Var2.getScaleY(), bd2Var2.getPivotX(), bd2Var2.getPivotY());
        if (bd2Var2.L0() && bd2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, bd2Var2.getPaddingTop());
            bd2Var2.M0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(bd2Var2.getX(), bd2Var2.getY() + bd2Var2.getPaddingTop());
        canvas.scale(bd2Var2.getScaleX(), bd2Var2.getScaleY(), bd2Var2.getPivotX(), bd2Var2.getPivotY());
        if (bd2Var2.getCurrentPosition() != null && (((bd2Var2.getCurrentPosition().l & bd2Var2.F()) != 0 && (bd2Var2.getCurrentPosition().l & 1) != 0) || (bd2Var2.getCurrentMessagesGroup() != null && bd2Var2.getCurrentMessagesGroup().i))) {
            bd2Var2.Q0(bd2Var2.getAlpha(), canvas, false);
        }
        if (bd2Var2.getCurrentPosition() != null && (((bd2Var2.getCurrentPosition().l & 8) != 0 && (bd2Var2.getCurrentPosition().l & 1) != 0) || (bd2Var2.getCurrentMessagesGroup() != null && bd2Var2.getCurrentMessagesGroup().i))) {
            bd2Var2.q1(canvas, bd2Var2.getAlpha(), null);
            bd2Var2.V0(canvas, bd2Var2.getAlpha());
        }
        if (bd2Var2.getCurrentPosition() != null) {
            bd2Var2.h1(canvas, bd2Var2.getAlpha());
        }
        if (bd2Var2.getCurrentPosition() == null || bd2Var2.getCurrentPosition().h) {
            bd2Var2.A1(bd2Var2.getAlpha(), canvas, true);
        }
        bd2Var2.i1(canvas);
        bd2Var2.getTransitionParams().d();
        canvas.restore();
        bd2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof q87)) {
                q87 q87Var = (q87) childAt;
                q87Var.Md = childAt.getTop();
                q87Var.Nd = childAt.getBottom();
                q87Var.Od = q87Var.getMessageObject().e1();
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
        r87 r87Var = this.j3;
        if (r87Var.N.isEmpty()) {
            f = -6.0f;
        } else {
            f = 48.0f;
        }
        int L = hm.L(f);
        ViewGroup viewGroup = r87Var.Z;
        if (viewGroup == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = viewGroup.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((hm.q.y - (L + measuredHeight)) - hm.L(8.0f)) - r87Var.d.b), Integer.MIN_VALUE));
        if (r87Var.p0) {
            l = r87Var.Y;
        } else {
            l = r87Var.W.l();
        }
        int max = Math.max(hm.L(12.0f) + l, -((hm.L(7.0f) + r87Var.r0[0]) - getMeasuredWidth()));
        int i4 = r87Var.O;
        int measuredWidth = getMeasuredWidth() - max;
        if (r87Var.P.i()) {
            i3 = 0;
        } else {
            i3 = 40;
        }
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - hm.L(8.0f)) + Math.max(0, i4 - (measuredWidth - hm.L(i3 + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
