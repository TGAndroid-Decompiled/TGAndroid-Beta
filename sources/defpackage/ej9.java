package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class ej9 extends FrameLayout {
    public final fn a;
    public float b;
    private final Path c;
    public Boolean d;
    public final kj9 e;

    public ej9(kj9 kj9Var, Context context) {
        super(context);
        this.e = kj9Var;
        this.a = new fn(250L, this, r63.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        rhc rhcVar;
        View[] viewArr;
        ggc G;
        kj9 kj9Var = this.e;
        View[] viewPages = kj9Var.h1.getViewPages();
        float f2 = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                jj9 jj9Var = (jj9) view;
                FrameLayout frameLayout = jj9Var.e;
                whc whcVar = jj9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(jj9Var.getTranslationX() / jj9Var.getMeasuredWidth()), 1.0f, f2);
                float f3 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = whcVar.getChildCount();
                    rhcVar = whcVar.h3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = whcVar.getChildAt(i3);
                    whcVar.g3.getClass();
                    int G2 = kf9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < rhcVar.E.size() && (G = rhcVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f3;
                if (jj9Var.getVisibility() == 0) {
                    sp0 sp0Var = jj9Var.h;
                    float f4 = -sp0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= whcVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = whcVar.getChildAt(i4);
                        whcVar.g3.getClass();
                        if (rhcVar.G(kf9.G(childAt2)).a == 28) {
                            f4 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    sp0Var.setTranslationY(Math.max(am.m, f4));
                }
            }
            i++;
            viewPages = viewArr;
            f2 = 0.0f;
        }
        if (this.b <= am.m) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.a.e(false, f);
        float f5 = am.m;
        float f6 = f5 * e;
        float max = Math.max(f5, this.b) - (am.m * e);
        this.b = max;
        RectF rectF = am.P;
        rectF.set(kj9Var.s0, max, getWidth() - kj9Var.s0, am.M(8.0f) + getHeight());
        float X1 = am.X1(e, am.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, kj9Var.i1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        if (f6 > am.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        if (am.B(jwb.w0(jwb.h5, kj9Var.H0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (am.B(jwb.v(jwb.w0(jwb.s8, kj9Var.H0), 855638016)) > 0.721f) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.d = Boolean.valueOf(z);
        if (!z) {
            z2 = z3;
        }
        am.q3(kj9Var.getWindow(), z2);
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
