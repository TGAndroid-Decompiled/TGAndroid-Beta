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
public final class p06 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final re8 d;

    public p06(re8 re8Var, Context context) {
        super(context);
        this.d = re8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = re8Var.x1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hm.L(2.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDraw(canvas);
        re8 re8Var = this.d;
        ijb ijbVar = re8Var.A1;
        Paint paint = re8Var.y1;
        Paint paint2 = re8Var.x1;
        Paint paint3 = re8Var.z1;
        barView = re8Var.getBarView();
        Rect rect = hm.Q;
        int left = barView.getLeft();
        o06 o06Var = re8Var.w1;
        rect.set(hm.U1(re8Var.D1, left, o06Var.getLeft()), hm.U1(re8Var.D1, barView.getTop(), o06Var.getTop()), hm.U1(re8Var.D1, barView.getRight(), o06Var.getRight()), hm.U1(re8Var.D1, barView.getBottom(), o06Var.getBottom()));
        RectF rectF = hm.P;
        rectF.set(rect);
        float U1 = hm.U1(re8Var.D1, hm.L(32.0f), hm.L(24.0f));
        if (re8Var.W1 != null) {
            rect.inset(-hm.L(4.0f), -hm.L(4.0f));
            re8Var.W1.s(U1);
            re8Var.W1.setBounds(rect);
            re8Var.W1.draw(canvas);
        } else {
            canvas.drawRoundRect(rectF, U1, U1, re8Var.E1);
        }
        if (barView.getChildCount() >= 1 && re8Var.D1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof ux7) {
                childAt = ((ux7) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - re8Var.D1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = ijbVar.a;
                int i2 = re8Var.X0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = re8Var.j1;
                    } else if (i2 == 2) {
                        viewGroup = re8Var.k1;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof ux7) {
                        childAt2 = ((ux7) viewGroup).getColorClickableView();
                    }
                    x = hm.R1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), re8Var.Y0);
                    y = hm.R1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), re8Var.Y0);
                }
                if (o06Var != null && o06Var.getChildCount() > 0) {
                    View childAt3 = o06Var.getChildAt(0);
                    x = hm.R1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (o06Var.getX() - barView.getLeft()), re8Var.D1);
                    y = hm.R1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (o06Var.getY() - barView.getTop()), re8Var.D1);
                    i = co2.f(re8Var.D1, ijbVar.a, re8Var.L1.b(0));
                }
                float f = x;
                float f2 = y;
                if (f != this.a || f2 != this.b) {
                    this.a = f;
                    this.b = f2;
                    paint2.setShader(new SweepGradient(f, f2, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - hm.L(0.5f);
                if (o06Var != null && o06Var.getChildCount() > 0) {
                    View childAt4 = o06Var.getChildAt(0);
                    min = hm.R1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - hm.L(2.0f), re8Var.D1);
                }
                float f3 = min;
                rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float L = f3 - hm.L(3.0f);
                if (o06Var != null && o06Var.getSelectedColorIndex() != 0) {
                    L = hm.R1(f3 - hm.L(3.0f), hm.L(2.0f) + f3, re8Var.D1);
                }
                nx7.C1(f, f2, L, paint.getColor(), canvas2);
                if (o06Var != null && o06Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * re8Var.D1));
                    canvas2.drawCircle(f, f2, ow6.B(1.0f, re8Var.D1, paint3.getStrokeWidth() + hm.L(3.0f), f3), paint3);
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
        zd zdVar = this.d.T0;
        if (zdVar != null) {
            zdVar.invalidate();
        }
    }
}
