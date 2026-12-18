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
public final class na6 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final sr8 d;

    public na6(sr8 sr8Var, Context context) {
        super(context);
        this.d = sr8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = sr8Var.l1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cm.M(2.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDraw(canvas);
        sr8 sr8Var = this.d;
        qyb qybVar = sr8Var.o1;
        Paint paint = sr8Var.m1;
        Paint paint2 = sr8Var.l1;
        Paint paint3 = sr8Var.n1;
        barView = sr8Var.getBarView();
        Rect rect = cm.Q;
        int left = barView.getLeft();
        ma6 ma6Var = sr8Var.k1;
        rect.set(cm.X1(sr8Var.r1, left, ma6Var.getLeft()), cm.X1(sr8Var.r1, barView.getTop(), ma6Var.getTop()), cm.X1(sr8Var.r1, barView.getRight(), ma6Var.getRight()), cm.X1(sr8Var.r1, barView.getBottom(), ma6Var.getBottom()));
        RectF rectF = cm.P;
        rectF.set(rect);
        float X1 = cm.X1(sr8Var.r1, cm.M(32.0f), cm.M(24.0f));
        if (sr8Var.K1 != null) {
            rect.inset(-cm.M(4.0f), -cm.M(4.0f));
            sr8Var.K1.s(X1);
            sr8Var.K1.setBounds(rect);
            sr8Var.K1.draw(canvas);
        } else {
            canvas.drawRoundRect(rectF, X1, X1, sr8Var.s1);
        }
        if (barView.getChildCount() >= 1 && sr8Var.r1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof pa8) {
                childAt = ((pa8) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - sr8Var.r1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = qybVar.a;
                int i2 = sr8Var.L0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = sr8Var.X0;
                    } else if (i2 == 2) {
                        viewGroup = sr8Var.Y0;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof pa8) {
                        childAt2 = ((pa8) viewGroup).getColorClickableView();
                    }
                    x = cm.U1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), sr8Var.M0);
                    y = cm.U1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), sr8Var.M0);
                }
                if (ma6Var != null && ma6Var.getChildCount() > 0) {
                    View childAt3 = ma6Var.getChildAt(0);
                    x = cm.U1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (ma6Var.getX() - barView.getLeft()), sr8Var.r1);
                    y = cm.U1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (ma6Var.getY() - barView.getTop()), sr8Var.r1);
                    i = lq2.f(sr8Var.r1, qybVar.a, sr8Var.z1.b(0));
                }
                float f = x;
                float f2 = y;
                if (f != this.a || f2 != this.b) {
                    this.a = f;
                    this.b = f2;
                    paint2.setShader(new SweepGradient(f, f2, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - cm.M(0.5f);
                if (ma6Var != null && ma6Var.getChildCount() > 0) {
                    View childAt4 = ma6Var.getChildAt(0);
                    min = cm.U1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - cm.M(2.0f), sr8Var.r1);
                }
                float f3 = min;
                rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f3 - cm.M(3.0f);
                if (ma6Var != null && ma6Var.getSelectedColorIndex() != 0) {
                    M = cm.U1(f3 - cm.M(3.0f), cm.M(2.0f) + f3, sr8Var.r1);
                }
                ia8.H1(f, f2, M, paint.getColor(), canvas2);
                if (ma6Var != null && ma6Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * sr8Var.r1));
                    canvas2.drawCircle(f, f2, le9.e(1.0f, sr8Var.r1, paint3.getStrokeWidth() + cm.M(3.0f), f3), paint3);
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
        la6 la6Var = this.d.H0;
        if (la6Var != null) {
            la6Var.invalidate();
        }
    }
}
