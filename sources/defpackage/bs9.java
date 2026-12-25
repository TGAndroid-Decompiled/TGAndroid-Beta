package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class bs9 extends FrameLayout {
    public final io a;
    public float b;
    private final Path c;
    public Boolean d;
    public final gs9 e;

    public bs9(gs9 gs9Var, Context context) {
        super(context);
        this.e = gs9Var;
        this.a = new io(250L, this, k93.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        jtc jtcVar;
        View[] viewArr;
        yrc G;
        gs9 gs9Var = this.e;
        View[] viewPages = gs9Var.k1.getViewPages();
        float f2 = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                fs9 fs9Var = (fs9) view;
                FrameLayout frameLayout = fs9Var.e;
                ptc ptcVar = fs9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(fs9Var.getTranslationX() / fs9Var.getMeasuredWidth()), 1.0f, f2);
                float f3 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = ptcVar.getChildCount();
                    jtcVar = ptcVar.j3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = ptcVar.getChildAt(i3);
                    ptcVar.i3.getClass();
                    int G2 = go9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < jtcVar.H.size() && (G = jtcVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f3;
                if (fs9Var.getVisibility() == 0) {
                    hr0 hr0Var = fs9Var.h;
                    float f4 = -hr0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= ptcVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = ptcVar.getChildAt(i4);
                        ptcVar.i3.getClass();
                        if (jtcVar.G(go9.G(childAt2)).a == 28) {
                            f4 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    hr0Var.setTranslationY(Math.max(cn.m, f4));
                }
            }
            i++;
            viewPages = viewArr;
            f2 = 0.0f;
        }
        if (this.b <= cn.m) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f5 = this.a.f(false, f);
        float f6 = cn.m;
        float f7 = f6 * f5;
        float max = Math.max(f6, this.b) - (cn.m * f5);
        this.b = max;
        RectF rectF = cn.P;
        rectF.set(gs9Var.v0, max, getWidth() - gs9Var.v0, cn.M(8.0f) + getHeight());
        float Y1 = cn.Y1(f5, cn.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, gs9Var.l1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        if (f7 > cn.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        if (cn.B(d7c.u0(d7c.b5, gs9Var.K0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (cn.B(d7c.s(d7c.u0(d7c.m8, gs9Var.K0), 855638016)) > 0.721f) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.d = Boolean.valueOf(z);
        if (!z) {
            z2 = z3;
        }
        cn.r3(gs9Var.getWindow(), z2);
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
