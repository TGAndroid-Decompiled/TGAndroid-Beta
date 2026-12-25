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
public final class hc8 extends FrameLayout {
    public final byte a;
    public final ytb b;

    public hc8(ytb ytbVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = ytbVar;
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
                ytb ytbVar = this.b;
                Paint paint = ytbVar.X0;
                fb8 fb8Var = ytbVar.P0;
                paint.setAlpha((int) ((1.0f - ytbVar.Z0) * fb8Var.getAlpha() * 20.0f));
                RectF rectF = cn.P;
                fb8Var.b(rectF);
                gc8 gc8Var = ytbVar.x0;
                int top = gc8Var.getTop();
                float translationY = fb8Var.getTranslationY() + gc8Var.getTranslationY() + fb8Var.getTop() + top;
                float f = rectF.left;
                qb8 qb8Var = ytbVar.Q0;
                rectF.set(cn.V1(f, qb8Var.getLeft(), ytbVar.Z0), cn.V1(rectF.top + translationY, qb8Var.getTop() - qb8Var.getTranslationY(), ytbVar.Z0), cn.V1(rectF.right, qb8Var.getRight(), ytbVar.Z0), cn.V1(translationY + rectF.bottom, qb8Var.getBottom() - qb8Var.getTranslationY(), ytbVar.Z0));
                float M = cn.M(cn.Y1(ytbVar.Z0, 32, 16));
                Paint paint2 = ytbVar.Y0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * ytbVar.Z0));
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
                ytb ytbVar = this.b;
                LinearLayout linearLayout = ytbVar.S0;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = cn.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - cn.M(12.0f)) - ytbVar.U0.getMeasuredWidth();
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
                ytb ytbVar = this.b;
                int measuredWidth2 = (measuredWidth - ytbVar.U0.getMeasuredWidth()) - cn.M(12.0f);
                int M2 = cn.M(48.0f);
                TextView textView = ytbVar.T0;
                int ceil = M2 + ((int) Math.ceil(k09.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ytbVar.S0.getLayoutParams();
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
                    ytb ytbVar = this.b;
                    if (ytbVar.a1) {
                        ytbVar.J0(false);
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

    public hc8(ytb ytbVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ytbVar;
    }
}
