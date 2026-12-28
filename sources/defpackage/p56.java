package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class p56 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final rk8 d;

    public p56(rk8 rk8Var, Context context) {
        super(context);
        this.d = rk8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = rk8Var.m1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(2.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDraw(canvas);
        rk8 rk8Var = this.d;
        nob nobVar = rk8Var.p1;
        Paint paint = rk8Var.n1;
        Paint paint2 = rk8Var.m1;
        Paint paint3 = rk8Var.o1;
        barView = rk8Var.getBarView();
        Rect rect = nm.Q;
        int left = barView.getLeft();
        g56 g56Var = rk8Var.l1;
        rect.set(nm.Y1(rk8Var.s1, left, g56Var.getLeft()), nm.Y1(rk8Var.s1, barView.getTop(), g56Var.getTop()), nm.Y1(rk8Var.s1, barView.getRight(), g56Var.getRight()), nm.Y1(rk8Var.s1, barView.getBottom(), g56Var.getBottom()));
        RectF rectF = nm.P;
        rectF.set(rect);
        float Y1 = nm.Y1(rk8Var.s1, nm.M(32.0f), nm.M(24.0f));
        if (rk8Var.L1 != null) {
            rect.inset(-nm.M(4.0f), -nm.M(4.0f));
            rk8Var.L1.s(Y1);
            rk8Var.L1.setBounds(rect);
            rk8Var.L1.draw(canvas);
        } else {
            canvas.drawRoundRect(rectF, Y1, Y1, rk8Var.t1);
        }
        if (barView.getChildCount() >= 1 && rk8Var.s1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof g48) {
                childAt = ((g48) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - rk8Var.s1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = nobVar.a;
                int i2 = rk8Var.L0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = rk8Var.X0;
                    } else if (i2 == 2) {
                        viewGroup = rk8Var.Y0;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof g48) {
                        childAt2 = ((g48) viewGroup).getColorClickableView();
                    }
                    x = nm.V1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), rk8Var.M0);
                    y = nm.V1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), rk8Var.M0);
                }
                if (g56Var != null && g56Var.getChildCount() > 0) {
                    View childAt3 = g56Var.getChildAt(0);
                    x = nm.V1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (g56Var.getX() - barView.getLeft()), rk8Var.s1);
                    y = nm.V1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (g56Var.getY() - barView.getTop()), rk8Var.s1);
                    i = ro2.f(rk8Var.s1, nobVar.a, rk8Var.A1.b(0));
                }
                float f = x;
                float f2 = y;
                if (f != this.a || f2 != this.b) {
                    this.a = f;
                    this.b = f2;
                    paint2.setShader(new SweepGradient(f, f2, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - nm.M(0.5f);
                if (g56Var != null && g56Var.getChildCount() > 0) {
                    View childAt4 = g56Var.getChildAt(0);
                    min = nm.V1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - nm.M(2.0f), rk8Var.s1);
                }
                float f3 = min;
                rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f3 - nm.M(3.0f);
                if (g56Var != null && g56Var.getSelectedColorIndex() != 0) {
                    M = nm.V1(f3 - nm.M(3.0f), nm.M(2.0f) + f3, rk8Var.s1);
                }
                z38.J1(f, f2, M, paint.getColor(), canvas2);
                if (g56Var != null && g56Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * rk8Var.s1));
                    canvas2.drawCircle(f, f2, g59.d(1.0f, rk8Var.s1, paint3.getStrokeWidth() + nm.M(3.0f), f3), paint3);
                }
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        o56 o56Var = this.d.H0;
        if (o56Var != null) {
            o56Var.invalidate();
        }
    }
}
