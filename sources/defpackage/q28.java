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
public final class q28 extends FrameLayout {
    public final byte a;
    public final sdb b;

    public q28(sdb sdbVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = sdbVar;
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
                sdb sdbVar = this.b;
                Paint paint = sdbVar.X0;
                p18 p18Var = sdbVar.P0;
                paint.setAlpha((int) ((1.0f - sdbVar.Z0) * p18Var.getAlpha() * 20.0f));
                RectF rectF = pm.P;
                p18Var.b(rectF);
                p28 p28Var = sdbVar.x0;
                int top = p28Var.getTop();
                float translationY = p18Var.getTranslationY() + p28Var.getTranslationY() + p18Var.getTop() + top;
                float f = rectF.left;
                a28 a28Var = sdbVar.Q0;
                rectF.set(pm.V1(f, a28Var.getLeft(), sdbVar.Z0), pm.V1(rectF.top + translationY, a28Var.getTop() - a28Var.getTranslationY(), sdbVar.Z0), pm.V1(rectF.right, a28Var.getRight(), sdbVar.Z0), pm.V1(translationY + rectF.bottom, a28Var.getBottom() - a28Var.getTranslationY(), sdbVar.Z0));
                float M = pm.M(pm.Y1(sdbVar.Z0, 32, 16));
                Paint paint2 = sdbVar.Y0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * sdbVar.Z0));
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
                sdb sdbVar = this.b;
                LinearLayout linearLayout = sdbVar.S0;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = pm.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - pm.M(12.0f)) - sdbVar.U0.getMeasuredWidth();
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
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - pm.M(52.0f);
                sdb sdbVar = this.b;
                int measuredWidth2 = (measuredWidth - sdbVar.U0.getMeasuredWidth()) - pm.M(12.0f);
                int M2 = pm.M(48.0f);
                TextView textView = sdbVar.T0;
                int ceil = M2 + ((int) Math.ceil(qp8.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) sdbVar.S0.getLayoutParams();
                if (ceil <= measuredWidth2) {
                    M = 0;
                } else {
                    M = pm.M(40.0f);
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
                    sdb sdbVar = this.b;
                    if (sdbVar.a1) {
                        sdbVar.J0(false);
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

    public q28(sdb sdbVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = sdbVar;
    }
}
