package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class k9c extends nwa {
    public boolean U;
    public final Paint V;
    public final bac W;

    public k9c(bac bacVar, Context context) {
        super(context, null);
        this.W = bacVar;
        setWillNotDraw(false);
        this.V = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int measuredWidth;
        int measuredHeight;
        bac bacVar = this.W;
        n55 n55Var = bacVar.k1;
        n55 n55Var2 = bacVar.j1;
        tt3 tt3Var = bacVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && tt3Var != null) {
            bacVar.z0();
            om3 om3Var = bacVar.N0;
            if (om3Var != null) {
                measuredWidth = om3Var.fragmentView.getMeasuredWidth();
            } else {
                measuredWidth = getMeasuredWidth();
            }
            om3 om3Var2 = bacVar.N0;
            if (om3Var2 != null) {
                measuredHeight = om3Var2.fragmentView.getMeasuredHeight();
            } else {
                measuredHeight = getMeasuredHeight();
            }
            if (n55Var2 != null && !n55Var2.r && n55Var2.j(measuredWidth, measuredHeight)) {
                tt3Var.b(n55Var2.h(measuredWidth, measuredHeight), -3);
                n55Var2.i();
            }
            if (n55Var != null && !n55Var.r && n55Var.j(measuredWidth, measuredHeight)) {
                tt3Var.b(n55Var.h(measuredWidth, measuredHeight), -2);
                n55Var.i();
            }
        }
        super.dispatchDraw(canvas);
        if (bacVar.isInPreviewMode()) {
            int themedColor = bacVar.getThemedColor(eyb.X5);
            Paint paint = this.V;
            paint.setColor(themedColor);
            paint.setAlpha((int) (bacVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), bm.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), eyb.h0);
        } else {
            canvas2 = canvas;
        }
        if (bacVar.N0 == null) {
            bm.P(canvas2, this, bacVar.getThemedColor(eyb.X5), bacVar.h1, 1.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        bac bacVar = this.W;
        aVar = ((e) bacVar).actionBar;
        if (view == aVar && !bacVar.isInPreviewMode()) {
            aVar2 = ((e) bacVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) bacVar).actionBar;
            float height = aVar3.getHeight();
            etc etcVar = bacVar.b1;
            if (etcVar != null && etcVar.getVisibility() != 8) {
                f = bacVar.b1.getMeasuredHeight();
            } else {
                f = 0.0f;
            }
            int i = (int) (y + ((int) ((f * bacVar.X) + height)));
            ((ActionBarLayout) bacVar.getParentLayout()).n(canvas, (int) ((1.0f - bacVar.X) * 255.0f), i);
            float f2 = bacVar.X;
            if (f2 > 0.0f) {
                if (f2 < 1.0f) {
                    int alpha = eyb.h0.getAlpha();
                    eyb.h0.setAlpha((int) (alpha * bacVar.X));
                    float f3 = i;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, eyb.h0);
                    eyb.h0.setAlpha(alpha);
                } else {
                    float f4 = i;
                    canvas.drawLine(0.0f, f4, getMeasuredWidth(), f4, eyb.h0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k9c.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        bac bacVar = this.W;
        k09 k09Var = bacVar.p0;
        if (k09Var != null) {
            this.U = true;
            ViewGroup.LayoutParams layoutParams = k09Var.getLayoutParams();
            int M = bm.M(51.0f);
            int i4 = bacVar.h1;
            layoutParams.height = M + i4;
            bacVar.p0.setPadding(0, 0, 0, i4);
            this.U = false;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt instanceof a) {
                childAt.measure(i, 0);
                i5 = childAt.getMeasuredHeight();
            }
        }
        int i7 = 0;
        while (i7 < getChildCount()) {
            View childAt2 = getChildAt(i7);
            if (!(childAt2 instanceof a)) {
                if (childAt2.getFitsSystemWindows()) {
                    measureChildWithMargins(childAt2, i, 0, i2, 0);
                } else {
                    i3 = i5;
                    measureChildWithMargins(childAt2, i, 0, i2, i3);
                    i7++;
                    i5 = i3;
                }
            }
            i3 = i5;
            i7++;
            i5 = i3;
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final void requestLayout() {
        if (this.U) {
            return;
        }
        super.requestLayout();
    }
}
