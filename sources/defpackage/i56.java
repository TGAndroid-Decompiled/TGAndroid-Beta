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
public final class i56 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final bl8 d;

    public i56(bl8 bl8Var, Context context) {
        super(context);
        this.d = bl8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = bl8Var.i1;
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
        bl8 bl8Var = this.d;
        pqb pqbVar = bl8Var.l1;
        Paint paint = bl8Var.j1;
        Paint paint2 = bl8Var.i1;
        Paint paint3 = bl8Var.k1;
        barView = bl8Var.getBarView();
        Rect rect = bm.Q;
        int left = barView.getLeft();
        h56 h56Var = bl8Var.h1;
        rect.set(bm.X1(bl8Var.o1, left, h56Var.getLeft()), bm.X1(bl8Var.o1, barView.getTop(), h56Var.getTop()), bm.X1(bl8Var.o1, barView.getRight(), h56Var.getRight()), bm.X1(bl8Var.o1, barView.getBottom(), h56Var.getBottom()));
        RectF rectF = bm.P;
        rectF.set(rect);
        float X1 = bm.X1(bl8Var.o1, bm.M(32.0f), bm.M(24.0f));
        if (bl8Var.H1 != null) {
            rect.inset(-bm.M(4.0f), -bm.M(4.0f));
            bl8Var.H1.s(X1);
            bl8Var.H1.setBounds(rect);
            bl8Var.H1.draw(canvas);
        } else {
            canvas.drawRoundRect(rectF, X1, X1, bl8Var.p1);
        }
        if (barView.getChildCount() >= 1 && bl8Var.o1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof c48) {
                childAt = ((c48) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - bl8Var.o1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = pqbVar.a;
                int i2 = bl8Var.I0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = bl8Var.U0;
                    } else if (i2 == 2) {
                        viewGroup = bl8Var.V0;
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
                    x = bm.U1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), bl8Var.J0);
                    y = bm.U1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), bl8Var.J0);
                }
                if (h56Var != null && h56Var.getChildCount() > 0) {
                    View childAt3 = h56Var.getChildAt(0);
                    x = bm.U1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (h56Var.getX() - barView.getLeft()), bl8Var.o1);
                    y = bm.U1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (h56Var.getY() - barView.getTop()), bl8Var.o1);
                    i = hp2.f(bl8Var.o1, pqbVar.a, bl8Var.w1.b(0));
                }
                float f = x;
                float f2 = y;
                if (f != this.a || f2 != this.b) {
                    this.a = f;
                    this.b = f2;
                    paint2.setShader(new SweepGradient(f, f2, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - bm.M(0.5f);
                if (h56Var != null && h56Var.getChildCount() > 0) {
                    View childAt4 = h56Var.getChildAt(0);
                    min = bm.U1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - bm.M(2.0f), bl8Var.o1);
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
                if (h56Var != null && h56Var.getSelectedColorIndex() != 0) {
                    M = bm.U1(f3 - bm.M(3.0f), bm.M(2.0f) + f3, bl8Var.o1);
                }
                v38.H1(f, f2, M, paint.getColor(), canvas2);
                if (h56Var != null && h56Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * bl8Var.o1));
                    canvas2.drawCircle(f, f2, g37.z(1.0f, bl8Var.o1, paint3.getStrokeWidth() + bm.M(3.0f), f3), paint3);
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
