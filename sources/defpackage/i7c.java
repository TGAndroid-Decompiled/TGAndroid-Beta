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
public final class i7c extends bva {
    public boolean T;
    public final Paint U;
    public final z7c V;

    public i7c(z7c z7cVar, Context context) {
        super(context, null);
        this.V = z7cVar;
        setWillNotDraw(false);
        this.U = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int measuredWidth;
        int measuredHeight;
        z7c z7cVar = this.V;
        v45 v45Var = z7cVar.k1;
        v45 v45Var2 = z7cVar.j1;
        ct3 ct3Var = z7cVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && ct3Var != null) {
            z7cVar.z0();
            am3 am3Var = z7cVar.N0;
            if (am3Var != null) {
                measuredWidth = am3Var.fragmentView.getMeasuredWidth();
            } else {
                measuredWidth = getMeasuredWidth();
            }
            am3 am3Var2 = z7cVar.N0;
            if (am3Var2 != null) {
                measuredHeight = am3Var2.fragmentView.getMeasuredHeight();
            } else {
                measuredHeight = getMeasuredHeight();
            }
            if (v45Var2 != null && !v45Var2.r && v45Var2.j(measuredWidth, measuredHeight)) {
                ct3Var.b(v45Var2.h(measuredWidth, measuredHeight), -3);
                v45Var2.i();
            }
            if (v45Var != null && !v45Var.r && v45Var.j(measuredWidth, measuredHeight)) {
                ct3Var.b(v45Var.h(measuredWidth, measuredHeight), -2);
                v45Var.i();
            }
        }
        super.dispatchDraw(canvas);
        if (z7cVar.isInPreviewMode()) {
            int themedColor = z7cVar.getThemedColor(jwb.d6);
            Paint paint = this.U;
            paint.setColor(themedColor);
            paint.setAlpha((int) (z7cVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), am.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), jwb.j0);
        } else {
            canvas2 = canvas;
        }
        if (z7cVar.N0 == null) {
            am.P(canvas2, this, z7cVar.getThemedColor(jwb.d6), z7cVar.h1, 1.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        z7c z7cVar = this.V;
        aVar = ((e) z7cVar).actionBar;
        if (view == aVar && !z7cVar.isInPreviewMode()) {
            aVar2 = ((e) z7cVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) z7cVar).actionBar;
            float height = aVar3.getHeight();
            brc brcVar = z7cVar.b1;
            if (brcVar != null && brcVar.getVisibility() != 8) {
                f = z7cVar.b1.getMeasuredHeight();
            } else {
                f = 0.0f;
            }
            int i = (int) (y + ((int) ((f * z7cVar.X) + height)));
            ((ActionBarLayout) z7cVar.getParentLayout()).n(canvas, (int) ((1.0f - z7cVar.X) * 255.0f), i);
            float f2 = z7cVar.X;
            if (f2 > 0.0f) {
                if (f2 < 1.0f) {
                    int alpha = jwb.j0.getAlpha();
                    jwb.j0.setAlpha((int) (alpha * z7cVar.X));
                    float f3 = i;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, jwb.j0);
                    jwb.j0.setAlpha(alpha);
                } else {
                    float f4 = i;
                    canvas.drawLine(0.0f, f4, getMeasuredWidth(), f4, jwb.j0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i7c.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        z7c z7cVar = this.V;
        dz8 dz8Var = z7cVar.p0;
        if (dz8Var != null) {
            this.T = true;
            ViewGroup.LayoutParams layoutParams = dz8Var.getLayoutParams();
            int M = am.M(51.0f);
            int i4 = z7cVar.h1;
            layoutParams.height = M + i4;
            z7cVar.p0.setPadding(0, 0, 0, i4);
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
