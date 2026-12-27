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
public final class bd8 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final rn8 d;
    public final qub e;

    public bd8(qub qubVar, Context context, rn8 rn8Var) {
        super(context);
        this.e = qubVar;
        this.d = rn8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = qubVar.d1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(2.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDraw(canvas);
        qub qubVar = this.e;
        l0c l0cVar = qubVar.g1;
        Paint paint = qubVar.e1;
        Paint paint2 = qubVar.d1;
        Paint paint3 = qubVar.f1;
        barView = qubVar.getBarView();
        RectF rectF = an.P;
        int left = barView.getLeft();
        dd8 dd8Var = qubVar.c1;
        rectF.set(an.Y1(qubVar.j1, left, dd8Var.getLeft()), an.Y1(qubVar.j1, barView.getTop(), dd8Var.getTop()), an.Y1(qubVar.j1, barView.getRight(), dd8Var.getRight()), an.Y1(qubVar.j1, barView.getBottom(), dd8Var.getBottom()));
        float Y1 = an.Y1(qubVar.j1, an.M(32.0f), an.M(24.0f));
        canvas.drawRoundRect(rectF, Y1, Y1, qubVar.k1);
        if (barView.getChildCount() >= 1 && qubVar.j1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof ac8) {
                childAt = ((ac8) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - qubVar.j1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = l0cVar.a;
                int i2 = qubVar.D0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = qubVar.O0;
                    } else if (i2 == 2) {
                        viewGroup = qubVar.P0;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof ac8) {
                        childAt2 = ((ac8) viewGroup).getColorClickableView();
                    }
                    x = an.V1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), qubVar.E0);
                    y = an.V1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), qubVar.E0);
                }
                if (dd8Var != null && dd8Var.getChildCount() > 0) {
                    View childAt3 = dd8Var.getChildAt(0);
                    x = an.V1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (dd8Var.getX() - barView.getLeft()), qubVar.j1);
                    y = an.V1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (dd8Var.getY() - barView.getTop()), qubVar.j1);
                    i = gr2.f(qubVar.j1, l0cVar.a, this.d.b(0));
                }
                if (x != this.a || y != this.b) {
                    this.a = x;
                    this.b = y;
                    paint2.setShader(new SweepGradient(x, y, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - an.M(0.5f);
                if (dd8Var != null && dd8Var.getChildCount() > 0) {
                    View childAt4 = dd8Var.getChildAt(0);
                    min = an.V1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - an.M(2.0f), qubVar.j1);
                }
                float f = min;
                rectF.set(x - f, y - f, x + f, y + f);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f - an.M(3.0f);
                if (dd8Var != null && dd8Var.getSelectedColorIndex() != 0) {
                    M = an.V1(f - an.M(3.0f), an.M(2.0f) + f, qubVar.j1);
                }
                tb8.J1(x, y, M, paint.getColor(), canvas2);
                if (dd8Var != null && dd8Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * qubVar.j1));
                    canvas2.drawCircle(x, y, de9.d(1.0f, qubVar.j1, paint3.getStrokeWidth() + an.M(3.0f), f), paint3);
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
        cd8 cd8Var = this.e.y0;
        if (cd8Var != null) {
            cd8Var.invalidate();
        }
    }
}
