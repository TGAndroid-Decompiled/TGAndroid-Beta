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
public final class pic extends j5b {
    public boolean a0;
    public final Paint b0;
    public final gjc c0;

    public pic(gjc gjcVar, Context context) {
        super(context, null);
        this.c0 = gjcVar;
        setWillNotDraw(false);
        this.b0 = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int measuredWidth;
        int measuredHeight;
        gjc gjcVar = this.c0;
        jb5 jb5Var = gjcVar.n1;
        jb5 jb5Var2 = gjcVar.m1;
        ox3 ox3Var = gjcVar.l1;
        if (Build.VERSION.SDK_INT >= 31 && ox3Var != null) {
            gjcVar.G0();
            eq3 eq3Var = gjcVar.Q0;
            if (eq3Var != null) {
                measuredWidth = eq3Var.fragmentView.getMeasuredWidth();
            } else {
                measuredWidth = getMeasuredWidth();
            }
            eq3 eq3Var2 = gjcVar.Q0;
            if (eq3Var2 != null) {
                measuredHeight = eq3Var2.fragmentView.getMeasuredHeight();
            } else {
                measuredHeight = getMeasuredHeight();
            }
            if (jb5Var2 != null && !jb5Var2.r && jb5Var2.l(measuredWidth, measuredHeight)) {
                ox3Var.b(jb5Var2.j(measuredWidth, measuredHeight), -3);
                jb5Var2.k();
            }
            if (jb5Var != null && !jb5Var.r && jb5Var.l(measuredWidth, measuredHeight)) {
                ox3Var.b(jb5Var.j(measuredWidth, measuredHeight), -2);
                jb5Var.k();
            }
        }
        super.dispatchDraw(canvas);
        if (gjcVar.isInPreviewMode()) {
            int themedColor = gjcVar.getThemedColor(d7c.X5);
            Paint paint = this.b0;
            paint.setColor(themedColor);
            paint.setAlpha((int) (gjcVar.a0 * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), cn.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), d7c.h0);
        } else {
            canvas2 = canvas;
        }
        if (gjcVar.Q0 == null) {
            cn.P(canvas2, this, gjcVar.getThemedColor(d7c.X5), gjcVar.k1, 1.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        gjc gjcVar = this.c0;
        aVar = ((e) gjcVar).actionBar;
        if (view == aVar && !gjcVar.isInPreviewMode()) {
            aVar2 = ((e) gjcVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) gjcVar).actionBar;
            float height = aVar3.getHeight();
            n4d n4dVar = gjcVar.e1;
            if (n4dVar != null && n4dVar.getVisibility() != 8) {
                f = gjcVar.e1.getMeasuredHeight();
            } else {
                f = 0.0f;
            }
            int i = (int) (y + ((int) ((f * gjcVar.a0) + height)));
            ((ActionBarLayout) gjcVar.getParentLayout()).o(canvas, (int) ((1.0f - gjcVar.a0) * 255.0f), i);
            float f2 = gjcVar.a0;
            if (f2 > 0.0f) {
                if (f2 < 1.0f) {
                    int alpha = d7c.h0.getAlpha();
                    d7c.h0.setAlpha((int) (alpha * gjcVar.a0));
                    float f3 = i;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, d7c.h0);
                    d7c.h0.setAlpha(alpha);
                } else {
                    float f4 = i;
                    canvas.drawLine(0.0f, f4, getMeasuredWidth(), f4, d7c.h0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pic.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        gjc gjcVar = this.c0;
        s79 s79Var = gjcVar.s0;
        if (s79Var != null) {
            this.a0 = true;
            ViewGroup.LayoutParams layoutParams = s79Var.getLayoutParams();
            int M = cn.M(51.0f);
            int i4 = gjcVar.k1;
            layoutParams.height = M + i4;
            gjcVar.s0.setPadding(0, 0, 0, i4);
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
