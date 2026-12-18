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
public final class ec8 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final jm8 d;
    public final vsb e;

    public ec8(vsb vsbVar, Context context, jm8 jm8Var) {
        super(context);
        this.e = vsbVar;
        this.d = jm8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = vsbVar.b1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cm.M(2.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDraw(canvas);
        vsb vsbVar = this.e;
        qyb qybVar = vsbVar.e1;
        Paint paint = vsbVar.c1;
        Paint paint2 = vsbVar.b1;
        Paint paint3 = vsbVar.d1;
        barView = vsbVar.getBarView();
        RectF rectF = cm.P;
        int left = barView.getLeft();
        sb8 sb8Var = vsbVar.a1;
        rectF.set(cm.X1(vsbVar.h1, left, sb8Var.getLeft()), cm.X1(vsbVar.h1, barView.getTop(), sb8Var.getTop()), cm.X1(vsbVar.h1, barView.getRight(), sb8Var.getRight()), cm.X1(vsbVar.h1, barView.getBottom(), sb8Var.getBottom()));
        float X1 = cm.X1(vsbVar.h1, cm.M(32.0f), cm.M(24.0f));
        canvas.drawRoundRect(rectF, X1, X1, vsbVar.i1);
        if (barView.getChildCount() >= 1 && vsbVar.h1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof pa8) {
                childAt = ((pa8) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - vsbVar.h1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = qybVar.a;
                int i2 = vsbVar.D0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = vsbVar.O0;
                    } else if (i2 == 2) {
                        viewGroup = vsbVar.P0;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof pa8) {
                        childAt2 = ((pa8) viewGroup).getColorClickableView();
                    }
                    x = cm.U1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), vsbVar.E0);
                    y = cm.U1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), vsbVar.E0);
                }
                if (sb8Var != null && sb8Var.getChildCount() > 0) {
                    View childAt3 = sb8Var.getChildAt(0);
                    x = cm.U1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (sb8Var.getX() - barView.getLeft()), vsbVar.h1);
                    y = cm.U1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (sb8Var.getY() - barView.getTop()), vsbVar.h1);
                    i = lq2.f(vsbVar.h1, qybVar.a, this.d.b(0));
                }
                if (x != this.a || y != this.b) {
                    this.a = x;
                    this.b = y;
                    paint2.setShader(new SweepGradient(x, y, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - cm.M(0.5f);
                if (sb8Var != null && sb8Var.getChildCount() > 0) {
                    View childAt4 = sb8Var.getChildAt(0);
                    min = cm.U1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - cm.M(2.0f), vsbVar.h1);
                }
                float f = min;
                rectF.set(x - f, y - f, x + f, y + f);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f - cm.M(3.0f);
                if (sb8Var != null && sb8Var.getSelectedColorIndex() != 0) {
                    M = cm.U1(f - cm.M(3.0f), cm.M(2.0f) + f, vsbVar.h1);
                }
                ia8.H1(x, y, M, paint.getColor(), canvas2);
                if (sb8Var != null && sb8Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * vsbVar.h1));
                    canvas2.drawCircle(x, y, le9.e(1.0f, vsbVar.h1, paint3.getStrokeWidth() + cm.M(3.0f), f), paint3);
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
        rb8 rb8Var = this.e.y0;
        if (rb8Var != null) {
            rb8Var.invalidate();
        }
    }
}
