package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class tg9 extends FrameLayout {
    public final um a;
    public float b;
    private final Path c;
    public Boolean d;
    public final yg9 e;

    public tg9(yg9 yg9Var, Context context) {
        super(context);
        this.e = yg9Var;
        this.a = new um(250L, this, k63.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        lfc lfcVar;
        View[] viewArr;
        cec G;
        yg9 yg9Var = this.e;
        View[] viewPages = yg9Var.h1.getViewPages();
        float f2 = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                xg9 xg9Var = (xg9) view;
                FrameLayout frameLayout = xg9Var.e;
                qfc qfcVar = xg9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(xg9Var.getTranslationX() / xg9Var.getMeasuredWidth()), 1.0f, f2);
                float f3 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = qfcVar.getChildCount();
                    lfcVar = qfcVar.g3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = qfcVar.getChildAt(i3);
                    qfcVar.f3.getClass();
                    int G2 = ad9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < lfcVar.E.size() && (G = lfcVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f3;
                if (xg9Var.getVisibility() == 0) {
                    hp0 hp0Var = xg9Var.h;
                    float f4 = -hp0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= qfcVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = qfcVar.getChildAt(i4);
                        qfcVar.f3.getClass();
                        if (lfcVar.G(ad9.G(childAt2)).a == 28) {
                            f4 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    hp0Var.setTranslationY(Math.max(pl.m, f4));
                }
            }
            i++;
            viewPages = viewArr;
            f2 = 0.0f;
        }
        if (this.b <= pl.m) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.a.e(false, f);
        float f5 = pl.m;
        float f6 = f5 * e;
        float max = Math.max(f5, this.b) - (pl.m * e);
        this.b = max;
        RectF rectF = pl.P;
        rectF.set(yg9Var.s0, max, getWidth() - yg9Var.s0, pl.M(8.0f) + getHeight());
        float W1 = pl.W1(e, pl.M(14.0f), 0);
        canvas.drawRoundRect(rectF, W1, W1, yg9Var.i1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, W1, W1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        if (f6 > pl.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        if (pl.B(wtb.v0(wtb.h5, yg9Var.H0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (pl.B(wtb.v(wtb.v0(wtb.s8, yg9Var.H0), 855638016)) > 0.721f) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.d = Boolean.valueOf(z);
        if (!z) {
            z2 = z3;
        }
        pl.p3(yg9Var.getWindow(), z2);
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
