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
public final class h46 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final vj8 d;

    public h46(vj8 vj8Var, Context context) {
        super(context);
        this.d = vj8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = vj8Var.h1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(am.M(2.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDraw(canvas);
        vj8 vj8Var = this.d;
        rob robVar = vj8Var.k1;
        Paint paint = vj8Var.i1;
        Paint paint2 = vj8Var.h1;
        Paint paint3 = vj8Var.j1;
        barView = vj8Var.getBarView();
        Rect rect = am.Q;
        int left = barView.getLeft();
        g46 g46Var = vj8Var.g1;
        rect.set(am.X1(vj8Var.n1, left, g46Var.getLeft()), am.X1(vj8Var.n1, barView.getTop(), g46Var.getTop()), am.X1(vj8Var.n1, barView.getRight(), g46Var.getRight()), am.X1(vj8Var.n1, barView.getBottom(), g46Var.getBottom()));
        RectF rectF = am.P;
        rectF.set(rect);
        float X1 = am.X1(vj8Var.n1, am.M(32.0f), am.M(24.0f));
        if (vj8Var.G1 != null) {
            rect.inset(-am.M(4.0f), -am.M(4.0f));
            vj8Var.G1.s(X1);
            vj8Var.G1.setBounds(rect);
            vj8Var.G1.draw(canvas);
        } else {
            canvas.drawRoundRect(rectF, X1, X1, vj8Var.o1);
        }
        if (barView.getChildCount() >= 1 && vj8Var.n1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof t28) {
                childAt = ((t28) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - vj8Var.n1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = robVar.a;
                int i2 = vj8Var.H0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = vj8Var.T0;
                    } else if (i2 == 2) {
                        viewGroup = vj8Var.U0;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof t28) {
                        childAt2 = ((t28) viewGroup).getColorClickableView();
                    }
                    x = am.U1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), vj8Var.I0);
                    y = am.U1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), vj8Var.I0);
                }
                if (g46Var != null && g46Var.getChildCount() > 0) {
                    View childAt3 = g46Var.getChildAt(0);
                    x = am.U1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (g46Var.getX() - barView.getLeft()), vj8Var.n1);
                    y = am.U1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (g46Var.getY() - barView.getTop()), vj8Var.n1);
                    i = vo2.f(vj8Var.n1, robVar.a, vj8Var.v1.b(0));
                }
                float f = x;
                float f2 = y;
                if (f != this.a || f2 != this.b) {
                    this.a = f;
                    this.b = f2;
                    paint2.setShader(new SweepGradient(f, f2, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - am.M(0.5f);
                if (g46Var != null && g46Var.getChildCount() > 0) {
                    View childAt4 = g46Var.getChildAt(0);
                    min = am.U1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - am.M(2.0f), vj8Var.n1);
                }
                float f3 = min;
                rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f3 - am.M(3.0f);
                if (g46Var != null && g46Var.getSelectedColorIndex() != 0) {
                    M = am.U1(f3 - am.M(3.0f), am.M(2.0f) + f3, vj8Var.n1);
                }
                m28.H1(f, f2, M, paint.getColor(), canvas2);
                if (g46Var != null && g46Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * vj8Var.n1));
                    canvas2.drawCircle(f, f2, xz6.B(1.0f, vj8Var.n1, paint3.getStrokeWidth() + am.M(3.0f), f3), paint3);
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
        jd jdVar = this.d.D0;
        if (jdVar != null) {
            jdVar.invalidate();
        }
    }
}
