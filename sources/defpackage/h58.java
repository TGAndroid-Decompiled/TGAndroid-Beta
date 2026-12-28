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
public final class h58 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final nf8 d;
    public final bjb e;

    public h58(bjb bjbVar, Context context, nf8 nf8Var) {
        super(context);
        this.e = bjbVar;
        this.d = nf8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = bjbVar.d1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(2.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDraw(canvas);
        bjb bjbVar = this.e;
        nob nobVar = bjbVar.g1;
        Paint paint = bjbVar.e1;
        Paint paint2 = bjbVar.d1;
        Paint paint3 = bjbVar.f1;
        barView = bjbVar.getBarView();
        RectF rectF = nm.P;
        int left = barView.getLeft();
        j58 j58Var = bjbVar.c1;
        rectF.set(nm.Y1(bjbVar.j1, left, j58Var.getLeft()), nm.Y1(bjbVar.j1, barView.getTop(), j58Var.getTop()), nm.Y1(bjbVar.j1, barView.getRight(), j58Var.getRight()), nm.Y1(bjbVar.j1, barView.getBottom(), j58Var.getBottom()));
        float Y1 = nm.Y1(bjbVar.j1, nm.M(32.0f), nm.M(24.0f));
        canvas.drawRoundRect(rectF, Y1, Y1, bjbVar.k1);
        if (barView.getChildCount() >= 1 && bjbVar.j1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof g48) {
                childAt = ((g48) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - bjbVar.j1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = nobVar.a;
                int i2 = bjbVar.D0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = bjbVar.O0;
                    } else if (i2 == 2) {
                        viewGroup = bjbVar.P0;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof g48) {
                        childAt2 = ((g48) viewGroup).getColorClickableView();
                    }
                    x = nm.V1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), bjbVar.E0);
                    y = nm.V1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), bjbVar.E0);
                }
                if (j58Var != null && j58Var.getChildCount() > 0) {
                    View childAt3 = j58Var.getChildAt(0);
                    x = nm.V1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (j58Var.getX() - barView.getLeft()), bjbVar.j1);
                    y = nm.V1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (j58Var.getY() - barView.getTop()), bjbVar.j1);
                    i = ro2.f(bjbVar.j1, nobVar.a, this.d.b(0));
                }
                if (x != this.a || y != this.b) {
                    this.a = x;
                    this.b = y;
                    paint2.setShader(new SweepGradient(x, y, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - nm.M(0.5f);
                if (j58Var != null && j58Var.getChildCount() > 0) {
                    View childAt4 = j58Var.getChildAt(0);
                    min = nm.V1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - nm.M(2.0f), bjbVar.j1);
                }
                float f = min;
                rectF.set(x - f, y - f, x + f, y + f);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f - nm.M(3.0f);
                if (j58Var != null && j58Var.getSelectedColorIndex() != 0) {
                    M = nm.V1(f - nm.M(3.0f), nm.M(2.0f) + f, bjbVar.j1);
                }
                z38.J1(x, y, M, paint.getColor(), canvas2);
                if (j58Var != null && j58Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * bjbVar.j1));
                    canvas2.drawCircle(x, y, g59.d(1.0f, bjbVar.j1, paint3.getStrokeWidth() + nm.M(3.0f), f), paint3);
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
        i58 i58Var = this.e.y0;
        if (i58Var != null) {
            i58Var.invalidate();
        }
    }
}
