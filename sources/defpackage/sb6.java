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
public final class sb6 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final fs8 d;

    public sb6(fs8 fs8Var, Context context) {
        super(context);
        this.d = fs8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = fs8Var.m1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.M(2.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDraw(canvas);
        fs8 fs8Var = this.d;
        lzb lzbVar = fs8Var.p1;
        Paint paint = fs8Var.n1;
        Paint paint2 = fs8Var.m1;
        Paint paint3 = fs8Var.o1;
        barView = fs8Var.getBarView();
        Rect rect = cn.Q;
        int left = barView.getLeft();
        ib6 ib6Var = fs8Var.l1;
        rect.set(cn.Y1(fs8Var.s1, left, ib6Var.getLeft()), cn.Y1(fs8Var.s1, barView.getTop(), ib6Var.getTop()), cn.Y1(fs8Var.s1, barView.getRight(), ib6Var.getRight()), cn.Y1(fs8Var.s1, barView.getBottom(), ib6Var.getBottom()));
        RectF rectF = cn.P;
        rectF.set(rect);
        float Y1 = cn.Y1(fs8Var.s1, cn.M(32.0f), cn.M(24.0f));
        if (fs8Var.L1 != null) {
            rect.inset(-cn.M(4.0f), -cn.M(4.0f));
            fs8Var.L1.s(Y1);
            fs8Var.L1.setBounds(rect);
            fs8Var.L1.draw(canvas);
        } else {
            canvas.drawRoundRect(rectF, Y1, Y1, fs8Var.t1);
        }
        if (barView.getChildCount() >= 1 && fs8Var.s1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof fb8) {
                childAt = ((fb8) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - fs8Var.s1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = lzbVar.a;
                int i2 = fs8Var.L0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = fs8Var.X0;
                    } else if (i2 == 2) {
                        viewGroup = fs8Var.Y0;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof fb8) {
                        childAt2 = ((fb8) viewGroup).getColorClickableView();
                    }
                    x = cn.V1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), fs8Var.M0);
                    y = cn.V1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), fs8Var.M0);
                }
                if (ib6Var != null && ib6Var.getChildCount() > 0) {
                    View childAt3 = ib6Var.getChildAt(0);
                    x = cn.V1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (ib6Var.getX() - barView.getLeft()), fs8Var.s1);
                    y = cn.V1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (ib6Var.getY() - barView.getTop()), fs8Var.s1);
                    i = mr2.f(fs8Var.s1, lzbVar.a, fs8Var.A1.b(0));
                }
                float f = x;
                float f2 = y;
                if (f != this.a || f2 != this.b) {
                    this.a = f;
                    this.b = f2;
                    paint2.setShader(new SweepGradient(f, f2, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - cn.M(0.5f);
                if (ib6Var != null && ib6Var.getChildCount() > 0) {
                    View childAt4 = ib6Var.getChildAt(0);
                    min = cn.V1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - cn.M(2.0f), fs8Var.s1);
                }
                float f3 = min;
                rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f3 - cn.M(3.0f);
                if (ib6Var != null && ib6Var.getSelectedColorIndex() != 0) {
                    M = cn.V1(f3 - cn.M(3.0f), cn.M(2.0f) + f3, fs8Var.s1);
                }
                ya8.J1(f, f2, M, paint.getColor(), canvas2);
                if (ib6Var != null && ib6Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * fs8Var.s1));
                    canvas2.drawCircle(f, f2, hd9.d(1.0f, fs8Var.s1, paint3.getStrokeWidth() + cn.M(3.0f), f3), paint3);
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
        rb6 rb6Var = this.d.H0;
        if (rb6Var != null) {
            rb6Var.invalidate();
        }
    }
}
