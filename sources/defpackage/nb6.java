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
public final class nb6 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final bt8 d;

    public nb6(bt8 bt8Var, Context context) {
        super(context);
        this.d = bt8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = bt8Var.m1;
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
        bt8 bt8Var = this.d;
        l0c l0cVar = bt8Var.p1;
        Paint paint = bt8Var.n1;
        Paint paint2 = bt8Var.m1;
        Paint paint3 = bt8Var.o1;
        barView = bt8Var.getBarView();
        Rect rect = an.Q;
        int left = barView.getLeft();
        db6 db6Var = bt8Var.l1;
        rect.set(an.Y1(bt8Var.s1, left, db6Var.getLeft()), an.Y1(bt8Var.s1, barView.getTop(), db6Var.getTop()), an.Y1(bt8Var.s1, barView.getRight(), db6Var.getRight()), an.Y1(bt8Var.s1, barView.getBottom(), db6Var.getBottom()));
        RectF rectF = an.P;
        rectF.set(rect);
        float Y1 = an.Y1(bt8Var.s1, an.M(32.0f), an.M(24.0f));
        if (bt8Var.L1 != null) {
            rect.inset(-an.M(4.0f), -an.M(4.0f));
            bt8Var.L1.s(Y1);
            bt8Var.L1.setBounds(rect);
            bt8Var.L1.draw(canvas);
        } else {
            canvas.drawRoundRect(rectF, Y1, Y1, bt8Var.t1);
        }
        if (barView.getChildCount() >= 1 && bt8Var.s1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof ac8) {
                childAt = ((ac8) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - bt8Var.s1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = l0cVar.a;
                int i2 = bt8Var.L0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = bt8Var.X0;
                    } else if (i2 == 2) {
                        viewGroup = bt8Var.Y0;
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
                    x = an.V1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), bt8Var.M0);
                    y = an.V1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), bt8Var.M0);
                }
                if (db6Var != null && db6Var.getChildCount() > 0) {
                    View childAt3 = db6Var.getChildAt(0);
                    x = an.V1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (db6Var.getX() - barView.getLeft()), bt8Var.s1);
                    y = an.V1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (db6Var.getY() - barView.getTop()), bt8Var.s1);
                    i = gr2.f(bt8Var.s1, l0cVar.a, bt8Var.A1.b(0));
                }
                float f = x;
                float f2 = y;
                if (f != this.a || f2 != this.b) {
                    this.a = f;
                    this.b = f2;
                    paint2.setShader(new SweepGradient(f, f2, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - an.M(0.5f);
                if (db6Var != null && db6Var.getChildCount() > 0) {
                    View childAt4 = db6Var.getChildAt(0);
                    min = an.V1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - an.M(2.0f), bt8Var.s1);
                }
                float f3 = min;
                rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f3 - an.M(3.0f);
                if (db6Var != null && db6Var.getSelectedColorIndex() != 0) {
                    M = an.V1(f3 - an.M(3.0f), an.M(2.0f) + f3, bt8Var.s1);
                }
                tb8.J1(f, f2, M, paint.getColor(), canvas2);
                if (db6Var != null && db6Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * bt8Var.s1));
                    canvas2.drawCircle(f, f2, de9.d(1.0f, bt8Var.s1, paint3.getStrokeWidth() + an.M(3.0f), f3), paint3);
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
        mb6 mb6Var = this.d.H0;
        if (mb6Var != null) {
            mb6Var.invalidate();
        }
    }
}
