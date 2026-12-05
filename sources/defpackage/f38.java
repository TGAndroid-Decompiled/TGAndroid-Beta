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
public final class f38 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final id8 d;
    public final fib e;

    public f38(fib fibVar, Context context, id8 id8Var) {
        super(context);
        this.e = fibVar;
        this.d = id8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = fibVar.r1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.M(2.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDraw(canvas);
        fib fibVar = this.e;
        rnb rnbVar = fibVar.u1;
        Paint paint = fibVar.s1;
        Paint paint2 = fibVar.r1;
        Paint paint3 = fibVar.t1;
        barView = fibVar.getBarView();
        RectF rectF = pl.P;
        int left = barView.getLeft();
        t28 t28Var = fibVar.q1;
        rectF.set(pl.W1(fibVar.x1, left, t28Var.getLeft()), pl.W1(fibVar.x1, barView.getTop(), t28Var.getTop()), pl.W1(fibVar.x1, barView.getRight(), t28Var.getRight()), pl.W1(fibVar.x1, barView.getBottom(), t28Var.getBottom()));
        float W1 = pl.W1(fibVar.x1, pl.M(32.0f), pl.M(24.0f));
        canvas.drawRoundRect(rectF, W1, W1, fibVar.y1);
        if (barView.getChildCount() >= 1 && fibVar.x1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof s18) {
                childAt = ((s18) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - fibVar.x1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = rnbVar.a;
                int i2 = fibVar.T0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = fibVar.e1;
                    } else if (i2 == 2) {
                        viewGroup = fibVar.f1;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof s18) {
                        childAt2 = ((s18) viewGroup).getColorClickableView();
                    }
                    x = pl.T1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), fibVar.U0);
                    y = pl.T1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), fibVar.U0);
                }
                if (t28Var != null && t28Var.getChildCount() > 0) {
                    View childAt3 = t28Var.getChildAt(0);
                    x = pl.T1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (t28Var.getX() - barView.getLeft()), fibVar.x1);
                    y = pl.T1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (t28Var.getY() - barView.getTop()), fibVar.x1);
                    i = mo2.f(fibVar.x1, rnbVar.a, this.d.b(0));
                }
                if (x != this.a || y != this.b) {
                    this.a = x;
                    this.b = y;
                    paint2.setShader(new SweepGradient(x, y, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - pl.M(0.5f);
                if (t28Var != null && t28Var.getChildCount() > 0) {
                    View childAt4 = t28Var.getChildAt(0);
                    min = pl.T1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - pl.M(2.0f), fibVar.x1);
                }
                float f = min;
                rectF.set(x - f, y - f, x + f, y + f);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f - pl.M(3.0f);
                if (t28Var != null && t28Var.getSelectedColorIndex() != 0) {
                    M = pl.T1(f - pl.M(3.0f), pl.M(2.0f) + f, fibVar.x1);
                }
                l18.G1(x, y, M, paint.getColor(), canvas2);
                if (t28Var != null && t28Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * fibVar.x1));
                    canvas2.drawCircle(x, y, wx6.B(1.0f, fibVar.x1, paint3.getStrokeWidth() + pl.M(3.0f), f), paint3);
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
        s28 s28Var = this.e.O0;
        if (s28Var != null) {
            s28Var.invalidate();
        }
    }
}
