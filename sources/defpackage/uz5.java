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
public final class uz5 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final he8 d;

    public uz5(he8 he8Var, Context context) {
        super(context);
        this.d = he8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = he8Var.r1;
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
        he8 he8Var = this.d;
        yib yibVar = he8Var.u1;
        Paint paint = he8Var.s1;
        Paint paint2 = he8Var.r1;
        Paint paint3 = he8Var.t1;
        barView = he8Var.getBarView();
        Rect rect = gl.Q;
        int left = barView.getLeft();
        tz5 tz5Var = he8Var.q1;
        rect.set(gl.V1(he8Var.x1, left, tz5Var.getLeft()), gl.V1(he8Var.x1, barView.getTop(), tz5Var.getTop()), gl.V1(he8Var.x1, barView.getRight(), tz5Var.getRight()), gl.V1(he8Var.x1, barView.getBottom(), tz5Var.getBottom()));
        RectF rectF = gl.P;
        rectF.set(rect);
        float V1 = gl.V1(he8Var.x1, gl.M(32.0f), gl.M(24.0f));
        if (he8Var.Q1 != null) {
            rect.inset(-gl.M(4.0f), -gl.M(4.0f));
            he8Var.Q1.s(V1);
            he8Var.Q1.setBounds(rect);
            he8Var.Q1.draw(canvas);
        } else {
            canvas.drawRoundRect(rectF, V1, V1, he8Var.y1);
        }
        if (barView.getChildCount() >= 1 && he8Var.x1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof jx7) {
                childAt = ((jx7) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - he8Var.x1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = yibVar.a;
                int i2 = he8Var.R0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = he8Var.d1;
                    } else if (i2 == 2) {
                        viewGroup = he8Var.e1;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof jx7) {
                        childAt2 = ((jx7) viewGroup).getColorClickableView();
                    }
                    x = gl.S1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), he8Var.S0);
                    y = gl.S1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), he8Var.S0);
                }
                if (tz5Var != null && tz5Var.getChildCount() > 0) {
                    View childAt3 = tz5Var.getChildAt(0);
                    x = gl.S1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (tz5Var.getX() - barView.getLeft()), he8Var.x1);
                    y = gl.S1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (tz5Var.getY() - barView.getTop()), he8Var.x1);
                    i = en2.f(he8Var.x1, yibVar.a, he8Var.F1.b(0));
                }
                float f = x;
                float f2 = y;
                if (f != this.a || f2 != this.b) {
                    this.a = f;
                    this.b = f2;
                    paint2.setShader(new SweepGradient(f, f2, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - gl.M(0.5f);
                if (tz5Var != null && tz5Var.getChildCount() > 0) {
                    View childAt4 = tz5Var.getChildAt(0);
                    min = gl.S1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - gl.M(2.0f), he8Var.x1);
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
                if (tz5Var != null && tz5Var.getSelectedColorIndex() != 0) {
                    M = gl.S1(f3 - gl.M(3.0f), gl.M(2.0f) + f3, he8Var.x1);
                }
                cx7.D1(f, f2, M, paint.getColor(), canvas2);
                if (tz5Var != null && tz5Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * he8Var.x1));
                    canvas2.drawCircle(f, f2, uv6.B(1.0f, he8Var.x1, paint3.getStrokeWidth() + gl.M(3.0f), f3), paint3);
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
        yc ycVar = this.d.N0;
        if (ycVar != null) {
            ycVar.invalidate();
        }
    }
}
