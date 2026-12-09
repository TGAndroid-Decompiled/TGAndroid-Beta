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
public final class t48 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final ue8 d;
    public final kjb e;

    public t48(kjb kjbVar, Context context, ue8 ue8Var) {
        super(context);
        this.e = kjbVar;
        this.d = ue8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = kjbVar.X0;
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
        kjb kjbVar = this.e;
        vob vobVar = kjbVar.a1;
        Paint paint = kjbVar.Y0;
        Paint paint2 = kjbVar.X0;
        Paint paint3 = kjbVar.Z0;
        barView = kjbVar.getBarView();
        RectF rectF = bm.P;
        int left = barView.getLeft();
        h48 h48Var = kjbVar.W0;
        rectF.set(bm.X1(kjbVar.d1, left, h48Var.getLeft()), bm.X1(kjbVar.d1, barView.getTop(), h48Var.getTop()), bm.X1(kjbVar.d1, barView.getRight(), h48Var.getRight()), bm.X1(kjbVar.d1, barView.getBottom(), h48Var.getBottom()));
        float X1 = bm.X1(kjbVar.d1, bm.M(32.0f), bm.M(24.0f));
        canvas.drawRoundRect(rectF, X1, X1, kjbVar.e1);
        if (barView.getChildCount() >= 1 && kjbVar.d1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof f38) {
                childAt = ((f38) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - kjbVar.d1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = vobVar.a;
                int i2 = kjbVar.z0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = kjbVar.K0;
                    } else if (i2 == 2) {
                        viewGroup = kjbVar.L0;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof f38) {
                        childAt2 = ((f38) viewGroup).getColorClickableView();
                    }
                    x = bm.U1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), kjbVar.A0);
                    y = bm.U1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), kjbVar.A0);
                }
                if (h48Var != null && h48Var.getChildCount() > 0) {
                    View childAt3 = h48Var.getChildAt(0);
                    x = bm.U1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (h48Var.getX() - barView.getLeft()), kjbVar.d1);
                    y = bm.U1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (h48Var.getY() - barView.getTop()), kjbVar.d1);
                    i = vo2.f(kjbVar.d1, vobVar.a, this.d.b(0));
                }
                if (x != this.a || y != this.b) {
                    this.a = x;
                    this.b = y;
                    paint2.setShader(new SweepGradient(x, y, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - bm.M(0.5f);
                if (h48Var != null && h48Var.getChildCount() > 0) {
                    View childAt4 = h48Var.getChildAt(0);
                    min = bm.U1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - bm.M(2.0f), kjbVar.d1);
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
                if (h48Var != null && h48Var.getSelectedColorIndex() != 0) {
                    M = bm.U1(f - bm.M(3.0f), bm.M(2.0f) + f, kjbVar.d1);
                }
                y28.H1(x, y, M, paint.getColor(), canvas2);
                if (h48Var != null && h48Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * kjbVar.d1));
                    canvas2.drawCircle(x, y, j07.B(1.0f, kjbVar.d1, paint3.getStrokeWidth() + bm.M(3.0f), f), paint3);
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
        g48 g48Var = this.e.u0;
        if (g48Var != null) {
            g48Var.invalidate();
        }
    }
}
