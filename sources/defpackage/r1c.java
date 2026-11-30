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
public final class r1c extends jpa {
    public boolean g0;
    public final Paint h0;
    public final k2c i0;

    public r1c(k2c k2cVar, Context context) {
        super(context, null);
        this.i0 = k2cVar;
        setWillNotDraw(false);
        this.h0 = new Paint();
    }

    @Override
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
        if (Build.VERSION.SDK_INT >= 29 && kha.f()) {
            k2c k2cVar = this.i0;
            if (k2cVar.j1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                k2cVar.j1.e(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
            k2c k2cVar = this.i0;
            if (i < k2cVar.O.getChildCount()) {
                View childAt = k2cVar.O.getChildAt(i);
                if (childAt.getY() < gl.M(100.0f) && childAt.getVisibility() == 0) {
                    int save = canvas.save();
                    canvas.translate(childAt.getX() + k2cVar.O.getX(), childAt.getY() + k2cVar.O.getY() + getY());
                    if (arrayList != null && (childAt instanceof gpa)) {
                        arrayList.add((gpa) childAt);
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
        k2c k2cVar = this.i0;
        o05 o05Var = k2cVar.k1;
        o05 o05Var2 = k2cVar.j1;
        dr3 dr3Var = k2cVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && dr3Var != null) {
            k2cVar.x0();
            dk3 dk3Var = k2cVar.N0;
            if (dk3Var != null) {
                measuredWidth = dk3Var.fragmentView.getMeasuredWidth();
            } else {
                measuredWidth = getMeasuredWidth();
            }
            dk3 dk3Var2 = k2cVar.N0;
            if (dk3Var2 != null) {
                measuredHeight = dk3Var2.fragmentView.getMeasuredHeight();
            } else {
                measuredHeight = getMeasuredHeight();
            }
            if (o05Var2 != null && !o05Var2.r && o05Var2.k(measuredWidth, measuredHeight)) {
                dr3Var.b(o05Var2.i(measuredWidth, measuredHeight), -3);
                o05Var2.j();
            }
            if (o05Var != null && !o05Var.r && o05Var.k(measuredWidth, measuredHeight)) {
                dr3Var.b(o05Var.i(measuredWidth, measuredHeight), -2);
                o05Var.j();
            }
        }
        super.dispatchDraw(canvas);
        if (k2cVar.isInPreviewMode()) {
            int themedColor = k2cVar.getThemedColor(pqb.d6);
            Paint paint = this.h0;
            paint.setColor(themedColor);
            paint.setAlpha((int) (k2cVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), gl.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), pqb.j0);
        } else {
            canvas2 = canvas;
        }
        if (k2cVar.N0 == null) {
            gl.P(canvas2, this, k2cVar.getThemedColor(pqb.d6), k2cVar.h1, 1.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        k2c k2cVar = this.i0;
        aVar = ((e) k2cVar).actionBar;
        if (view == aVar && !k2cVar.isInPreviewMode()) {
            aVar2 = ((e) k2cVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) k2cVar).actionBar;
            float height = aVar3.getHeight();
            llc llcVar = k2cVar.b1;
            if (llcVar != null && llcVar.getVisibility() != 8) {
                f = k2cVar.b1.getMeasuredHeight();
            } else {
                f = 0.0f;
            }
            int i = (int) (y + ((int) ((f * k2cVar.X) + height)));
            ((ActionBarLayout) k2cVar.getParentLayout()).n(canvas, (int) ((1.0f - k2cVar.X) * 255.0f), i);
            float f2 = k2cVar.X;
            if (f2 > 0.0f) {
                if (f2 < 1.0f) {
                    int alpha = pqb.j0.getAlpha();
                    pqb.j0.setAlpha((int) (alpha * k2cVar.X));
                    float f3 = i;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, pqb.j0);
                    pqb.j0.setAlpha(alpha);
                } else {
                    float f4 = i;
                    canvas.drawLine(0.0f, f4, getMeasuredWidth(), f4, pqb.j0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r1c.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        k2c k2cVar = this.i0;
        ot8 ot8Var = k2cVar.p0;
        if (ot8Var != null) {
            this.g0 = true;
            ViewGroup.LayoutParams layoutParams = ot8Var.getLayoutParams();
            int M = gl.M(51.0f);
            int i4 = k2cVar.h1;
            layoutParams.height = M + i4;
            k2cVar.p0.setPadding(0, 0, 0, i4);
            this.g0 = false;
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
        if (this.g0) {
            return;
        }
        super.requestLayout();
    }
}
