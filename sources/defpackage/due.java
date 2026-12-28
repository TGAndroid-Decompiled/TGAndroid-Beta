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
public final class due extends zua {
    public boolean a0;
    public final Paint b0;
    public final uue c0;

    public due(uue uueVar, Context context) {
        super(context, null);
        this.c0 = uueVar;
        setWillNotDraw(false);
        this.b0 = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int measuredWidth;
        int measuredHeight;
        uue uueVar = this.c0;
        d75 d75Var = uueVar.n1;
        d75 d75Var2 = uueVar.m1;
        iu3 iu3Var = uueVar.l1;
        if (Build.VERSION.SDK_INT >= 31 && iu3Var != null) {
            uueVar.G0();
            zm3 zm3Var = uueVar.Q0;
            if (zm3Var != null) {
                measuredWidth = zm3Var.fragmentView.getMeasuredWidth();
            } else {
                measuredWidth = getMeasuredWidth();
            }
            zm3 zm3Var2 = uueVar.Q0;
            if (zm3Var2 != null) {
                measuredHeight = zm3Var2.fragmentView.getMeasuredHeight();
            } else {
                measuredHeight = getMeasuredHeight();
            }
            if (d75Var2 != null && !d75Var2.r && d75Var2.k(measuredWidth, measuredHeight)) {
                iu3Var.b(d75Var2.i(measuredWidth, measuredHeight), -3);
                d75Var2.j();
            }
            if (d75Var != null && !d75Var.r && d75Var.k(measuredWidth, measuredHeight)) {
                iu3Var.b(d75Var.i(measuredWidth, measuredHeight), -2);
                d75Var.j();
            }
        }
        super.dispatchDraw(canvas);
        if (uueVar.isInPreviewMode()) {
            int themedColor = uueVar.getThemedColor(aje.X5);
            Paint paint = this.b0;
            paint.setColor(themedColor);
            paint.setAlpha((int) (uueVar.a0 * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), nm.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), aje.h0);
        } else {
            canvas2 = canvas;
        }
        if (uueVar.Q0 == null) {
            nm.P(canvas2, this, uueVar.getThemedColor(aje.X5), uueVar.k1, 1.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        uue uueVar = this.c0;
        aVar = ((e) uueVar).actionBar;
        if (view == aVar && !uueVar.isInPreviewMode()) {
            aVar2 = ((e) uueVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) uueVar).actionBar;
            float height = aVar3.getHeight();
            sff sffVar = uueVar.e1;
            if (sffVar != null && sffVar.getVisibility() != 8) {
                f = uueVar.e1.getMeasuredHeight();
            } else {
                f = 0.0f;
            }
            int i = (int) (y + ((int) ((f * uueVar.a0) + height)));
            ((ActionBarLayout) uueVar.getParentLayout()).o(canvas, (int) ((1.0f - uueVar.a0) * 255.0f), i);
            float f2 = uueVar.a0;
            if (f2 > 0.0f) {
                if (f2 < 1.0f) {
                    int alpha = aje.h0.getAlpha();
                    aje.h0.setAlpha((int) (alpha * uueVar.a0));
                    float f3 = i;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, aje.h0);
                    aje.h0.setAlpha(alpha);
                } else {
                    float f4 = i;
                    canvas.drawLine(0.0f, f4, getMeasuredWidth(), f4, aje.h0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.due.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        uue uueVar = this.c0;
        am8 am8Var = uueVar.s0;
        if (am8Var != null) {
            this.a0 = true;
            ViewGroup.LayoutParams layoutParams = am8Var.getLayoutParams();
            int M = nm.M(51.0f);
            int i4 = uueVar.k1;
            layoutParams.height = M + i4;
            uueVar.s0.setPadding(0, 0, 0, i4);
            this.a0 = false;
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
        if (this.a0) {
            return;
        }
        super.requestLayout();
    }
}
