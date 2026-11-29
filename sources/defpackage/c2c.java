package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class c2c extends rpa {
    public boolean m0;
    public final Paint n0;
    public final u2c o0;

    public c2c(u2c u2cVar, Context context) {
        super(context, null);
        this.o0 = u2cVar;
        setWillNotDraw(false);
        this.n0 = new Paint();
    }

    @Override
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
        if (Build.VERSION.SDK_INT >= 29 && rha.f()) {
            u2c u2cVar = this.o0;
            if (u2cVar.j1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                u2cVar.j1.e(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
                canvas.restore();
                int alpha = paint.getAlpha();
                paint.setAlpha(178);
                canvas.drawRect(rect, paint);
                paint.setAlpha(alpha);
                return;
            }
        }
        canvas.drawRect(rect, paint);
    }

    @Override
    public final void J(Canvas canvas, ArrayList arrayList) {
        int i = 0;
        while (true) {
            u2c u2cVar = this.o0;
            if (i < u2cVar.O.getChildCount()) {
                View childAt = u2cVar.O.getChildAt(i);
                if (childAt.getY() < hm.L(100.0f) && childAt.getVisibility() == 0) {
                    int save = canvas.save();
                    canvas.translate(childAt.getX() + u2cVar.O.getX(), childAt.getY() + u2cVar.O.getY() + getY());
                    if (arrayList != null && (childAt instanceof opa)) {
                        arrayList.add((opa) childAt);
                    }
                    childAt.draw(canvas);
                    canvas.restoreToCount(save);
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int measuredWidth;
        int measuredHeight;
        u2c u2cVar = this.o0;
        k15 k15Var = u2cVar.k1;
        k15 k15Var2 = u2cVar.j1;
        as3 as3Var = u2cVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && as3Var != null) {
            u2cVar.y0();
            bl3 bl3Var = u2cVar.N0;
            if (bl3Var != null) {
                measuredWidth = bl3Var.fragmentView.getMeasuredWidth();
            } else {
                measuredWidth = getMeasuredWidth();
            }
            bl3 bl3Var2 = u2cVar.N0;
            if (bl3Var2 != null) {
                measuredHeight = bl3Var2.fragmentView.getMeasuredHeight();
            } else {
                measuredHeight = getMeasuredHeight();
            }
            if (k15Var2 != null && !k15Var2.r && k15Var2.k(measuredWidth, measuredHeight)) {
                as3Var.b(k15Var2.i(measuredWidth, measuredHeight), -3);
                k15Var2.j();
            }
            if (k15Var != null && !k15Var.r && k15Var.k(measuredWidth, measuredHeight)) {
                as3Var.b(k15Var.i(measuredWidth, measuredHeight), -2);
                k15Var.j();
            }
        }
        super.dispatchDraw(canvas);
        if (u2cVar.isInPreviewMode()) {
            int themedColor = u2cVar.getThemedColor(brb.d6);
            Paint paint = this.n0;
            paint.setColor(themedColor);
            paint.setAlpha((int) (u2cVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), hm.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), brb.j0);
        } else {
            canvas2 = canvas;
        }
        if (u2cVar.N0 == null) {
            hm.O(canvas2, this, u2cVar.getThemedColor(brb.d6), u2cVar.h1, 1.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        u2c u2cVar = this.o0;
        aVar = ((e) u2cVar).actionBar;
        if (view == aVar && !u2cVar.isInPreviewMode()) {
            aVar2 = ((e) u2cVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) u2cVar).actionBar;
            float height = aVar3.getHeight();
            wlc wlcVar = u2cVar.b1;
            if (wlcVar != null && wlcVar.getVisibility() != 8) {
                f = u2cVar.b1.getMeasuredHeight();
            } else {
                f = 0.0f;
            }
            int i = (int) (y + ((int) ((f * u2cVar.X) + height)));
            ((ActionBarLayout) u2cVar.getParentLayout()).n(canvas, (int) ((1.0f - u2cVar.X) * 255.0f), i);
            float f2 = u2cVar.X;
            if (f2 > 0.0f) {
                if (f2 < 1.0f) {
                    int alpha = brb.j0.getAlpha();
                    brb.j0.setAlpha((int) (alpha * u2cVar.X));
                    float f3 = i;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, brb.j0);
                    brb.j0.setAlpha(alpha);
                } else {
                    float f4 = i;
                    canvas.drawLine(0.0f, f4, getMeasuredWidth(), f4, brb.j0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c2c.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        u2c u2cVar = this.o0;
        xt8 xt8Var = u2cVar.p0;
        if (xt8Var != null) {
            this.m0 = true;
            ViewGroup.LayoutParams layoutParams = xt8Var.getLayoutParams();
            int L = hm.L(51.0f);
            int i4 = u2cVar.h1;
            layoutParams.height = L + i4;
            u2cVar.p0.setPadding(0, 0, 0, i4);
            this.m0 = false;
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
        if (this.m0) {
            return;
        }
        super.requestLayout();
    }
}
