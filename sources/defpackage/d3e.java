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
public final class d3e extends b6b {
    public boolean a0;
    public final Paint b0;
    public final u3e c0;

    public d3e(u3e u3eVar, Context context) {
        super(context, null);
        this.c0 = u3eVar;
        setWillNotDraw(false);
        this.b0 = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int measuredWidth;
        int measuredHeight;
        u3e u3eVar = this.c0;
        fb5 fb5Var = u3eVar.n1;
        fb5 fb5Var2 = u3eVar.m1;
        kx3 kx3Var = u3eVar.l1;
        if (Build.VERSION.SDK_INT >= 31 && kx3Var != null) {
            u3eVar.G0();
            zp3 zp3Var = u3eVar.Q0;
            if (zp3Var != null) {
                measuredWidth = zp3Var.fragmentView.getMeasuredWidth();
            } else {
                measuredWidth = getMeasuredWidth();
            }
            zp3 zp3Var2 = u3eVar.Q0;
            if (zp3Var2 != null) {
                measuredHeight = zp3Var2.fragmentView.getMeasuredHeight();
            } else {
                measuredHeight = getMeasuredHeight();
            }
            if (fb5Var2 != null && !fb5Var2.r && fb5Var2.l(measuredWidth, measuredHeight)) {
                kx3Var.b(fb5Var2.j(measuredWidth, measuredHeight), -3);
                fb5Var2.k();
            }
            if (fb5Var != null && !fb5Var.r && fb5Var.l(measuredWidth, measuredHeight)) {
                kx3Var.b(fb5Var.j(measuredWidth, measuredHeight), -2);
                fb5Var.k();
            }
        }
        super.dispatchDraw(canvas);
        if (u3eVar.isInPreviewMode()) {
            int themedColor = u3eVar.getThemedColor(ord.X5);
            Paint paint = this.b0;
            paint.setColor(themedColor);
            paint.setAlpha((int) (u3eVar.a0 * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), an.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), ord.h0);
        } else {
            canvas2 = canvas;
        }
        if (u3eVar.Q0 == null) {
            an.P(canvas2, this, u3eVar.getThemedColor(ord.X5), u3eVar.k1, 1.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        u3e u3eVar = this.c0;
        aVar = ((e) u3eVar).actionBar;
        if (view == aVar && !u3eVar.isInPreviewMode()) {
            aVar2 = ((e) u3eVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) u3eVar).actionBar;
            float height = aVar3.getHeight();
            epe epeVar = u3eVar.e1;
            if (epeVar != null && epeVar.getVisibility() != 8) {
                f = u3eVar.e1.getMeasuredHeight();
            } else {
                f = 0.0f;
            }
            int i = (int) (y + ((int) ((f * u3eVar.a0) + height)));
            ((ActionBarLayout) u3eVar.getParentLayout()).o(canvas, (int) ((1.0f - u3eVar.a0) * 255.0f), i);
            float f2 = u3eVar.a0;
            if (f2 > 0.0f) {
                if (f2 < 1.0f) {
                    int alpha = ord.h0.getAlpha();
                    ord.h0.setAlpha((int) (alpha * u3eVar.a0));
                    float f3 = i;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, ord.h0);
                    ord.h0.setAlpha(alpha);
                } else {
                    float f4 = i;
                    canvas.drawLine(0.0f, f4, getMeasuredWidth(), f4, ord.h0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d3e.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        u3e u3eVar = this.c0;
        k79 k79Var = u3eVar.s0;
        if (k79Var != null) {
            this.a0 = true;
            ViewGroup.LayoutParams layoutParams = k79Var.getLayoutParams();
            int M = an.M(51.0f);
            int i4 = u3eVar.k1;
            layoutParams.height = M + i4;
            u3eVar.s0.setPadding(0, 0, 0, i4);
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
