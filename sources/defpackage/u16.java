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
public final class u16 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final ug8 d;

    public u16(ug8 ug8Var, Context context) {
        super(context);
        this.d = ug8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = ug8Var.x1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(2.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDraw(canvas);
        ug8 ug8Var = this.d;
        llb llbVar = ug8Var.A1;
        Paint paint = ug8Var.y1;
        Paint paint2 = ug8Var.x1;
        Paint paint3 = ug8Var.z1;
        barView = ug8Var.getBarView();
        Rect rect = gl.Q;
        int left = barView.getLeft();
        t16 t16Var = ug8Var.w1;
        rect.set(gl.V1(ug8Var.D1, left, t16Var.getLeft()), gl.V1(ug8Var.D1, barView.getTop(), t16Var.getTop()), gl.V1(ug8Var.D1, barView.getRight(), t16Var.getRight()), gl.V1(ug8Var.D1, barView.getBottom(), t16Var.getBottom()));
        RectF rectF = gl.P;
        rectF.set(rect);
        float V1 = gl.V1(ug8Var.D1, gl.M(32.0f), gl.M(24.0f));
        if (ug8Var.W1 != null) {
            rect.inset(-gl.M(4.0f), -gl.M(4.0f));
            ug8Var.W1.s(V1);
            ug8Var.W1.setBounds(rect);
            ug8Var.W1.draw(canvas);
        } else {
            canvas.drawRoundRect(rectF, V1, V1, ug8Var.E1);
        }
        if (barView.getChildCount() >= 1 && ug8Var.D1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof vz7) {
                childAt = ((vz7) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - ug8Var.D1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = llbVar.a;
                int i2 = ug8Var.X0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = ug8Var.j1;
                    } else if (i2 == 2) {
                        viewGroup = ug8Var.k1;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof vz7) {
                        childAt2 = ((vz7) viewGroup).getColorClickableView();
                    }
                    x = gl.S1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), ug8Var.Y0);
                    y = gl.S1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), ug8Var.Y0);
                }
                if (t16Var != null && t16Var.getChildCount() > 0) {
                    View childAt3 = t16Var.getChildAt(0);
                    x = gl.S1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (t16Var.getX() - barView.getLeft()), ug8Var.D1);
                    y = gl.S1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (t16Var.getY() - barView.getTop()), ug8Var.D1);
                    i = yn2.f(ug8Var.D1, llbVar.a, ug8Var.L1.b(0));
                }
                float f = x;
                float f2 = y;
                if (f != this.a || f2 != this.b) {
                    this.a = f;
                    this.b = f2;
                    paint2.setShader(new SweepGradient(f, f2, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - gl.M(0.5f);
                if (t16Var != null && t16Var.getChildCount() > 0) {
                    View childAt4 = t16Var.getChildAt(0);
                    min = gl.S1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - gl.M(2.0f), ug8Var.D1);
                }
                float f3 = min;
                rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f3 - gl.M(3.0f);
                if (t16Var != null && t16Var.getSelectedColorIndex() != 0) {
                    M = gl.S1(f3 - gl.M(3.0f), gl.M(2.0f) + f3, ug8Var.D1);
                }
                oz7.G1(f, f2, M, paint.getColor(), canvas2);
                if (t16Var != null && t16Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * ug8Var.D1));
                    canvas2.drawCircle(f, f2, rw6.B(1.0f, ug8Var.D1, paint3.getStrokeWidth() + gl.M(3.0f), f3), paint3);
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
        yc ycVar = this.d.T0;
        if (ycVar != null) {
            ycVar.invalidate();
        }
    }
}
