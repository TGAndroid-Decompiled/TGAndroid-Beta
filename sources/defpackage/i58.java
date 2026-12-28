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
public final class i58 extends FrameLayout {
    public final byte a;
    public final bjb b;

    public i58(bjb bjbVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = bjbVar;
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
                bjb bjbVar = this.b;
                Paint paint = bjbVar.X0;
                g48 g48Var = bjbVar.P0;
                paint.setAlpha((int) ((1.0f - bjbVar.Z0) * g48Var.getAlpha() * 20.0f));
                RectF rectF = nm.P;
                g48Var.b(rectF);
                h58 h58Var = bjbVar.x0;
                int top = h58Var.getTop();
                float translationY = g48Var.getTranslationY() + h58Var.getTranslationY() + g48Var.getTop() + top;
                float f = rectF.left;
                r48 r48Var = bjbVar.Q0;
                rectF.set(nm.V1(f, r48Var.getLeft(), bjbVar.Z0), nm.V1(rectF.top + translationY, r48Var.getTop() - r48Var.getTranslationY(), bjbVar.Z0), nm.V1(rectF.right, r48Var.getRight(), bjbVar.Z0), nm.V1(translationY + rectF.bottom, r48Var.getBottom() - r48Var.getTranslationY(), bjbVar.Z0));
                float M = nm.M(nm.Y1(bjbVar.Z0, 32, 16));
                Paint paint2 = bjbVar.Y0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * bjbVar.Z0));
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
                bjb bjbVar = this.b;
                LinearLayout linearLayout = bjbVar.S0;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = nm.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - nm.M(12.0f)) - bjbVar.U0.getMeasuredWidth();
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
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - nm.M(52.0f);
                bjb bjbVar = this.b;
                int measuredWidth2 = (measuredWidth - bjbVar.U0.getMeasuredWidth()) - nm.M(12.0f);
                int M2 = nm.M(48.0f);
                TextView textView = bjbVar.T0;
                int ceil = M2 + ((int) Math.ceil(vs8.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bjbVar.S0.getLayoutParams();
                if (ceil <= measuredWidth2) {
                    M = 0;
                } else {
                    M = nm.M(40.0f);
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
                    bjb bjbVar = this.b;
                    if (bjbVar.a1) {
                        bjbVar.J0(false);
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

    public i58(bjb bjbVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = bjbVar;
    }
}
