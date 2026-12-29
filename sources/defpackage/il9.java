package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class il9 extends FrameLayout {
    public final sn a;
    public float b;
    private final Path c;
    public Boolean d;
    public final ml9 e;

    public il9(ml9 ml9Var, Context context) {
        super(context);
        this.e = ml9Var;
        this.a = new sn(250L, this, i63.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        f8f f8fVar;
        View[] viewArr;
        v6f G;
        ml9 ml9Var = this.e;
        View[] viewPages = ml9Var.k1.getViewPages();
        float f2 = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                ll9 ll9Var = (ll9) view;
                FrameLayout frameLayout = ll9Var.e;
                l8f l8fVar = ll9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(ll9Var.getTranslationX() / ll9Var.getMeasuredWidth()), 1.0f, f2);
                float f3 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = l8fVar.getChildCount();
                    f8fVar = l8fVar.j3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = l8fVar.getChildAt(i3);
                    l8fVar.i3.getClass();
                    int G2 = nh9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < f8fVar.H.size() && (G = f8fVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f3;
                if (ll9Var.getVisibility() == 0) {
                    fq0 fq0Var = ll9Var.h;
                    float f4 = -fq0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= l8fVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = l8fVar.getChildAt(i4);
                        l8fVar.i3.getClass();
                        if (f8fVar.G(nh9.G(childAt2)).a == 28) {
                            f4 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    fq0Var.setTranslationY(Math.max(nm.m, f4));
                }
            }
            i++;
            viewPages = viewArr;
            f2 = 0.0f;
        }
        if (this.b <= nm.m) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f5 = this.a.f(false, f);
        float f6 = nm.m;
        float f7 = f6 * f5;
        float max = Math.max(f6, this.b) - (nm.m * f5);
        this.b = max;
        RectF rectF = nm.P;
        rectF.set(ml9Var.v0, max, getWidth() - ml9Var.v0, nm.M(8.0f) + getHeight());
        float Y1 = nm.Y1(f5, nm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, ml9Var.l1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        if (f7 > nm.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        if (nm.B(yle.u0(yle.b5, ml9Var.K0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (nm.B(yle.s(yle.u0(yle.m8, ml9Var.K0), 855638016)) > 0.721f) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.d = Boolean.valueOf(z);
        if (!z) {
            z2 = z3;
        }
        nm.s3(ml9Var.getWindow(), z2);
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
