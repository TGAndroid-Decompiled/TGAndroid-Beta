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
public final class u6c extends kua {
    public boolean T;
    public final Paint U;
    public final l7c V;

    public u6c(l7c l7cVar, Context context) {
        super(context, null);
        this.V = l7cVar;
        setWillNotDraw(false);
        this.U = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int measuredWidth;
        int measuredHeight;
        l7c l7cVar = this.V;
        q35 q35Var = l7cVar.k1;
        q35 q35Var2 = l7cVar.j1;
        at3 at3Var = l7cVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && at3Var != null) {
            l7cVar.y0();
            xl3 xl3Var = l7cVar.N0;
            if (xl3Var != null) {
                measuredWidth = xl3Var.fragmentView.getMeasuredWidth();
            } else {
                measuredWidth = getMeasuredWidth();
            }
            xl3 xl3Var2 = l7cVar.N0;
            if (xl3Var2 != null) {
                measuredHeight = xl3Var2.fragmentView.getMeasuredHeight();
            } else {
                measuredHeight = getMeasuredHeight();
            }
            if (q35Var2 != null && !q35Var2.r && q35Var2.j(measuredWidth, measuredHeight)) {
                at3Var.b(q35Var2.h(measuredWidth, measuredHeight), -3);
                q35Var2.i();
            }
            if (q35Var != null && !q35Var.r && q35Var.j(measuredWidth, measuredHeight)) {
                at3Var.b(q35Var.h(measuredWidth, measuredHeight), -2);
                q35Var.i();
            }
        }
        super.dispatchDraw(canvas);
        if (l7cVar.isInPreviewMode()) {
            int themedColor = l7cVar.getThemedColor(svb.d6);
            Paint paint = this.U;
            paint.setColor(themedColor);
            paint.setAlpha((int) (l7cVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), ul.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), svb.j0);
        } else {
            canvas2 = canvas;
        }
        if (l7cVar.N0 == null) {
            ul.P(canvas2, this, l7cVar.getThemedColor(svb.d6), l7cVar.h1, 1.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        l7c l7cVar = this.V;
        aVar = ((e) l7cVar).actionBar;
        if (view == aVar && !l7cVar.isInPreviewMode()) {
            aVar2 = ((e) l7cVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) l7cVar).actionBar;
            float height = aVar3.getHeight();
            sqc sqcVar = l7cVar.b1;
            if (sqcVar != null && sqcVar.getVisibility() != 8) {
                f = l7cVar.b1.getMeasuredHeight();
            } else {
                f = 0.0f;
            }
            int i = (int) (y + ((int) ((f * l7cVar.X) + height)));
            ((ActionBarLayout) l7cVar.getParentLayout()).n(canvas, (int) ((1.0f - l7cVar.X) * 255.0f), i);
            float f2 = l7cVar.X;
            if (f2 > 0.0f) {
                if (f2 < 1.0f) {
                    int alpha = svb.j0.getAlpha();
                    svb.j0.setAlpha((int) (alpha * l7cVar.X));
                    float f3 = i;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, svb.j0);
                    svb.j0.setAlpha(alpha);
                } else {
                    float f4 = i;
                    canvas.drawLine(0.0f, f4, getMeasuredWidth(), f4, svb.j0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u6c.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        l7c l7cVar = this.V;
        gy8 gy8Var = l7cVar.p0;
        if (gy8Var != null) {
            this.T = true;
            ViewGroup.LayoutParams layoutParams = gy8Var.getLayoutParams();
            int M = ul.M(51.0f);
            int i4 = l7cVar.h1;
            layoutParams.height = M + i4;
            l7cVar.p0.setPadding(0, 0, 0, i4);
            this.T = false;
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
        if (this.T) {
            return;
        }
        super.requestLayout();
    }
}
