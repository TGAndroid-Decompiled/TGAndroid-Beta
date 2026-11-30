package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class d08 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final fa8 d;
    public final ueb e;

    public d08(ueb uebVar, Context context, fa8 fa8Var) {
        super(context);
        this.e = uebVar;
        this.d = fa8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = uebVar.n1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hl.M(2.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDraw(canvas);
        ueb uebVar = this.e;
        fkb fkbVar = uebVar.q1;
        Paint paint = uebVar.o1;
        Paint paint2 = uebVar.n1;
        Paint paint3 = uebVar.p1;
        barView = uebVar.getBarView();
        RectF rectF = hl.P;
        int left = barView.getLeft();
        rz7 rz7Var = uebVar.m1;
        rectF.set(hl.V1(uebVar.t1, left, rz7Var.getLeft()), hl.V1(uebVar.t1, barView.getTop(), rz7Var.getTop()), hl.V1(uebVar.t1, barView.getRight(), rz7Var.getRight()), hl.V1(uebVar.t1, barView.getBottom(), rz7Var.getBottom()));
        float V1 = hl.V1(uebVar.t1, hl.M(32.0f), hl.M(24.0f));
        canvas.drawRoundRect(rectF, V1, V1, uebVar.u1);
        if (barView.getChildCount() >= 1 && uebVar.t1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof qy7) {
                childAt = ((qy7) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - uebVar.t1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = fkbVar.a;
                int i2 = uebVar.P0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = uebVar.a1;
                    } else if (i2 == 2) {
                        viewGroup = uebVar.b1;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof qy7) {
                        childAt2 = ((qy7) viewGroup).getColorClickableView();
                    }
                    x = hl.S1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), uebVar.Q0);
                    y = hl.S1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), uebVar.Q0);
                }
                if (rz7Var != null && rz7Var.getChildCount() > 0) {
                    View childAt3 = rz7Var.getChildAt(0);
                    x = hl.S1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (rz7Var.getX() - barView.getLeft()), uebVar.t1);
                    y = hl.S1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (rz7Var.getY() - barView.getTop()), uebVar.t1);
                    i = fn2.f(uebVar.t1, fkbVar.a, this.d.b(0));
                }
                if (x != this.a || y != this.b) {
                    this.a = x;
                    this.b = y;
                    paint2.setShader(new SweepGradient(x, y, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - hl.M(0.5f);
                if (rz7Var != null && rz7Var.getChildCount() > 0) {
                    View childAt4 = rz7Var.getChildAt(0);
                    min = hl.S1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - hl.M(2.0f), uebVar.t1);
                }
                float f = min;
                rectF.set(x - f, y - f, x + f, y + f);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f - hl.M(3.0f);
                if (rz7Var != null && rz7Var.getSelectedColorIndex() != 0) {
                    M = hl.S1(f - hl.M(3.0f), hl.M(2.0f) + f, uebVar.t1);
                }
                jy7.D1(x, y, M, paint.getColor(), canvas2);
                if (rz7Var != null && rz7Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * uebVar.t1));
                    canvas2.drawCircle(x, y, uv6.B(1.0f, uebVar.t1, paint3.getStrokeWidth() + hl.M(3.0f), f), paint3);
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
        qz7 qz7Var = this.e.K0;
        if (qz7Var != null) {
            qz7Var.invalidate();
        }
    }
}
