package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class kk9 extends FrameLayout {
    public final gn a;
    public float b;
    private final Path c;
    public Boolean d;
    public final pk9 e;

    public kk9(pk9 pk9Var, Context context) {
        super(context);
        this.e = pk9Var;
        this.a = new gn(250L, this, f73.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        tjc tjcVar;
        View[] viewArr;
        iic G;
        pk9 pk9Var = this.e;
        View[] viewPages = pk9Var.h1.getViewPages();
        float f2 = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                ok9 ok9Var = (ok9) view;
                FrameLayout frameLayout = ok9Var.e;
                yjc yjcVar = ok9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(ok9Var.getTranslationX() / ok9Var.getMeasuredWidth()), 1.0f, f2);
                float f3 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = yjcVar.getChildCount();
                    tjcVar = yjcVar.h3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = yjcVar.getChildAt(i3);
                    yjcVar.g3.getClass();
                    int G2 = qg9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < tjcVar.E.size() && (G = tjcVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f3;
                if (ok9Var.getVisibility() == 0) {
                    sp0 sp0Var = ok9Var.h;
                    float f4 = -sp0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= yjcVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = yjcVar.getChildAt(i4);
                        yjcVar.g3.getClass();
                        if (tjcVar.G(qg9.G(childAt2)).a == 28) {
                            f4 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    sp0Var.setTranslationY(Math.max(bm.m, f4));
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
        float e = this.a.e(false, f);
        float f5 = bm.m;
        float f6 = f5 * e;
        float max = Math.max(f5, this.b) - (bm.m * e);
        this.b = max;
        RectF rectF = bm.P;
        rectF.set(pk9Var.s0, max, getWidth() - pk9Var.s0, bm.M(8.0f) + getHeight());
        float X1 = bm.X1(e, bm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, pk9Var.i1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        if (f6 > bm.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        if (bm.B(eyb.u0(eyb.b5, pk9Var.H0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (bm.B(eyb.s(eyb.u0(eyb.m8, pk9Var.H0), 855638016)) > 0.721f) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.d = Boolean.valueOf(z);
        if (!z) {
            z2 = z3;
        }
        bm.q3(pk9Var.getWindow(), z2);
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
