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
public final class m9c extends pwa {
    public boolean U;
    public final Paint V;
    public final dac W;

    public m9c(dac dacVar, Context context) {
        super(context, null);
        this.W = dacVar;
        setWillNotDraw(false);
        this.V = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int measuredWidth;
        int measuredHeight;
        dac dacVar = this.W;
        p55 p55Var = dacVar.k1;
        p55 p55Var2 = dacVar.j1;
        tt3 tt3Var = dacVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && tt3Var != null) {
            dacVar.z0();
            om3 om3Var = dacVar.N0;
            if (om3Var != null) {
                measuredWidth = om3Var.fragmentView.getMeasuredWidth();
            } else {
                measuredWidth = getMeasuredWidth();
            }
            om3 om3Var2 = dacVar.N0;
            if (om3Var2 != null) {
                measuredHeight = om3Var2.fragmentView.getMeasuredHeight();
            } else {
                measuredHeight = getMeasuredHeight();
            }
            if (p55Var2 != null && !p55Var2.r && p55Var2.j(measuredWidth, measuredHeight)) {
                tt3Var.b(p55Var2.h(measuredWidth, measuredHeight), -3);
                p55Var2.i();
            }
            if (p55Var != null && !p55Var.r && p55Var.j(measuredWidth, measuredHeight)) {
                tt3Var.b(p55Var.h(measuredWidth, measuredHeight), -2);
                p55Var.i();
            }
        }
        super.dispatchDraw(canvas);
        if (dacVar.isInPreviewMode()) {
            int themedColor = dacVar.getThemedColor(gyb.X5);
            Paint paint = this.V;
            paint.setColor(themedColor);
            paint.setAlpha((int) (dacVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), bm.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), gyb.h0);
        } else {
            canvas2 = canvas;
        }
        if (dacVar.N0 == null) {
            bm.P(canvas2, this, dacVar.getThemedColor(gyb.X5), dacVar.h1, 1.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        dac dacVar = this.W;
        aVar = ((e) dacVar).actionBar;
        if (view == aVar && !dacVar.isInPreviewMode()) {
            aVar2 = ((e) dacVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) dacVar).actionBar;
            float height = aVar3.getHeight();
            gtc gtcVar = dacVar.b1;
            if (gtcVar != null && gtcVar.getVisibility() != 8) {
                f = dacVar.b1.getMeasuredHeight();
            } else {
                f = 0.0f;
            }
            int i = (int) (y + ((int) ((f * dacVar.X) + height)));
            ((ActionBarLayout) dacVar.getParentLayout()).n(canvas, (int) ((1.0f - dacVar.X) * 255.0f), i);
            float f2 = dacVar.X;
            if (f2 > 0.0f) {
                if (f2 < 1.0f) {
                    int alpha = gyb.h0.getAlpha();
                    gyb.h0.setAlpha((int) (alpha * dacVar.X));
                    float f3 = i;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, gyb.h0);
                    gyb.h0.setAlpha(alpha);
                } else {
                    float f4 = i;
                    canvas.drawLine(0.0f, f4, getMeasuredWidth(), f4, gyb.h0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m9c.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        dac dacVar = this.W;
        m09 m09Var = dacVar.p0;
        if (m09Var != null) {
            this.U = true;
            ViewGroup.LayoutParams layoutParams = m09Var.getLayoutParams();
            int M = bm.M(51.0f);
            int i4 = dacVar.h1;
            layoutParams.height = M + i4;
            dacVar.p0.setPadding(0, 0, 0, i4);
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
