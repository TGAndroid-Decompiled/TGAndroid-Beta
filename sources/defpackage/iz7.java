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
public final class iz7 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final j98 d;
    public final wdb e;

    public iz7(wdb wdbVar, Context context, j98 j98Var) {
        super(context);
        this.e = wdbVar;
        this.d = j98Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = wdbVar.n1;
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
        wdb wdbVar = this.e;
        ijb ijbVar = wdbVar.q1;
        Paint paint = wdbVar.o1;
        Paint paint2 = wdbVar.n1;
        Paint paint3 = wdbVar.p1;
        barView = wdbVar.getBarView();
        RectF rectF = hm.P;
        int left = barView.getLeft();
        vy7 vy7Var = wdbVar.m1;
        rectF.set(hm.U1(wdbVar.t1, left, vy7Var.getLeft()), hm.U1(wdbVar.t1, barView.getTop(), vy7Var.getTop()), hm.U1(wdbVar.t1, barView.getRight(), vy7Var.getRight()), hm.U1(wdbVar.t1, barView.getBottom(), vy7Var.getBottom()));
        float U1 = hm.U1(wdbVar.t1, hm.L(32.0f), hm.L(24.0f));
        canvas.drawRoundRect(rectF, U1, U1, wdbVar.u1);
        if (barView.getChildCount() >= 1 && wdbVar.t1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof ux7) {
                childAt = ((ux7) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - wdbVar.t1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = ijbVar.a;
                int i2 = wdbVar.P0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = wdbVar.a1;
                    } else if (i2 == 2) {
                        viewGroup = wdbVar.b1;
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
                    x = hm.R1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), wdbVar.Q0);
                    y = hm.R1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), wdbVar.Q0);
                }
                if (vy7Var != null && vy7Var.getChildCount() > 0) {
                    View childAt3 = vy7Var.getChildAt(0);
                    x = hm.R1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (vy7Var.getX() - barView.getLeft()), wdbVar.t1);
                    y = hm.R1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (vy7Var.getY() - barView.getTop()), wdbVar.t1);
                    i = co2.f(wdbVar.t1, ijbVar.a, this.d.b(0));
                }
                if (x != this.a || y != this.b) {
                    this.a = x;
                    this.b = y;
                    paint2.setShader(new SweepGradient(x, y, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - hm.L(0.5f);
                if (vy7Var != null && vy7Var.getChildCount() > 0) {
                    View childAt4 = vy7Var.getChildAt(0);
                    min = hm.R1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - hm.L(2.0f), wdbVar.t1);
                }
                float f = min;
                rectF.set(x - f, y - f, x + f, y + f);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float L = f - hm.L(3.0f);
                if (vy7Var != null && vy7Var.getSelectedColorIndex() != 0) {
                    L = hm.R1(f - hm.L(3.0f), hm.L(2.0f) + f, wdbVar.t1);
                }
                nx7.C1(x, y, L, paint.getColor(), canvas2);
                if (vy7Var != null && vy7Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * wdbVar.t1));
                    canvas2.drawCircle(x, y, ow6.B(1.0f, wdbVar.t1, paint3.getStrokeWidth() + hm.L(3.0f), f), paint3);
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
        uy7 uy7Var = this.e.K0;
        if (uy7Var != null) {
            uy7Var.invalidate();
        }
    }
}
