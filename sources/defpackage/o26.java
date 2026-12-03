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
public final class o26 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final jh8 d;

    public o26(jh8 jh8Var, Context context) {
        super(context);
        this.d = jh8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = jh8Var.B1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ol.M(2.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDraw(canvas);
        jh8 jh8Var = this.d;
        dmb dmbVar = jh8Var.E1;
        Paint paint = jh8Var.C1;
        Paint paint2 = jh8Var.B1;
        Paint paint3 = jh8Var.D1;
        barView = jh8Var.getBarView();
        Rect rect = ol.Q;
        int left = barView.getLeft();
        n26 n26Var = jh8Var.A1;
        rect.set(ol.V1(jh8Var.H1, left, n26Var.getLeft()), ol.V1(jh8Var.H1, barView.getTop(), n26Var.getTop()), ol.V1(jh8Var.H1, barView.getRight(), n26Var.getRight()), ol.V1(jh8Var.H1, barView.getBottom(), n26Var.getBottom()));
        RectF rectF = ol.P;
        rectF.set(rect);
        float V1 = ol.V1(jh8Var.H1, ol.M(32.0f), ol.M(24.0f));
        if (jh8Var.a2 != null) {
            rect.inset(-ol.M(4.0f), -ol.M(4.0f));
            jh8Var.a2.s(V1);
            jh8Var.a2.setBounds(rect);
            jh8Var.a2.draw(canvas);
        } else {
            canvas.drawRoundRect(rectF, V1, V1, jh8Var.I1);
        }
        if (barView.getChildCount() >= 1 && jh8Var.H1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof k08) {
                childAt = ((k08) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - jh8Var.H1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = dmbVar.a;
                int i2 = jh8Var.b1;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = jh8Var.n1;
                    } else if (i2 == 2) {
                        viewGroup = jh8Var.o1;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof k08) {
                        childAt2 = ((k08) viewGroup).getColorClickableView();
                    }
                    x = ol.S1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), jh8Var.c1);
                    y = ol.S1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), jh8Var.c1);
                }
                if (n26Var != null && n26Var.getChildCount() > 0) {
                    View childAt3 = n26Var.getChildAt(0);
                    x = ol.S1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (n26Var.getX() - barView.getLeft()), jh8Var.H1);
                    y = ol.S1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (n26Var.getY() - barView.getTop()), jh8Var.H1);
                    i = lo2.f(jh8Var.H1, dmbVar.a, jh8Var.P1.b(0));
                }
                float f = x;
                float f2 = y;
                if (f != this.a || f2 != this.b) {
                    this.a = f;
                    this.b = f2;
                    paint2.setShader(new SweepGradient(f, f2, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - ol.M(0.5f);
                if (n26Var != null && n26Var.getChildCount() > 0) {
                    View childAt4 = n26Var.getChildAt(0);
                    min = ol.S1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - ol.M(2.0f), jh8Var.H1);
                }
                float f3 = min;
                rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f3 - ol.M(3.0f);
                if (n26Var != null && n26Var.getSelectedColorIndex() != 0) {
                    M = ol.S1(f3 - ol.M(3.0f), ol.M(2.0f) + f3, jh8Var.H1);
                }
                d08.H1(f, f2, M, paint.getColor(), canvas2);
                if (n26Var != null && n26Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * jh8Var.H1));
                    canvas2.drawCircle(f, f2, my6.B(1.0f, jh8Var.H1, paint3.getStrokeWidth() + ol.M(3.0f), f3), paint3);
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
        gd gdVar = this.d.X0;
        if (gdVar != null) {
            gdVar.invalidate();
        }
    }
}
