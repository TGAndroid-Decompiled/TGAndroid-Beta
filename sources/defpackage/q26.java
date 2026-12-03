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
public final class q26 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final kh8 d;

    public q26(kh8 kh8Var, Context context) {
        super(context);
        this.d = kh8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = kh8Var.B1;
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
        kh8 kh8Var = this.d;
        emb embVar = kh8Var.E1;
        Paint paint = kh8Var.C1;
        Paint paint2 = kh8Var.B1;
        Paint paint3 = kh8Var.D1;
        barView = kh8Var.getBarView();
        Rect rect = pl.Q;
        int left = barView.getLeft();
        p26 p26Var = kh8Var.A1;
        rect.set(pl.W1(kh8Var.H1, left, p26Var.getLeft()), pl.W1(kh8Var.H1, barView.getTop(), p26Var.getTop()), pl.W1(kh8Var.H1, barView.getRight(), p26Var.getRight()), pl.W1(kh8Var.H1, barView.getBottom(), p26Var.getBottom()));
        RectF rectF = pl.P;
        rectF.set(rect);
        float W1 = pl.W1(kh8Var.H1, pl.M(32.0f), pl.M(24.0f));
        if (kh8Var.a2 != null) {
            rect.inset(-pl.M(4.0f), -pl.M(4.0f));
            kh8Var.a2.s(W1);
            kh8Var.a2.setBounds(rect);
            kh8Var.a2.draw(canvas);
        } else {
            canvas.drawRoundRect(rectF, W1, W1, kh8Var.I1);
        }
        if (barView.getChildCount() >= 1 && kh8Var.H1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof l08) {
                childAt = ((l08) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - kh8Var.H1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = embVar.a;
                int i2 = kh8Var.b1;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = kh8Var.n1;
                    } else if (i2 == 2) {
                        viewGroup = kh8Var.o1;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof l08) {
                        childAt2 = ((l08) viewGroup).getColorClickableView();
                    }
                    x = pl.T1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), kh8Var.c1);
                    y = pl.T1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), kh8Var.c1);
                }
                if (p26Var != null && p26Var.getChildCount() > 0) {
                    View childAt3 = p26Var.getChildAt(0);
                    x = pl.T1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (p26Var.getX() - barView.getLeft()), kh8Var.H1);
                    y = pl.T1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (p26Var.getY() - barView.getTop()), kh8Var.H1);
                    i = mo2.f(kh8Var.H1, embVar.a, kh8Var.P1.b(0));
                }
                float f = x;
                float f2 = y;
                if (f != this.a || f2 != this.b) {
                    this.a = f;
                    this.b = f2;
                    paint2.setShader(new SweepGradient(f, f2, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - pl.M(0.5f);
                if (p26Var != null && p26Var.getChildCount() > 0) {
                    View childAt4 = p26Var.getChildAt(0);
                    min = pl.T1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - pl.M(2.0f), kh8Var.H1);
                }
                float f3 = min;
                rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f3 - pl.M(3.0f);
                if (p26Var != null && p26Var.getSelectedColorIndex() != 0) {
                    M = pl.T1(f3 - pl.M(3.0f), pl.M(2.0f) + f3, kh8Var.H1);
                }
                e08.H1(f, f2, M, paint.getColor(), canvas2);
                if (p26Var != null && p26Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * kh8Var.H1));
                    canvas2.drawCircle(f, f2, x07.z(1.0f, kh8Var.H1, paint3.getStrokeWidth() + pl.M(3.0f), f3), paint3);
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
        hd hdVar = this.d.X0;
        if (hdVar != null) {
            hdVar.invalidate();
        }
    }
}
