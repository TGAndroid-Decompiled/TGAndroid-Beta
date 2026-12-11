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
public final class h48 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final le8 d;
    public final fjb e;

    public h48(fjb fjbVar, Context context, le8 le8Var) {
        super(context);
        this.e = fjbVar;
        this.d = le8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = fjbVar.X0;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(am.M(2.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDraw(canvas);
        fjb fjbVar = this.e;
        rob robVar = fjbVar.a1;
        Paint paint = fjbVar.Y0;
        Paint paint2 = fjbVar.X0;
        Paint paint3 = fjbVar.Z0;
        barView = fjbVar.getBarView();
        RectF rectF = am.P;
        int left = barView.getLeft();
        v38 v38Var = fjbVar.W0;
        rectF.set(am.X1(fjbVar.d1, left, v38Var.getLeft()), am.X1(fjbVar.d1, barView.getTop(), v38Var.getTop()), am.X1(fjbVar.d1, barView.getRight(), v38Var.getRight()), am.X1(fjbVar.d1, barView.getBottom(), v38Var.getBottom()));
        float X1 = am.X1(fjbVar.d1, am.M(32.0f), am.M(24.0f));
        canvas.drawRoundRect(rectF, X1, X1, fjbVar.e1);
        if (barView.getChildCount() >= 1 && fjbVar.d1 != 1.0f) {
            canvas.save();
            canvas.translate(barView.getLeft(), barView.getTop());
            View childAt = barView.getChildAt(0);
            if (barView instanceof t28) {
                childAt = ((t28) barView).getColorClickableView();
            }
            if (childAt.getAlpha() != 0.0f) {
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
                paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - fjbVar.d1) * 255.0f));
                int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
                int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
                float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
                float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
                int i = robVar.a;
                int i2 = fjbVar.z0;
                View view = childAt;
                if (i2 != -1) {
                    if (i2 == 0) {
                        viewGroup = fjbVar.K0;
                    } else if (i2 == 2) {
                        viewGroup = fjbVar.L0;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup == null) {
                        viewGroup2 = barView;
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    View childAt2 = viewGroup2.getChildAt(0);
                    if (viewGroup instanceof t28) {
                        childAt2 = ((t28) viewGroup).getColorClickableView();
                    }
                    x = am.U1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), fjbVar.A0);
                    y = am.U1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), fjbVar.A0);
                }
                if (v38Var != null && v38Var.getChildCount() > 0) {
                    View childAt3 = v38Var.getChildAt(0);
                    x = am.U1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (v38Var.getX() - barView.getLeft()), fjbVar.d1);
                    y = am.U1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (v38Var.getY() - barView.getTop()), fjbVar.d1);
                    i = vo2.f(fjbVar.d1, robVar.a, this.d.b(0));
                }
                if (x != this.a || y != this.b) {
                    this.a = x;
                    this.b = y;
                    paint2.setShader(new SweepGradient(x, y, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
                }
                float min = (Math.min(width, height) / 2.0f) - am.M(0.5f);
                if (v38Var != null && v38Var.getChildCount() > 0) {
                    View childAt4 = v38Var.getChildAt(0);
                    min = am.U1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - am.M(2.0f), fjbVar.d1);
                }
                float f = min;
                rectF.set(x - f, y - f, x + f, y + f);
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
                paint.setColor(i);
                paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
                paint3.setColor(i);
                paint3.setAlpha((int) (view.getAlpha() * 255.0f));
                float M = f - am.M(3.0f);
                if (v38Var != null && v38Var.getSelectedColorIndex() != 0) {
                    M = am.U1(f - am.M(3.0f), am.M(2.0f) + f, fjbVar.d1);
                }
                m28.H1(x, y, M, paint.getColor(), canvas2);
                if (v38Var != null && v38Var.getSelectedColorIndex() == 0) {
                    paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * fjbVar.d1));
                    canvas2.drawCircle(x, y, xz6.B(1.0f, fjbVar.d1, paint3.getStrokeWidth() + am.M(3.0f), f), paint3);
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
        u38 u38Var = this.e.u0;
        if (u38Var != null) {
            u38Var.invalidate();
        }
    }
}
