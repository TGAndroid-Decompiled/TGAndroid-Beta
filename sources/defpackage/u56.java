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
public final class u56 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final sm8 d;

    public u56(sm8 sm8Var, Context context) {
        super(context);
        this.d = sm8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = sm8Var.j1;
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
        sm8 sm8Var = this.d;
        vsb vsbVar = sm8Var.m1;
        Paint paint = sm8Var.k1;
        Paint paint2 = sm8Var.j1;
        Paint paint3 = sm8Var.l1;
        barView = sm8Var.getBarView();
        Rect rect = bm.Q;
        int left = barView.getLeft();
        k56 k56Var = sm8Var.i1;
        rect.set(bm.Y1(sm8Var.p1, left, k56Var.getLeft()), bm.Y1(sm8Var.p1, barView.getTop(), k56Var.getTop()), bm.Y1(sm8Var.p1, barView.getRight(), k56Var.getRight()), bm.Y1(sm8Var.p1, barView.getBottom(), k56Var.getBottom()));
        RectF rectF = bm.P;
        rectF.set(rect);
        float Y1 = bm.Y1(sm8Var.p1, bm.M(32.0f), bm.M(24.0f));
        if (sm8Var.I1 != null) {
            rect.inset(-bm.M(4.0f), -bm.M(4.0f));
            sm8Var.I1.s(Y1);
            sm8Var.I1.setBounds(rect);
            sm8Var.I1.draw(canvas);
        } else {
            canvas.drawRoundRect(rectF, Y1, Y1, sm8Var.q1);
        }
        if (barView.getChildCount() >= 1 && sm8Var.p1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof r58) {
                childAt = ((r58) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - sm8Var.p1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = vsbVar.a;
                int i2 = sm8Var.I0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = sm8Var.U0;
                    } else if (i2 == 2) {
                        viewGroup = sm8Var.V0;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof r58) {
                        childAt2 = ((r58) viewGroup).getColorClickableView();
                    }
                    x = bm.V1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), sm8Var.J0);
                    y = bm.V1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), sm8Var.J0);
                }
                if (k56Var != null && k56Var.getChildCount() > 0) {
                    View childAt3 = k56Var.getChildAt(0);
                    x = bm.V1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (k56Var.getX() - barView.getLeft()), sm8Var.p1);
                    y = bm.V1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (k56Var.getY() - barView.getTop()), sm8Var.p1);
                    i = fp2.f(sm8Var.p1, vsbVar.a, sm8Var.x1.b(0));
                }
                float f = x;
                float f2 = y;
                if (f != this.a || f2 != this.b) {
                    this.a = f;
                    this.b = f2;
                    paint2.setShader(new SweepGradient(f, f2, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - bm.M(0.5f);
                if (k56Var != null && k56Var.getChildCount() > 0) {
                    View childAt4 = k56Var.getChildAt(0);
                    min = bm.V1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - bm.M(2.0f), sm8Var.p1);
                }
                float f3 = min;
                rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f3 - bm.M(3.0f);
                if (k56Var != null && k56Var.getSelectedColorIndex() != 0) {
                    M = bm.V1(f3 - bm.M(3.0f), bm.M(2.0f) + f3, sm8Var.p1);
                }
                k58.I1(f, f2, M, paint.getColor(), canvas2);
                if (k56Var != null && k56Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * sm8Var.p1));
                    canvas2.drawCircle(f, f2, j47.z(1.0f, sm8Var.p1, paint3.getStrokeWidth() + bm.M(3.0f), f3), paint3);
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
        t56 t56Var = this.d.E0;
        if (t56Var != null) {
            t56Var.invalidate();
        }
    }
}
