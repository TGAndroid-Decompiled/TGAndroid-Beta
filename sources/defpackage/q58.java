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
public final class q58 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final tf8 d;
    public final dlb e;

    public q58(dlb dlbVar, Context context, tf8 tf8Var) {
        super(context);
        this.e = dlbVar;
        this.d = tf8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = dlbVar.Y0;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(2.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDraw(canvas);
        dlb dlbVar = this.e;
        pqb pqbVar = dlbVar.b1;
        Paint paint = dlbVar.Z0;
        Paint paint2 = dlbVar.Y0;
        Paint paint3 = dlbVar.a1;
        barView = dlbVar.getBarView();
        RectF rectF = bm.P;
        int left = barView.getLeft();
        e58 e58Var = dlbVar.X0;
        rectF.set(bm.X1(dlbVar.e1, left, e58Var.getLeft()), bm.X1(dlbVar.e1, barView.getTop(), e58Var.getTop()), bm.X1(dlbVar.e1, barView.getRight(), e58Var.getRight()), bm.X1(dlbVar.e1, barView.getBottom(), e58Var.getBottom()));
        float X1 = bm.X1(dlbVar.e1, bm.M(32.0f), bm.M(24.0f));
        canvas.drawRoundRect(rectF, X1, X1, dlbVar.f1);
        if (barView.getChildCount() >= 1 && dlbVar.e1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof c48) {
                childAt = ((c48) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - dlbVar.e1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = pqbVar.a;
                int i2 = dlbVar.A0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = dlbVar.L0;
                    } else if (i2 == 2) {
                        viewGroup = dlbVar.M0;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof c48) {
                        childAt2 = ((c48) viewGroup).getColorClickableView();
                    }
                    x = bm.U1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), dlbVar.B0);
                    y = bm.U1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), dlbVar.B0);
                }
                if (e58Var != null && e58Var.getChildCount() > 0) {
                    View childAt3 = e58Var.getChildAt(0);
                    x = bm.U1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (e58Var.getX() - barView.getLeft()), dlbVar.e1);
                    y = bm.U1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (e58Var.getY() - barView.getTop()), dlbVar.e1);
                    i = hp2.f(dlbVar.e1, pqbVar.a, this.d.b(0));
                }
                if (x != this.a || y != this.b) {
                    this.a = x;
                    this.b = y;
                    paint2.setShader(new SweepGradient(x, y, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - bm.M(0.5f);
                if (e58Var != null && e58Var.getChildCount() > 0) {
                    View childAt4 = e58Var.getChildAt(0);
                    min = bm.U1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - bm.M(2.0f), dlbVar.e1);
                }
                float f = min;
                rectF.set(x - f, y - f, x + f, y + f);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f - bm.M(3.0f);
                if (e58Var != null && e58Var.getSelectedColorIndex() != 0) {
                    M = bm.U1(f - bm.M(3.0f), bm.M(2.0f) + f, dlbVar.e1);
                }
                v38.H1(x, y, M, paint.getColor(), canvas2);
                if (e58Var != null && e58Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * dlbVar.e1));
                    canvas2.drawCircle(x, y, g37.z(1.0f, dlbVar.e1, paint3.getStrokeWidth() + bm.M(3.0f), f), paint3);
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
        d58 d58Var = this.e.v0;
        if (d58Var != null) {
            d58Var.invalidate();
        }
    }
}
