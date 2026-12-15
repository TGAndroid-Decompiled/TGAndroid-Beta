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
public final class b9c extends jwa {
    public boolean U;
    public final Paint V;
    public final s9c W;

    public b9c(s9c s9cVar, Context context) {
        super(context, null);
        this.W = s9cVar;
        setWillNotDraw(false);
        this.V = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int measuredWidth;
        int measuredHeight;
        s9c s9cVar = this.W;
        k55 k55Var = s9cVar.k1;
        k55 k55Var2 = s9cVar.j1;
        qt3 qt3Var = s9cVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && qt3Var != null) {
            s9cVar.z0();
            nm3 nm3Var = s9cVar.N0;
            if (nm3Var != null) {
                measuredWidth = nm3Var.fragmentView.getMeasuredWidth();
            } else {
                measuredWidth = getMeasuredWidth();
            }
            nm3 nm3Var2 = s9cVar.N0;
            if (nm3Var2 != null) {
                measuredHeight = nm3Var2.fragmentView.getMeasuredHeight();
            } else {
                measuredHeight = getMeasuredHeight();
            }
            if (k55Var2 != null && !k55Var2.r && k55Var2.j(measuredWidth, measuredHeight)) {
                qt3Var.b(k55Var2.h(measuredWidth, measuredHeight), -3);
                k55Var2.i();
            }
            if (k55Var != null && !k55Var.r && k55Var.j(measuredWidth, measuredHeight)) {
                qt3Var.b(k55Var.h(measuredWidth, measuredHeight), -2);
                k55Var.i();
            }
        }
        super.dispatchDraw(canvas);
        if (s9cVar.isInPreviewMode()) {
            int themedColor = s9cVar.getThemedColor(vxb.X5);
            Paint paint = this.V;
            paint.setColor(themedColor);
            paint.setAlpha((int) (s9cVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), bm.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), vxb.h0);
        } else {
            canvas2 = canvas;
        }
        if (s9cVar.N0 == null) {
            bm.P(canvas2, this, s9cVar.getThemedColor(vxb.X5), s9cVar.h1, 1.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        s9c s9cVar = this.W;
        aVar = ((e) s9cVar).actionBar;
        if (view == aVar && !s9cVar.isInPreviewMode()) {
            aVar2 = ((e) s9cVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) s9cVar).actionBar;
            float height = aVar3.getHeight();
            usc uscVar = s9cVar.b1;
            if (uscVar != null && uscVar.getVisibility() != 8) {
                f = s9cVar.b1.getMeasuredHeight();
            } else {
                f = 0.0f;
            }
            int i = (int) (y + ((int) ((f * s9cVar.X) + height)));
            ((ActionBarLayout) s9cVar.getParentLayout()).n(canvas, (int) ((1.0f - s9cVar.X) * 255.0f), i);
            float f2 = s9cVar.X;
            if (f2 > 0.0f) {
                if (f2 < 1.0f) {
                    int alpha = vxb.h0.getAlpha();
                    vxb.h0.setAlpha((int) (alpha * s9cVar.X));
                    float f3 = i;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, vxb.h0);
                    vxb.h0.setAlpha(alpha);
                } else {
                    float f4 = i;
                    canvas.drawLine(0.0f, f4, getMeasuredWidth(), f4, vxb.h0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b9c.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        s9c s9cVar = this.W;
        e09 e09Var = s9cVar.p0;
        if (e09Var != null) {
            this.U = true;
            ViewGroup.LayoutParams layoutParams = e09Var.getLayoutParams();
            int M = bm.M(51.0f);
            int i4 = s9cVar.h1;
            layoutParams.height = M + i4;
            s9cVar.p0.setPadding(0, 0, 0, i4);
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
