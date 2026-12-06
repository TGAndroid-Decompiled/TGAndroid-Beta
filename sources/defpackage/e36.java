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
public final class e36 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final zi8 d;

    public e36(zi8 zi8Var, Context context) {
        super(context);
        this.d = zi8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = zi8Var.h1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ul.M(2.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDraw(canvas);
        zi8 zi8Var = this.d;
        znb znbVar = zi8Var.k1;
        Paint paint = zi8Var.i1;
        Paint paint2 = zi8Var.h1;
        Paint paint3 = zi8Var.j1;
        barView = zi8Var.getBarView();
        Rect rect = ul.Q;
        int left = barView.getLeft();
        d36 d36Var = zi8Var.g1;
        rect.set(ul.W1(zi8Var.n1, left, d36Var.getLeft()), ul.W1(zi8Var.n1, barView.getTop(), d36Var.getTop()), ul.W1(zi8Var.n1, barView.getRight(), d36Var.getRight()), ul.W1(zi8Var.n1, barView.getBottom(), d36Var.getBottom()));
        RectF rectF = ul.P;
        rectF.set(rect);
        float W1 = ul.W1(zi8Var.n1, ul.M(32.0f), ul.M(24.0f));
        if (zi8Var.G1 != null) {
            rect.inset(-ul.M(4.0f), -ul.M(4.0f));
            zi8Var.G1.s(W1);
            zi8Var.G1.setBounds(rect);
            zi8Var.G1.draw(canvas);
        } else {
            canvas.drawRoundRect(rectF, W1, W1, zi8Var.o1);
        }
        if (barView.getChildCount() >= 1 && zi8Var.n1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof z18) {
                childAt = ((z18) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - zi8Var.n1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = znbVar.a;
                int i2 = zi8Var.H0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = zi8Var.T0;
                    } else if (i2 == 2) {
                        viewGroup = zi8Var.U0;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof z18) {
                        childAt2 = ((z18) viewGroup).getColorClickableView();
                    }
                    x = ul.T1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), zi8Var.I0);
                    y = ul.T1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), zi8Var.I0);
                }
                if (d36Var != null && d36Var.getChildCount() > 0) {
                    View childAt3 = d36Var.getChildAt(0);
                    x = ul.T1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (d36Var.getX() - barView.getLeft()), zi8Var.n1);
                    y = ul.T1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (d36Var.getY() - barView.getTop()), zi8Var.n1);
                    i = qo2.f(zi8Var.n1, znbVar.a, zi8Var.v1.b(0));
                }
                float f = x;
                float f2 = y;
                if (f != this.a || f2 != this.b) {
                    this.a = f;
                    this.b = f2;
                    paint2.setShader(new SweepGradient(f, f2, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - ul.M(0.5f);
                if (d36Var != null && d36Var.getChildCount() > 0) {
                    View childAt4 = d36Var.getChildAt(0);
                    min = ul.T1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - ul.M(2.0f), zi8Var.n1);
                }
                float f3 = min;
                rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f3 - ul.M(3.0f);
                if (d36Var != null && d36Var.getSelectedColorIndex() != 0) {
                    M = ul.T1(f3 - ul.M(3.0f), ul.M(2.0f) + f3, zi8Var.n1);
                }
                s18.H1(f, f2, M, paint.getColor(), canvas2);
                if (d36Var != null && d36Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * zi8Var.n1));
                    canvas2.drawCircle(f, f2, ez6.B(1.0f, zi8Var.n1, paint3.getStrokeWidth() + ul.M(3.0f), f3), paint3);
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
        ld ldVar = this.d.D0;
        if (ldVar != null) {
            ldVar.invalidate();
        }
    }
}
