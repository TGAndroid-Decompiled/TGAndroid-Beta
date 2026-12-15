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
public final class k58 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final nf8 d;
    public final rkb e;

    public k58(rkb rkbVar, Context context, nf8 nf8Var) {
        super(context);
        this.e = rkbVar;
        this.d = nf8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = rkbVar.Y0;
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
        rkb rkbVar = this.e;
        cqb cqbVar = rkbVar.b1;
        Paint paint = rkbVar.Z0;
        Paint paint2 = rkbVar.Y0;
        Paint paint3 = rkbVar.a1;
        barView = rkbVar.getBarView();
        RectF rectF = bm.P;
        int left = barView.getLeft();
        y48 y48Var = rkbVar.X0;
        rectF.set(bm.X1(rkbVar.e1, left, y48Var.getLeft()), bm.X1(rkbVar.e1, barView.getTop(), y48Var.getTop()), bm.X1(rkbVar.e1, barView.getRight(), y48Var.getRight()), bm.X1(rkbVar.e1, barView.getBottom(), y48Var.getBottom()));
        float X1 = bm.X1(rkbVar.e1, bm.M(32.0f), bm.M(24.0f));
        canvas.drawRoundRect(rectF, X1, X1, rkbVar.f1);
        if (barView.getChildCount() >= 1 && rkbVar.e1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof v38) {
                childAt = ((v38) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - rkbVar.e1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = cqbVar.a;
                int i2 = rkbVar.A0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = rkbVar.L0;
                    } else if (i2 == 2) {
                        viewGroup = rkbVar.M0;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof v38) {
                        childAt2 = ((v38) viewGroup).getColorClickableView();
                    }
                    x = bm.U1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), rkbVar.B0);
                    y = bm.U1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), rkbVar.B0);
                }
                if (y48Var != null && y48Var.getChildCount() > 0) {
                    View childAt3 = y48Var.getChildAt(0);
                    x = bm.U1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (y48Var.getX() - barView.getLeft()), rkbVar.e1);
                    y = bm.U1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (y48Var.getY() - barView.getTop()), rkbVar.e1);
                    i = hp2.f(rkbVar.e1, cqbVar.a, this.d.b(0));
                }
                if (x != this.a || y != this.b) {
                    this.a = x;
                    this.b = y;
                    paint2.setShader(new SweepGradient(x, y, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - bm.M(0.5f);
                if (y48Var != null && y48Var.getChildCount() > 0) {
                    View childAt4 = y48Var.getChildAt(0);
                    min = bm.U1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - bm.M(2.0f), rkbVar.e1);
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
                if (y48Var != null && y48Var.getSelectedColorIndex() != 0) {
                    M = bm.U1(f - bm.M(3.0f), bm.M(2.0f) + f, rkbVar.e1);
                }
                o38.H1(x, y, M, paint.getColor(), canvas2);
                if (y48Var != null && y48Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * rkbVar.e1));
                    canvas2.drawCircle(x, y, a37.z(1.0f, rkbVar.e1, paint3.getStrokeWidth() + bm.M(3.0f), f), paint3);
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
        x48 x48Var = this.e.v0;
        if (x48Var != null) {
            x48Var.invalidate();
        }
    }
}
