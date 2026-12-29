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
public final class q56 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final jm8 d;

    public q56(jm8 jm8Var, Context context) {
        super(context);
        this.d = jm8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = jm8Var.m1;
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
        jm8 jm8Var = this.d;
        vqb vqbVar = jm8Var.p1;
        Paint paint = jm8Var.n1;
        Paint paint2 = jm8Var.m1;
        Paint paint3 = jm8Var.o1;
        barView = jm8Var.getBarView();
        Rect rect = nm.Q;
        int left = barView.getLeft();
        h56 h56Var = jm8Var.l1;
        rect.set(nm.Y1(jm8Var.s1, left, h56Var.getLeft()), nm.Y1(jm8Var.s1, barView.getTop(), h56Var.getTop()), nm.Y1(jm8Var.s1, barView.getRight(), h56Var.getRight()), nm.Y1(jm8Var.s1, barView.getBottom(), h56Var.getBottom()));
        RectF rectF = nm.P;
        rectF.set(rect);
        float Y1 = nm.Y1(jm8Var.s1, nm.M(32.0f), nm.M(24.0f));
        if (jm8Var.L1 != null) {
            rect.inset(-nm.M(4.0f), -nm.M(4.0f));
            jm8Var.L1.s(Y1);
            jm8Var.L1.setBounds(rect);
            jm8Var.L1.draw(canvas);
        } else {
            canvas.drawRoundRect(rectF, Y1, Y1, jm8Var.t1);
        }
        if (barView.getChildCount() >= 1 && jm8Var.s1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof z58) {
                childAt = ((z58) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - jm8Var.s1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = vqbVar.a;
                int i2 = jm8Var.L0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = jm8Var.X0;
                    } else if (i2 == 2) {
                        viewGroup = jm8Var.Y0;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof z58) {
                        childAt2 = ((z58) viewGroup).getColorClickableView();
                    }
                    x = nm.V1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), jm8Var.M0);
                    y = nm.V1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), jm8Var.M0);
                }
                if (h56Var != null && h56Var.getChildCount() > 0) {
                    View childAt3 = h56Var.getChildAt(0);
                    x = nm.V1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (h56Var.getX() - barView.getLeft()), jm8Var.s1);
                    y = nm.V1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (h56Var.getY() - barView.getTop()), jm8Var.s1);
                    i = so2.f(jm8Var.s1, vqbVar.a, jm8Var.A1.b(0));
                }
                float f = x;
                float f2 = y;
                if (f != this.a || f2 != this.b) {
                    this.a = f;
                    this.b = f2;
                    paint2.setShader(new SweepGradient(f, f2, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - nm.M(0.5f);
                if (h56Var != null && h56Var.getChildCount() > 0) {
                    View childAt4 = h56Var.getChildAt(0);
                    min = nm.V1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - nm.M(2.0f), jm8Var.s1);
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
                if (h56Var != null && h56Var.getSelectedColorIndex() != 0) {
                    M = nm.V1(f3 - nm.M(3.0f), nm.M(2.0f) + f3, jm8Var.s1);
                }
                s58.J1(f, f2, M, paint.getColor(), canvas2);
                if (h56Var != null && h56Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * jm8Var.s1));
                    canvas2.drawCircle(f, f2, y69.d(1.0f, jm8Var.s1, paint3.getStrokeWidth() + nm.M(3.0f), f3), paint3);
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
        p56 p56Var = this.d.H0;
        if (p56Var != null) {
            p56Var.invalidate();
        }
    }
}
