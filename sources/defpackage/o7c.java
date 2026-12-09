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
public final class o7c extends hva {
    public boolean T;
    public final Paint U;
    public final f8c V;

    public o7c(f8c f8cVar, Context context) {
        super(context, null);
        this.V = f8cVar;
        setWillNotDraw(false);
        this.U = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int measuredWidth;
        int measuredHeight;
        f8c f8cVar = this.V;
        v45 v45Var = f8cVar.k1;
        v45 v45Var2 = f8cVar.j1;
        et3 et3Var = f8cVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && et3Var != null) {
            f8cVar.y0();
            bm3 bm3Var = f8cVar.N0;
            if (bm3Var != null) {
                measuredWidth = bm3Var.fragmentView.getMeasuredWidth();
            } else {
                measuredWidth = getMeasuredWidth();
            }
            bm3 bm3Var2 = f8cVar.N0;
            if (bm3Var2 != null) {
                measuredHeight = bm3Var2.fragmentView.getMeasuredHeight();
            } else {
                measuredHeight = getMeasuredHeight();
            }
            if (v45Var2 != null && !v45Var2.r && v45Var2.j(measuredWidth, measuredHeight)) {
                et3Var.b(v45Var2.h(measuredWidth, measuredHeight), -3);
                v45Var2.i();
            }
            if (v45Var != null && !v45Var.r && v45Var.j(measuredWidth, measuredHeight)) {
                et3Var.b(v45Var.h(measuredWidth, measuredHeight), -2);
                v45Var.i();
            }
        }
        super.dispatchDraw(canvas);
        if (f8cVar.isInPreviewMode()) {
            int themedColor = f8cVar.getThemedColor(nwb.d6);
            Paint paint = this.U;
            paint.setColor(themedColor);
            paint.setAlpha((int) (f8cVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), bm.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), nwb.j0);
        } else {
            canvas2 = canvas;
        }
        if (f8cVar.N0 == null) {
            bm.P(canvas2, this, f8cVar.getThemedColor(nwb.d6), f8cVar.h1, 1.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        f8c f8cVar = this.V;
        aVar = ((e) f8cVar).actionBar;
        if (view == aVar && !f8cVar.isInPreviewMode()) {
            aVar2 = ((e) f8cVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) f8cVar).actionBar;
            float height = aVar3.getHeight();
            lrc lrcVar = f8cVar.b1;
            if (lrcVar != null && lrcVar.getVisibility() != 8) {
                f = f8cVar.b1.getMeasuredHeight();
            } else {
                f = 0.0f;
            }
            int i = (int) (y + ((int) ((f * f8cVar.X) + height)));
            ((ActionBarLayout) f8cVar.getParentLayout()).n(canvas, (int) ((1.0f - f8cVar.X) * 255.0f), i);
            float f2 = f8cVar.X;
            if (f2 > 0.0f) {
                if (f2 < 1.0f) {
                    int alpha = nwb.j0.getAlpha();
                    nwb.j0.setAlpha((int) (alpha * f8cVar.X));
                    float f3 = i;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, nwb.j0);
                    nwb.j0.setAlpha(alpha);
                } else {
                    float f4 = i;
                    canvas.drawLine(0.0f, f4, getMeasuredWidth(), f4, nwb.j0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o7c.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        f8c f8cVar = this.V;
        mz8 mz8Var = f8cVar.p0;
        if (mz8Var != null) {
            this.T = true;
            ViewGroup.LayoutParams layoutParams = mz8Var.getLayoutParams();
            int M = bm.M(51.0f);
            int i4 = f8cVar.h1;
            layoutParams.height = M + i4;
            f8cVar.p0.setPadding(0, 0, 0, i4);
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
