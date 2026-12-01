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
public final class e4c extends vra {
    public boolean m0;
    public final Paint n0;
    public final w4c o0;

    public e4c(w4c w4cVar, Context context) {
        super(context, null);
        this.o0 = w4cVar;
        setWillNotDraw(false);
        this.n0 = new Paint();
    }

    @Override
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
        if (Build.VERSION.SDK_INT >= 29 && vja.f()) {
            w4c w4cVar = this.o0;
            if (w4cVar.j1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                w4cVar.j1.e(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
            w4c w4cVar = this.o0;
            if (i < w4cVar.O.getChildCount()) {
                View childAt = w4cVar.O.getChildAt(i);
                if (childAt.getY() < gl.M(100.0f) && childAt.getVisibility() == 0) {
                    int save = canvas.save();
                    canvas.translate(childAt.getX() + w4cVar.O.getX(), childAt.getY() + w4cVar.O.getY() + getY());
                    if (arrayList != null && (childAt instanceof sra)) {
                        arrayList.add((sra) childAt);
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
        w4c w4cVar = this.o0;
        h25 h25Var = w4cVar.k1;
        h25 h25Var2 = w4cVar.j1;
        bs3 bs3Var = w4cVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && bs3Var != null) {
            w4cVar.x0();
            yk3 yk3Var = w4cVar.N0;
            if (yk3Var != null) {
                measuredWidth = yk3Var.fragmentView.getMeasuredWidth();
            } else {
                measuredWidth = getMeasuredWidth();
            }
            yk3 yk3Var2 = w4cVar.N0;
            if (yk3Var2 != null) {
                measuredHeight = yk3Var2.fragmentView.getMeasuredHeight();
            } else {
                measuredHeight = getMeasuredHeight();
            }
            if (h25Var2 != null && !h25Var2.r && h25Var2.k(measuredWidth, measuredHeight)) {
                bs3Var.b(h25Var2.i(measuredWidth, measuredHeight), -3);
                h25Var2.j();
            }
            if (h25Var != null && !h25Var.r && h25Var.k(measuredWidth, measuredHeight)) {
                bs3Var.b(h25Var.i(measuredWidth, measuredHeight), -2);
                h25Var.j();
            }
        }
        super.dispatchDraw(canvas);
        if (w4cVar.isInPreviewMode()) {
            int themedColor = w4cVar.getThemedColor(ctb.d6);
            Paint paint = this.n0;
            paint.setColor(themedColor);
            paint.setAlpha((int) (w4cVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), gl.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), ctb.j0);
        } else {
            canvas2 = canvas;
        }
        if (w4cVar.N0 == null) {
            gl.P(canvas2, this, w4cVar.getThemedColor(ctb.d6), w4cVar.h1, 1.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        w4c w4cVar = this.o0;
        aVar = ((e) w4cVar).actionBar;
        if (view == aVar && !w4cVar.isInPreviewMode()) {
            aVar2 = ((e) w4cVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) w4cVar).actionBar;
            float height = aVar3.getHeight();
            wnc wncVar = w4cVar.b1;
            if (wncVar != null && wncVar.getVisibility() != 8) {
                f = w4cVar.b1.getMeasuredHeight();
            } else {
                f = 0.0f;
            }
            int i = (int) (y + ((int) ((f * w4cVar.X) + height)));
            ((ActionBarLayout) w4cVar.getParentLayout()).n(canvas, (int) ((1.0f - w4cVar.X) * 255.0f), i);
            float f2 = w4cVar.X;
            if (f2 > 0.0f) {
                if (f2 < 1.0f) {
                    int alpha = ctb.j0.getAlpha();
                    ctb.j0.setAlpha((int) (alpha * w4cVar.X));
                    float f3 = i;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, ctb.j0);
                    ctb.j0.setAlpha(alpha);
                } else {
                    float f4 = i;
                    canvas.drawLine(0.0f, f4, getMeasuredWidth(), f4, ctb.j0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e4c.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        w4c w4cVar = this.o0;
        aw8 aw8Var = w4cVar.p0;
        if (aw8Var != null) {
            this.m0 = true;
            ViewGroup.LayoutParams layoutParams = aw8Var.getLayoutParams();
            int M = gl.M(51.0f);
            int i4 = w4cVar.h1;
            layoutParams.height = M + i4;
            w4cVar.p0.setPadding(0, 0, 0, i4);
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
