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
public final class gxe extends uwa {
    public boolean a0;
    public final Paint b0;
    public final xxe c0;

    public gxe(xxe xxeVar, Context context) {
        super(context, null);
        this.c0 = xxeVar;
        setWillNotDraw(false);
        this.b0 = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int measuredWidth;
        int measuredHeight;
        xxe xxeVar = this.c0;
        e75 e75Var = xxeVar.n1;
        e75 e75Var2 = xxeVar.m1;
        ju3 ju3Var = xxeVar.l1;
        if (Build.VERSION.SDK_INT >= 31 && ju3Var != null) {
            xxeVar.G0();
            an3 an3Var = xxeVar.Q0;
            if (an3Var != null) {
                measuredWidth = an3Var.fragmentView.getMeasuredWidth();
            } else {
                measuredWidth = getMeasuredWidth();
            }
            an3 an3Var2 = xxeVar.Q0;
            if (an3Var2 != null) {
                measuredHeight = an3Var2.fragmentView.getMeasuredHeight();
            } else {
                measuredHeight = getMeasuredHeight();
            }
            if (e75Var2 != null && !e75Var2.r && e75Var2.k(measuredWidth, measuredHeight)) {
                ju3Var.b(e75Var2.i(measuredWidth, measuredHeight), -3);
                e75Var2.j();
            }
            if (e75Var != null && !e75Var.r && e75Var.k(measuredWidth, measuredHeight)) {
                ju3Var.b(e75Var.i(measuredWidth, measuredHeight), -2);
                e75Var.j();
            }
        }
        super.dispatchDraw(canvas);
        if (xxeVar.isInPreviewMode()) {
            int themedColor = xxeVar.getThemedColor(yle.X5);
            Paint paint = this.b0;
            paint.setColor(themedColor);
            paint.setAlpha((int) (xxeVar.a0 * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), nm.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), yle.h0);
        } else {
            canvas2 = canvas;
        }
        if (xxeVar.Q0 == null) {
            nm.P(canvas2, this, xxeVar.getThemedColor(yle.X5), xxeVar.k1, 1.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        xxe xxeVar = this.c0;
        aVar = ((e) xxeVar).actionBar;
        if (view == aVar && !xxeVar.isInPreviewMode()) {
            aVar2 = ((e) xxeVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) xxeVar).actionBar;
            float height = aVar3.getHeight();
            pjf pjfVar = xxeVar.e1;
            if (pjfVar != null && pjfVar.getVisibility() != 8) {
                f = xxeVar.e1.getMeasuredHeight();
            } else {
                f = 0.0f;
            }
            int i = (int) (y + ((int) ((f * xxeVar.a0) + height)));
            ((ActionBarLayout) xxeVar.getParentLayout()).o(canvas, (int) ((1.0f - xxeVar.a0) * 255.0f), i);
            float f2 = xxeVar.a0;
            if (f2 > 0.0f) {
                if (f2 < 1.0f) {
                    int alpha = yle.h0.getAlpha();
                    yle.h0.setAlpha((int) (alpha * xxeVar.a0));
                    float f3 = i;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, yle.h0);
                    yle.h0.setAlpha(alpha);
                } else {
                    float f4 = i;
                    canvas.drawLine(0.0f, f4, getMeasuredWidth(), f4, yle.h0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gxe.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        xxe xxeVar = this.c0;
        sn8 sn8Var = xxeVar.s0;
        if (sn8Var != null) {
            this.a0 = true;
            ViewGroup.LayoutParams layoutParams = sn8Var.getLayoutParams();
            int M = nm.M(51.0f);
            int i4 = xxeVar.k1;
            layoutParams.height = M + i4;
            xxeVar.s0.setPadding(0, 0, 0, i4);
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
