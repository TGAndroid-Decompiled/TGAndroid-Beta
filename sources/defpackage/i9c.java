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
public final class i9c extends mwa {
    public boolean U;
    public final Paint V;
    public final z9c W;

    public i9c(z9c z9cVar, Context context) {
        super(context, null);
        this.W = z9cVar;
        setWillNotDraw(false);
        this.V = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int measuredWidth;
        int measuredHeight;
        z9c z9cVar = this.W;
        m55 m55Var = z9cVar.k1;
        m55 m55Var2 = z9cVar.j1;
        st3 st3Var = z9cVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && st3Var != null) {
            z9cVar.z0();
            om3 om3Var = z9cVar.N0;
            if (om3Var != null) {
                measuredWidth = om3Var.fragmentView.getMeasuredWidth();
            } else {
                measuredWidth = getMeasuredWidth();
            }
            om3 om3Var2 = z9cVar.N0;
            if (om3Var2 != null) {
                measuredHeight = om3Var2.fragmentView.getMeasuredHeight();
            } else {
                measuredHeight = getMeasuredHeight();
            }
            if (m55Var2 != null && !m55Var2.r && m55Var2.j(measuredWidth, measuredHeight)) {
                st3Var.b(m55Var2.h(measuredWidth, measuredHeight), -3);
                m55Var2.i();
            }
            if (m55Var != null && !m55Var.r && m55Var.j(measuredWidth, measuredHeight)) {
                st3Var.b(m55Var.h(measuredWidth, measuredHeight), -2);
                m55Var.i();
            }
        }
        super.dispatchDraw(canvas);
        if (z9cVar.isInPreviewMode()) {
            int themedColor = z9cVar.getThemedColor(cyb.X5);
            Paint paint = this.V;
            paint.setColor(themedColor);
            paint.setAlpha((int) (z9cVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), bm.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), cyb.h0);
        } else {
            canvas2 = canvas;
        }
        if (z9cVar.N0 == null) {
            bm.P(canvas2, this, z9cVar.getThemedColor(cyb.X5), z9cVar.h1, 1.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        z9c z9cVar = this.W;
        aVar = ((e) z9cVar).actionBar;
        if (view == aVar && !z9cVar.isInPreviewMode()) {
            aVar2 = ((e) z9cVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) z9cVar).actionBar;
            float height = aVar3.getHeight();
            ctc ctcVar = z9cVar.b1;
            if (ctcVar != null && ctcVar.getVisibility() != 8) {
                f = z9cVar.b1.getMeasuredHeight();
            } else {
                f = 0.0f;
            }
            int i = (int) (y + ((int) ((f * z9cVar.X) + height)));
            ((ActionBarLayout) z9cVar.getParentLayout()).n(canvas, (int) ((1.0f - z9cVar.X) * 255.0f), i);
            float f2 = z9cVar.X;
            if (f2 > 0.0f) {
                if (f2 < 1.0f) {
                    int alpha = cyb.h0.getAlpha();
                    cyb.h0.setAlpha((int) (alpha * z9cVar.X));
                    float f3 = i;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, cyb.h0);
                    cyb.h0.setAlpha(alpha);
                } else {
                    float f4 = i;
                    canvas.drawLine(0.0f, f4, getMeasuredWidth(), f4, cyb.h0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i9c.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        z9c z9cVar = this.W;
        j09 j09Var = z9cVar.p0;
        if (j09Var != null) {
            this.U = true;
            ViewGroup.LayoutParams layoutParams = j09Var.getLayoutParams();
            int M = bm.M(51.0f);
            int i4 = z9cVar.h1;
            layoutParams.height = M + i4;
            z9cVar.p0.setPadding(0, 0, 0, i4);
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
