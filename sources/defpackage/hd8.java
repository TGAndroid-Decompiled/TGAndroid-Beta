package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class hd8 extends FrameLayout {
    public final byte a;
    public final xub b;

    public hd8(xub xubVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = xubVar;
        setWillNotDraw(false);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (this.b.W1) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.onDraw(canvas);
                xub xubVar = this.b;
                Paint paint = xubVar.X0;
                ec8 ec8Var = xubVar.P0;
                paint.setAlpha((int) ((1.0f - xubVar.Z0) * ec8Var.getAlpha() * 20.0f));
                RectF rectF = cn.P;
                ec8Var.b(rectF);
                gd8 gd8Var = xubVar.x0;
                int top = gd8Var.getTop();
                float translationY = ec8Var.getTranslationY() + gd8Var.getTranslationY() + ec8Var.getTop() + top;
                float f = rectF.left;
                pc8 pc8Var = xubVar.Q0;
                rectF.set(cn.V1(f, pc8Var.getLeft(), xubVar.Z0), cn.V1(rectF.top + translationY, pc8Var.getTop() - pc8Var.getTranslationY(), xubVar.Z0), cn.V1(rectF.right, pc8Var.getRight(), xubVar.Z0), cn.V1(translationY + rectF.bottom, pc8Var.getBottom() - pc8Var.getTranslationY(), xubVar.Z0));
                float M = cn.M(cn.Y1(xubVar.Z0, 32, 16));
                Paint paint2 = xubVar.Y0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * xubVar.Z0));
                canvas.drawRoundRect(rectF, M, M, paint2);
                paint2.setAlpha(alpha);
                canvas.drawRoundRect(rectF, M, M, paint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                xub xubVar = this.b;
                LinearLayout linearLayout = xubVar.S0;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = cn.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - cn.M(12.0f)) - xubVar.U0.getMeasuredWidth();
                    int measuredWidth = linearLayout.getMeasuredWidth();
                    int left = linearLayout.getLeft();
                    if (left + measuredWidth > width) {
                        left = width - measuredWidth;
                    }
                    if (left >= M) {
                        M = left;
                    }
                    if (M != linearLayout.getLeft()) {
                        linearLayout.layout(M, linearLayout.getTop(), measuredWidth + M, linearLayout.getBottom());
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        switch (this.a) {
            case 2:
                super.onMeasure(i, i2);
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - cn.M(52.0f);
                xub xubVar = this.b;
                int measuredWidth2 = (measuredWidth - xubVar.U0.getMeasuredWidth()) - cn.M(12.0f);
                int M2 = cn.M(48.0f);
                TextView textView = xubVar.T0;
                int ceil = M2 + ((int) Math.ceil(j19.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xubVar.S0.getLayoutParams();
                if (ceil <= measuredWidth2) {
                    M = 0;
                } else {
                    M = cn.M(40.0f);
                }
                if (marginLayoutParams.topMargin != M) {
                    marginLayoutParams.topMargin = M;
                    super.onMeasure(i, i2);
                    return;
                }
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                if (motionEvent.getActionMasked() == 0) {
                    xub xubVar = this.b;
                    if (xubVar.a1) {
                        xubVar.J0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            case 1:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    public hd8(xub xubVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = xubVar;
    }
}
