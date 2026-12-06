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
public final class m38 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final pd8 d;
    public final oib e;

    public m38(oib oibVar, Context context, pd8 pd8Var) {
        super(context);
        this.e = oibVar;
        this.d = pd8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = oibVar.X0;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ul.M(2.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDraw(canvas);
        oib oibVar = this.e;
        znb znbVar = oibVar.a1;
        Paint paint = oibVar.Y0;
        Paint paint2 = oibVar.X0;
        Paint paint3 = oibVar.Z0;
        barView = oibVar.getBarView();
        RectF rectF = ul.P;
        int left = barView.getLeft();
        a38 a38Var = oibVar.W0;
        rectF.set(ul.W1(oibVar.d1, left, a38Var.getLeft()), ul.W1(oibVar.d1, barView.getTop(), a38Var.getTop()), ul.W1(oibVar.d1, barView.getRight(), a38Var.getRight()), ul.W1(oibVar.d1, barView.getBottom(), a38Var.getBottom()));
        float W1 = ul.W1(oibVar.d1, ul.M(32.0f), ul.M(24.0f));
        canvas.drawRoundRect(rectF, W1, W1, oibVar.e1);
        if (barView.getChildCount() >= 1 && oibVar.d1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof z18) {
                childAt = ((z18) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - oibVar.d1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = znbVar.a;
                int i2 = oibVar.z0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = oibVar.K0;
                    } else if (i2 == 2) {
                        viewGroup = oibVar.L0;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof z18) {
                        childAt2 = ((z18) viewGroup).getColorClickableView();
                    }
                    x = ul.T1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), oibVar.A0);
                    y = ul.T1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), oibVar.A0);
                }
                if (a38Var != null && a38Var.getChildCount() > 0) {
                    View childAt3 = a38Var.getChildAt(0);
                    x = ul.T1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (a38Var.getX() - barView.getLeft()), oibVar.d1);
                    y = ul.T1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (a38Var.getY() - barView.getTop()), oibVar.d1);
                    i = qo2.f(oibVar.d1, znbVar.a, this.d.b(0));
                }
                if (x != this.a || y != this.b) {
                    this.a = x;
                    this.b = y;
                    paint2.setShader(new SweepGradient(x, y, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - ul.M(0.5f);
                if (a38Var != null && a38Var.getChildCount() > 0) {
                    View childAt4 = a38Var.getChildAt(0);
                    min = ul.T1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - ul.M(2.0f), oibVar.d1);
                }
                float f = min;
                rectF.set(x - f, y - f, x + f, y + f);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f - ul.M(3.0f);
                if (a38Var != null && a38Var.getSelectedColorIndex() != 0) {
                    M = ul.T1(f - ul.M(3.0f), ul.M(2.0f) + f, oibVar.d1);
                }
                s18.H1(x, y, M, paint.getColor(), canvas2);
                if (a38Var != null && a38Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * oibVar.d1));
                    canvas2.drawCircle(x, y, ez6.B(1.0f, oibVar.d1, paint3.getStrokeWidth() + ul.M(3.0f), f), paint3);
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
        z28 z28Var = this.e.u0;
        if (z28Var != null) {
            z28Var.invalidate();
        }
    }
}
