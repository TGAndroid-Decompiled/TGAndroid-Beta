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
public final class p28 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final jc8 d;
    public final sdb e;

    public p28(sdb sdbVar, Context context, jc8 jc8Var) {
        super(context);
        this.e = sdbVar;
        this.d = jc8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = sdbVar.d1;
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
        sdb sdbVar = this.e;
        kjb kjbVar = sdbVar.g1;
        Paint paint = sdbVar.e1;
        Paint paint2 = sdbVar.d1;
        Paint paint3 = sdbVar.f1;
        barView = sdbVar.getBarView();
        RectF rectF = pm.P;
        int left = barView.getLeft();
        r28 r28Var = sdbVar.c1;
        rectF.set(pm.Y1(sdbVar.j1, left, r28Var.getLeft()), pm.Y1(sdbVar.j1, barView.getTop(), r28Var.getTop()), pm.Y1(sdbVar.j1, barView.getRight(), r28Var.getRight()), pm.Y1(sdbVar.j1, barView.getBottom(), r28Var.getBottom()));
        float Y1 = pm.Y1(sdbVar.j1, pm.M(32.0f), pm.M(24.0f));
        canvas.drawRoundRect(rectF, Y1, Y1, sdbVar.k1);
        if (barView.getChildCount() >= 1 && sdbVar.j1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof p18) {
                childAt = ((p18) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - sdbVar.j1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = kjbVar.a;
                int i2 = sdbVar.D0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = sdbVar.O0;
                    } else if (i2 == 2) {
                        viewGroup = sdbVar.P0;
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
                    x = pm.V1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), sdbVar.E0);
                    y = pm.V1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), sdbVar.E0);
                }
                if (r28Var != null && r28Var.getChildCount() > 0) {
                    View childAt3 = r28Var.getChildAt(0);
                    x = pm.V1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (r28Var.getX() - barView.getLeft()), sdbVar.j1);
                    y = pm.V1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (r28Var.getY() - barView.getTop()), sdbVar.j1);
                    i = en2.f(sdbVar.j1, kjbVar.a, this.d.b(0));
                }
                if (x != this.a || y != this.b) {
                    this.a = x;
                    this.b = y;
                    paint2.setShader(new SweepGradient(x, y, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - pm.M(0.5f);
                if (r28Var != null && r28Var.getChildCount() > 0) {
                    View childAt4 = r28Var.getChildAt(0);
                    min = pm.V1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - pm.M(2.0f), sdbVar.j1);
                }
                float f = min;
                rectF.set(x - f, y - f, x + f, y + f);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f - pm.M(3.0f);
                if (r28Var != null && r28Var.getSelectedColorIndex() != 0) {
                    M = pm.V1(f - pm.M(3.0f), pm.M(2.0f) + f, sdbVar.j1);
                }
                i18.J1(x, y, M, paint.getColor(), canvas2);
                if (r28Var != null && r28Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * sdbVar.j1));
                    canvas2.drawCircle(x, y, dd8.u(1.0f, sdbVar.j1, paint3.getStrokeWidth() + pm.M(3.0f), f), paint3);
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
        q28 q28Var = this.e.y0;
        if (q28Var != null) {
            q28Var.invalidate();
        }
    }
}
