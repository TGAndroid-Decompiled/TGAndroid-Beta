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
public final class f26 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final oh8 d;

    public f26(oh8 oh8Var, Context context) {
        super(context);
        this.d = oh8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = oh8Var.m1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.M(2.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDraw(canvas);
        oh8 oh8Var = this.d;
        kjb kjbVar = oh8Var.p1;
        Paint paint = oh8Var.n1;
        Paint paint2 = oh8Var.m1;
        Paint paint3 = oh8Var.o1;
        barView = oh8Var.getBarView();
        Rect rect = pm.Q;
        int left = barView.getLeft();
        w16 w16Var = oh8Var.l1;
        rect.set(pm.Y1(oh8Var.s1, left, w16Var.getLeft()), pm.Y1(oh8Var.s1, barView.getTop(), w16Var.getTop()), pm.Y1(oh8Var.s1, barView.getRight(), w16Var.getRight()), pm.Y1(oh8Var.s1, barView.getBottom(), w16Var.getBottom()));
        RectF rectF = pm.P;
        rectF.set(rect);
        float Y1 = pm.Y1(oh8Var.s1, pm.M(32.0f), pm.M(24.0f));
        if (oh8Var.L1 != null) {
            rect.inset(-pm.M(4.0f), -pm.M(4.0f));
            oh8Var.L1.s(Y1);
            oh8Var.L1.setBounds(rect);
            oh8Var.L1.draw(canvas);
        } else {
            canvas.drawRoundRect(rectF, Y1, Y1, oh8Var.t1);
        }
        if (barView.getChildCount() >= 1 && oh8Var.s1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof p18) {
                childAt = ((p18) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - oh8Var.s1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = kjbVar.a;
                int i2 = oh8Var.L0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = oh8Var.X0;
                    } else if (i2 == 2) {
                        viewGroup = oh8Var.Y0;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof p18) {
                        childAt2 = ((p18) viewGroup).getColorClickableView();
                    }
                    x = pm.V1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), oh8Var.M0);
                    y = pm.V1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), oh8Var.M0);
                }
                if (w16Var != null && w16Var.getChildCount() > 0) {
                    View childAt3 = w16Var.getChildAt(0);
                    x = pm.V1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (w16Var.getX() - barView.getLeft()), oh8Var.s1);
                    y = pm.V1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (w16Var.getY() - barView.getTop()), oh8Var.s1);
                    i = en2.f(oh8Var.s1, kjbVar.a, oh8Var.A1.b(0));
                }
                float f = x;
                float f2 = y;
                if (f != this.a || f2 != this.b) {
                    this.a = f;
                    this.b = f2;
                    paint2.setShader(new SweepGradient(f, f2, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - pm.M(0.5f);
                if (w16Var != null && w16Var.getChildCount() > 0) {
                    View childAt4 = w16Var.getChildAt(0);
                    min = pm.V1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - pm.M(2.0f), oh8Var.s1);
                }
                float f3 = min;
                rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f3 - pm.M(3.0f);
                if (w16Var != null && w16Var.getSelectedColorIndex() != 0) {
                    M = pm.V1(f3 - pm.M(3.0f), pm.M(2.0f) + f3, oh8Var.s1);
                }
                i18.J1(f, f2, M, paint.getColor(), canvas2);
                if (w16Var != null && w16Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * oh8Var.s1));
                    canvas2.drawCircle(f, f2, dd8.u(1.0f, oh8Var.s1, paint3.getStrokeWidth() + pm.M(3.0f), f3), paint3);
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
        e26 e26Var = this.d.H0;
        if (e26Var != null) {
            e26Var.invalidate();
        }
    }
}
