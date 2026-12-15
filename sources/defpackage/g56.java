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
public final class g56 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final zk8 d;

    public g56(zk8 zk8Var, Context context) {
        super(context);
        this.d = zk8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = zk8Var.i1;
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
        zk8 zk8Var = this.d;
        nqb nqbVar = zk8Var.l1;
        Paint paint = zk8Var.j1;
        Paint paint2 = zk8Var.i1;
        Paint paint3 = zk8Var.k1;
        barView = zk8Var.getBarView();
        Rect rect = bm.Q;
        int left = barView.getLeft();
        f56 f56Var = zk8Var.h1;
        rect.set(bm.X1(zk8Var.o1, left, f56Var.getLeft()), bm.X1(zk8Var.o1, barView.getTop(), f56Var.getTop()), bm.X1(zk8Var.o1, barView.getRight(), f56Var.getRight()), bm.X1(zk8Var.o1, barView.getBottom(), f56Var.getBottom()));
        RectF rectF = bm.P;
        rectF.set(rect);
        float X1 = bm.X1(zk8Var.o1, bm.M(32.0f), bm.M(24.0f));
        if (zk8Var.H1 != null) {
            rect.inset(-bm.M(4.0f), -bm.M(4.0f));
            zk8Var.H1.s(X1);
            zk8Var.H1.setBounds(rect);
            zk8Var.H1.draw(canvas);
        } else {
            canvas.drawRoundRect(rectF, X1, X1, zk8Var.p1);
        }
        if (barView.getChildCount() >= 1 && zk8Var.o1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof a48) {
                childAt = ((a48) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - zk8Var.o1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = nqbVar.a;
                int i2 = zk8Var.I0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = zk8Var.U0;
                    } else if (i2 == 2) {
                        viewGroup = zk8Var.V0;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof a48) {
                        childAt2 = ((a48) viewGroup).getColorClickableView();
                    }
                    x = bm.U1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), zk8Var.J0);
                    y = bm.U1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), zk8Var.J0);
                }
                if (f56Var != null && f56Var.getChildCount() > 0) {
                    View childAt3 = f56Var.getChildAt(0);
                    x = bm.U1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (f56Var.getX() - barView.getLeft()), zk8Var.o1);
                    y = bm.U1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (f56Var.getY() - barView.getTop()), zk8Var.o1);
                    i = hp2.f(zk8Var.o1, nqbVar.a, zk8Var.w1.b(0));
                }
                float f = x;
                float f2 = y;
                if (f != this.a || f2 != this.b) {
                    this.a = f;
                    this.b = f2;
                    paint2.setShader(new SweepGradient(f, f2, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - bm.M(0.5f);
                if (f56Var != null && f56Var.getChildCount() > 0) {
                    View childAt4 = f56Var.getChildAt(0);
                    min = bm.U1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - bm.M(2.0f), zk8Var.o1);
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
                if (f56Var != null && f56Var.getSelectedColorIndex() != 0) {
                    M = bm.U1(f3 - bm.M(3.0f), bm.M(2.0f) + f3, zk8Var.o1);
                }
                t38.H1(f, f2, M, paint.getColor(), canvas2);
                if (f56Var != null && f56Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * zk8Var.o1));
                    canvas2.drawCircle(f, f2, e37.z(1.0f, zk8Var.o1, paint3.getStrokeWidth() + bm.M(3.0f), f3), paint3);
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
        kd kdVar = this.d.E0;
        if (kdVar != null) {
            kdVar.invalidate();
        }
    }
}
