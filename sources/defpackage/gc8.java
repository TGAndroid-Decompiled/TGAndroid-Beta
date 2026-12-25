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
public final class gc8 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final vm8 d;
    public final ytb e;

    public gc8(ytb ytbVar, Context context, vm8 vm8Var) {
        super(context);
        this.e = ytbVar;
        this.d = vm8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = ytbVar.d1;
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
        ytb ytbVar = this.e;
        lzb lzbVar = ytbVar.g1;
        Paint paint = ytbVar.e1;
        Paint paint2 = ytbVar.d1;
        Paint paint3 = ytbVar.f1;
        barView = ytbVar.getBarView();
        RectF rectF = cn.P;
        int left = barView.getLeft();
        ic8 ic8Var = ytbVar.c1;
        rectF.set(cn.Y1(ytbVar.j1, left, ic8Var.getLeft()), cn.Y1(ytbVar.j1, barView.getTop(), ic8Var.getTop()), cn.Y1(ytbVar.j1, barView.getRight(), ic8Var.getRight()), cn.Y1(ytbVar.j1, barView.getBottom(), ic8Var.getBottom()));
        float Y1 = cn.Y1(ytbVar.j1, cn.M(32.0f), cn.M(24.0f));
        canvas.drawRoundRect(rectF, Y1, Y1, ytbVar.k1);
        if (barView.getChildCount() >= 1 && ytbVar.j1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof fb8) {
                childAt = ((fb8) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - ytbVar.j1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = lzbVar.a;
                int i2 = ytbVar.D0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = ytbVar.O0;
                    } else if (i2 == 2) {
                        viewGroup = ytbVar.P0;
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
                    x = cn.V1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), ytbVar.E0);
                    y = cn.V1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), ytbVar.E0);
                }
                if (ic8Var != null && ic8Var.getChildCount() > 0) {
                    View childAt3 = ic8Var.getChildAt(0);
                    x = cn.V1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (ic8Var.getX() - barView.getLeft()), ytbVar.j1);
                    y = cn.V1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (ic8Var.getY() - barView.getTop()), ytbVar.j1);
                    i = mr2.f(ytbVar.j1, lzbVar.a, this.d.b(0));
                }
                if (x != this.a || y != this.b) {
                    this.a = x;
                    this.b = y;
                    paint2.setShader(new SweepGradient(x, y, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - cn.M(0.5f);
                if (ic8Var != null && ic8Var.getChildCount() > 0) {
                    View childAt4 = ic8Var.getChildAt(0);
                    min = cn.V1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - cn.M(2.0f), ytbVar.j1);
                }
                float f = min;
                rectF.set(x - f, y - f, x + f, y + f);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f - cn.M(3.0f);
                if (ic8Var != null && ic8Var.getSelectedColorIndex() != 0) {
                    M = cn.V1(f - cn.M(3.0f), cn.M(2.0f) + f, ytbVar.j1);
                }
                ya8.J1(x, y, M, paint.getColor(), canvas2);
                if (ic8Var != null && ic8Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * ytbVar.j1));
                    canvas2.drawCircle(x, y, hd9.d(1.0f, ytbVar.j1, paint3.getStrokeWidth() + cn.M(3.0f), f), paint3);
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
        hc8 hc8Var = this.e.y0;
        if (hc8Var != null) {
            hc8Var.invalidate();
        }
    }
}
