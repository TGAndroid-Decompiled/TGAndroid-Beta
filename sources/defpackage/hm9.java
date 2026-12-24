package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class hm9 extends FrameLayout {
    public final gn a;
    public float b;
    private final Path c;
    public Boolean d;
    public final mm9 e;

    public hm9(mm9 mm9Var, Context context) {
        super(context);
        this.e = mm9Var;
        this.a = new gn(250L, this, a73.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        jmc jmcVar;
        View[] viewArr;
        ykc G;
        mm9 mm9Var = this.e;
        View[] viewPages = mm9Var.h1.getViewPages();
        float f2 = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                lm9 lm9Var = (lm9) view;
                FrameLayout frameLayout = lm9Var.e;
                pmc pmcVar = lm9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(lm9Var.getTranslationX() / lm9Var.getMeasuredWidth()), 1.0f, f2);
                float f3 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = pmcVar.getChildCount();
                    jmcVar = pmcVar.g3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = pmcVar.getChildAt(i3);
                    pmcVar.f3.getClass();
                    int G2 = ni9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < jmcVar.E.size() && (G = jmcVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f3;
                if (lm9Var.getVisibility() == 0) {
                    qp0 qp0Var = lm9Var.h;
                    float f4 = -qp0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= pmcVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = pmcVar.getChildAt(i4);
                        pmcVar.f3.getClass();
                        if (jmcVar.G(ni9.G(childAt2)).a == 28) {
                            f4 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    qp0Var.setTranslationY(Math.max(bm.m, f4));
                }
            }
            i++;
            viewPages = viewArr;
            f2 = 0.0f;
        }
        if (this.b <= bm.m) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f5 = this.a.f(false, f);
        float f6 = bm.m;
        float f7 = f6 * f5;
        float max = Math.max(f6, this.b) - (bm.m * f5);
        this.b = max;
        RectF rectF = bm.P;
        rectF.set(mm9Var.s0, max, getWidth() - mm9Var.s0, bm.M(8.0f) + getHeight());
        float Y1 = bm.Y1(f5, bm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, mm9Var.i1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        if (f7 > bm.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        if (bm.B(p0c.u0(p0c.b5, mm9Var.H0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (bm.B(p0c.s(p0c.u0(p0c.m8, mm9Var.H0), 855638016)) > 0.721f) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.d = Boolean.valueOf(z);
        if (!z) {
            z2 = z3;
        }
        bm.r3(mm9Var.getWindow(), z2);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.b) {
            this.e.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }
}
