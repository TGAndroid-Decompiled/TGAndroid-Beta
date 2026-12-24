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
public final class bcc extends oya {
    public boolean U;
    public final Paint V;
    public final scc W;

    public bcc(scc sccVar, Context context) {
        super(context, null);
        this.W = sccVar;
        setWillNotDraw(false);
        this.V = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int measuredWidth;
        int measuredHeight;
        scc sccVar = this.W;
        y55 y55Var = sccVar.k1;
        y55 y55Var2 = sccVar.j1;
        wt3 wt3Var = sccVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && wt3Var != null) {
            sccVar.z0();
            om3 om3Var = sccVar.N0;
            if (om3Var != null) {
                measuredWidth = om3Var.fragmentView.getMeasuredWidth();
            } else {
                measuredWidth = getMeasuredWidth();
            }
            om3 om3Var2 = sccVar.N0;
            if (om3Var2 != null) {
                measuredHeight = om3Var2.fragmentView.getMeasuredHeight();
            } else {
                measuredHeight = getMeasuredHeight();
            }
            if (y55Var2 != null && !y55Var2.r && y55Var2.l(measuredWidth, measuredHeight)) {
                wt3Var.b(y55Var2.j(measuredWidth, measuredHeight), -3);
                y55Var2.k();
            }
            if (y55Var != null && !y55Var.r && y55Var.l(measuredWidth, measuredHeight)) {
                wt3Var.b(y55Var.j(measuredWidth, measuredHeight), -2);
                y55Var.k();
            }
        }
        super.dispatchDraw(canvas);
        if (sccVar.isInPreviewMode()) {
            int themedColor = sccVar.getThemedColor(p0c.X5);
            Paint paint = this.V;
            paint.setColor(themedColor);
            paint.setAlpha((int) (sccVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), bm.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), p0c.h0);
        } else {
            canvas2 = canvas;
        }
        if (sccVar.N0 == null) {
            bm.P(canvas2, this, sccVar.getThemedColor(p0c.X5), sccVar.h1, 1.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        scc sccVar = this.W;
        aVar = ((e) sccVar).actionBar;
        if (view == aVar && !sccVar.isInPreviewMode()) {
            aVar2 = ((e) sccVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) sccVar).actionBar;
            float height = aVar3.getHeight();
            nwc nwcVar = sccVar.b1;
            if (nwcVar != null && nwcVar.getVisibility() != 8) {
                f = sccVar.b1.getMeasuredHeight();
            } else {
                f = 0.0f;
            }
            int i = (int) (y + ((int) ((f * sccVar.X) + height)));
            ((ActionBarLayout) sccVar.getParentLayout()).n(canvas, (int) ((1.0f - sccVar.X) * 255.0f), i);
            float f2 = sccVar.X;
            if (f2 > 0.0f) {
                if (f2 < 1.0f) {
                    int alpha = p0c.h0.getAlpha();
                    p0c.h0.setAlpha((int) (alpha * sccVar.X));
                    float f3 = i;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, p0c.h0);
                    p0c.h0.setAlpha(alpha);
                } else {
                    float f4 = i;
                    canvas.drawLine(0.0f, f4, getMeasuredWidth(), f4, p0c.h0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bcc.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        scc sccVar = this.W;
        y19 y19Var = sccVar.p0;
        if (y19Var != null) {
            this.U = true;
            ViewGroup.LayoutParams layoutParams = y19Var.getLayoutParams();
            int M = bm.M(51.0f);
            int i4 = sccVar.h1;
            layoutParams.height = M + i4;
            sccVar.p0.setPadding(0, 0, 0, i4);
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
