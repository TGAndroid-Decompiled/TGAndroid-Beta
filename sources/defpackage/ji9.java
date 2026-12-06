package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class ji9 extends FrameLayout {
    public final zm a;
    public float b;
    private final Path c;
    public Boolean d;
    public final oi9 e;

    public ji9(oi9 oi9Var, Context context) {
        super(context);
        this.e = oi9Var;
        this.a = new zm(250L, this, n63.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        hhc hhcVar;
        View[] viewArr;
        yfc G;
        oi9 oi9Var = this.e;
        View[] viewPages = oi9Var.h1.getViewPages();
        float f2 = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                ni9 ni9Var = (ni9) view;
                FrameLayout frameLayout = ni9Var.e;
                mhc mhcVar = ni9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(ni9Var.getTranslationX() / ni9Var.getMeasuredWidth()), 1.0f, f2);
                float f3 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = mhcVar.getChildCount();
                    hhcVar = mhcVar.h3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = mhcVar.getChildAt(i3);
                    mhcVar.g3.getClass();
                    int G2 = pe9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < hhcVar.E.size() && (G = hhcVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f3;
                if (ni9Var.getVisibility() == 0) {
                    mp0 mp0Var = ni9Var.h;
                    float f4 = -mp0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= mhcVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = mhcVar.getChildAt(i4);
                        mhcVar.g3.getClass();
                        if (hhcVar.G(pe9.G(childAt2)).a == 28) {
                            f4 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    mp0Var.setTranslationY(Math.max(ul.m, f4));
                }
            }
            i++;
            viewPages = viewArr;
            f2 = 0.0f;
        }
        if (this.b <= ul.m) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.a.e(false, f);
        float f5 = ul.m;
        float f6 = f5 * e;
        float max = Math.max(f5, this.b) - (ul.m * e);
        this.b = max;
        RectF rectF = ul.P;
        rectF.set(oi9Var.s0, max, getWidth() - oi9Var.s0, ul.M(8.0f) + getHeight());
        float W1 = ul.W1(e, ul.M(14.0f), 0);
        canvas.drawRoundRect(rectF, W1, W1, oi9Var.i1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, W1, W1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        if (f6 > ul.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        if (ul.B(svb.w0(svb.h5, oi9Var.H0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (ul.B(svb.v(svb.w0(svb.s8, oi9Var.H0), 855638016)) > 0.721f) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.d = Boolean.valueOf(z);
        if (!z) {
            z2 = z3;
        }
        ul.p3(oi9Var.getWindow(), z2);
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
