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
public final class cd8 extends FrameLayout {
    public final byte a;
    public final qub b;

    public cd8(qub qubVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = qubVar;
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
                qub qubVar = this.b;
                Paint paint = qubVar.X0;
                ac8 ac8Var = qubVar.P0;
                paint.setAlpha((int) ((1.0f - qubVar.Z0) * ac8Var.getAlpha() * 20.0f));
                RectF rectF = an.P;
                ac8Var.b(rectF);
                bd8 bd8Var = qubVar.x0;
                int top = bd8Var.getTop();
                float translationY = ac8Var.getTranslationY() + bd8Var.getTranslationY() + ac8Var.getTop() + top;
                float f = rectF.left;
                lc8 lc8Var = qubVar.Q0;
                rectF.set(an.V1(f, lc8Var.getLeft(), qubVar.Z0), an.V1(rectF.top + translationY, lc8Var.getTop() - lc8Var.getTranslationY(), qubVar.Z0), an.V1(rectF.right, lc8Var.getRight(), qubVar.Z0), an.V1(translationY + rectF.bottom, lc8Var.getBottom() - lc8Var.getTranslationY(), qubVar.Z0));
                float M = an.M(an.Y1(qubVar.Z0, 32, 16));
                Paint paint2 = qubVar.Y0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * qubVar.Z0));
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
                qub qubVar = this.b;
                LinearLayout linearLayout = qubVar.S0;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = an.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - an.M(12.0f)) - qubVar.U0.getMeasuredWidth();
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
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - an.M(52.0f);
                qub qubVar = this.b;
                int measuredWidth2 = (measuredWidth - qubVar.U0.getMeasuredWidth()) - an.M(12.0f);
                int M2 = an.M(48.0f);
                TextView textView = qubVar.T0;
                int ceil = M2 + ((int) Math.ceil(g19.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qubVar.S0.getLayoutParams();
                if (ceil <= measuredWidth2) {
                    M = 0;
                } else {
                    M = an.M(40.0f);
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
                    qub qubVar = this.b;
                    if (qubVar.a1) {
                        qubVar.J0(false);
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

    public cd8(qub qubVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = qubVar;
    }
}
