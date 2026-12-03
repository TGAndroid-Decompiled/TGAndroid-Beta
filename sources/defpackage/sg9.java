package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class sg9 extends FrameLayout {
    public final tm a;
    public float b;
    private final Path c;
    public Boolean d;
    public final xg9 e;

    public sg9(xg9 xg9Var, Context context) {
        super(context);
        this.e = xg9Var;
        this.a = new tm(250L, this, j63.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        kfc kfcVar;
        View[] viewArr;
        bec G;
        xg9 xg9Var = this.e;
        View[] viewPages = xg9Var.h1.getViewPages();
        float f2 = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                wg9 wg9Var = (wg9) view;
                FrameLayout frameLayout = wg9Var.e;
                pfc pfcVar = wg9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(wg9Var.getTranslationX() / wg9Var.getMeasuredWidth()), 1.0f, f2);
                float f3 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = pfcVar.getChildCount();
                    kfcVar = pfcVar.g3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = pfcVar.getChildAt(i3);
                    pfcVar.f3.getClass();
                    int G2 = zc9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < kfcVar.E.size() && (G = kfcVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f3;
                if (wg9Var.getVisibility() == 0) {
                    gp0 gp0Var = wg9Var.h;
                    float f4 = -gp0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= pfcVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = pfcVar.getChildAt(i4);
                        pfcVar.f3.getClass();
                        if (kfcVar.G(zc9.G(childAt2)).a == 28) {
                            f4 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    gp0Var.setTranslationY(Math.max(ol.m, f4));
                }
            }
            i++;
            viewPages = viewArr;
            f2 = 0.0f;
        }
        if (this.b <= ol.m) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.a.e(false, f);
        float f5 = ol.m;
        float f6 = f5 * e;
        float max = Math.max(f5, this.b) - (ol.m * e);
        this.b = max;
        RectF rectF = ol.P;
        rectF.set(xg9Var.s0, max, getWidth() - xg9Var.s0, ol.M(8.0f) + getHeight());
        float V1 = ol.V1(e, ol.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, xg9Var.i1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, V1, V1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        if (f6 > ol.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        if (ol.B(wtb.v0(wtb.h5, xg9Var.H0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (ol.B(wtb.v(wtb.v0(wtb.s8, xg9Var.H0), 855638016)) > 0.721f) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.d = Boolean.valueOf(z);
        if (!z) {
            z2 = z3;
        }
        ol.o3(xg9Var.getWindow(), z2);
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
