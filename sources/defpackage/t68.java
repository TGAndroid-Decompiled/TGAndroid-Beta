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
public final class t68 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final hh8 d;
    public final bnb e;

    public t68(bnb bnbVar, Context context, hh8 hh8Var) {
        super(context);
        this.e = bnbVar;
        this.d = hh8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = bnbVar.a1;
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
        bnb bnbVar = this.e;
        vsb vsbVar = bnbVar.d1;
        Paint paint = bnbVar.b1;
        Paint paint2 = bnbVar.a1;
        Paint paint3 = bnbVar.c1;
        barView = bnbVar.getBarView();
        RectF rectF = bm.P;
        int left = barView.getLeft();
        v68 v68Var = bnbVar.Z0;
        rectF.set(bm.Y1(bnbVar.g1, left, v68Var.getLeft()), bm.Y1(bnbVar.g1, barView.getTop(), v68Var.getTop()), bm.Y1(bnbVar.g1, barView.getRight(), v68Var.getRight()), bm.Y1(bnbVar.g1, barView.getBottom(), v68Var.getBottom()));
        float Y1 = bm.Y1(bnbVar.g1, bm.M(32.0f), bm.M(24.0f));
        canvas.drawRoundRect(rectF, Y1, Y1, bnbVar.h1);
        if (barView.getChildCount() >= 1 && bnbVar.g1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof r58) {
                childAt = ((r58) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - bnbVar.g1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = vsbVar.a;
                int i2 = bnbVar.A0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = bnbVar.L0;
                    } else if (i2 == 2) {
                        viewGroup = bnbVar.M0;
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
                    x = bm.V1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), bnbVar.B0);
                    y = bm.V1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), bnbVar.B0);
                }
                if (v68Var != null && v68Var.getChildCount() > 0) {
                    View childAt3 = v68Var.getChildAt(0);
                    x = bm.V1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (v68Var.getX() - barView.getLeft()), bnbVar.g1);
                    y = bm.V1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (v68Var.getY() - barView.getTop()), bnbVar.g1);
                    i = fp2.f(bnbVar.g1, vsbVar.a, this.d.b(0));
                }
                if (x != this.a || y != this.b) {
                    this.a = x;
                    this.b = y;
                    paint2.setShader(new SweepGradient(x, y, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - bm.M(0.5f);
                if (v68Var != null && v68Var.getChildCount() > 0) {
                    View childAt4 = v68Var.getChildAt(0);
                    min = bm.V1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - bm.M(2.0f), bnbVar.g1);
                }
                float f = min;
                rectF.set(x - f, y - f, x + f, y + f);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f - bm.M(3.0f);
                if (v68Var != null && v68Var.getSelectedColorIndex() != 0) {
                    M = bm.V1(f - bm.M(3.0f), bm.M(2.0f) + f, bnbVar.g1);
                }
                k58.I1(x, y, M, paint.getColor(), canvas2);
                if (v68Var != null && v68Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * bnbVar.g1));
                    canvas2.drawCircle(x, y, j47.z(1.0f, bnbVar.g1, paint3.getStrokeWidth() + bm.M(3.0f), f), paint3);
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
        u68 u68Var = this.e.v0;
        if (u68Var != null) {
            u68Var.invalidate();
        }
    }
}
