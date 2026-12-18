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
public final class uhc extends l4b {
    public boolean a0;
    public final Paint b0;
    public final lic c0;

    public uhc(lic licVar, Context context) {
        super(context, null);
        this.c0 = licVar;
        setWillNotDraw(false);
        this.b0 = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int measuredWidth;
        int measuredHeight;
        lic licVar = this.c0;
        ca5 ca5Var = licVar.n1;
        ca5 ca5Var2 = licVar.m1;
        jw3 jw3Var = licVar.l1;
        if (Build.VERSION.SDK_INT >= 31 && jw3Var != null) {
            licVar.G0();
            bp3 bp3Var = licVar.Q0;
            if (bp3Var != null) {
                measuredWidth = bp3Var.fragmentView.getMeasuredWidth();
            } else {
                measuredWidth = getMeasuredWidth();
            }
            bp3 bp3Var2 = licVar.Q0;
            if (bp3Var2 != null) {
                measuredHeight = bp3Var2.fragmentView.getMeasuredHeight();
            } else {
                measuredHeight = getMeasuredHeight();
            }
            if (ca5Var2 != null && !ca5Var2.r && ca5Var2.j(measuredWidth, measuredHeight)) {
                jw3Var.b(ca5Var2.h(measuredWidth, measuredHeight), -3);
                ca5Var2.i();
            }
            if (ca5Var != null && !ca5Var.r && ca5Var.j(measuredWidth, measuredHeight)) {
                jw3Var.b(ca5Var.h(measuredWidth, measuredHeight), -2);
                ca5Var.i();
            }
        }
        super.dispatchDraw(canvas);
        if (licVar.isInPreviewMode()) {
            int themedColor = licVar.getThemedColor(j6c.X5);
            Paint paint = this.b0;
            paint.setColor(themedColor);
            paint.setAlpha((int) (licVar.a0 * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), cm.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), j6c.h0);
        } else {
            canvas2 = canvas;
        }
        if (licVar.Q0 == null) {
            cm.P(canvas2, this, licVar.getThemedColor(j6c.X5), licVar.k1, 1.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        lic licVar = this.c0;
        aVar = ((e) licVar).actionBar;
        if (view == aVar && !licVar.isInPreviewMode()) {
            aVar2 = ((e) licVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) licVar).actionBar;
            float height = aVar3.getHeight();
            o3d o3dVar = licVar.e1;
            if (o3dVar != null && o3dVar.getVisibility() != 8) {
                f = licVar.e1.getMeasuredHeight();
            } else {
                f = 0.0f;
            }
            int i = (int) (y + ((int) ((f * licVar.a0) + height)));
            ((ActionBarLayout) licVar.getParentLayout()).n(canvas, (int) ((1.0f - licVar.a0) * 255.0f), i);
            float f2 = licVar.a0;
            if (f2 > 0.0f) {
                if (f2 < 1.0f) {
                    int alpha = j6c.h0.getAlpha();
                    j6c.h0.setAlpha((int) (alpha * licVar.a0));
                    float f3 = i;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, j6c.h0);
                    j6c.h0.setAlpha(alpha);
                } else {
                    float f4 = i;
                    canvas.drawLine(0.0f, f4, getMeasuredWidth(), f4, j6c.h0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uhc.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        lic licVar = this.c0;
        d79 d79Var = licVar.s0;
        if (d79Var != null) {
            this.a0 = true;
            ViewGroup.LayoutParams layoutParams = d79Var.getLayoutParams();
            int M = cm.M(51.0f);
            int i4 = licVar.k1;
            layoutParams.height = M + i4;
            licVar.s0.setPadding(0, 0, 0, i4);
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
