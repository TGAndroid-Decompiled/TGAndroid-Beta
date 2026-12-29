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
public final class a78 extends FrameLayout {
    public final byte a;
    public final wkb b;

    public a78(wkb wkbVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = wkbVar;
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
                wkb wkbVar = this.b;
                Paint paint = wkbVar.X0;
                z58 z58Var = wkbVar.P0;
                paint.setAlpha((int) ((1.0f - wkbVar.Z0) * z58Var.getAlpha() * 20.0f));
                RectF rectF = nm.P;
                z58Var.b(rectF);
                z68 z68Var = wkbVar.x0;
                int top = z68Var.getTop();
                float translationY = z58Var.getTranslationY() + z68Var.getTranslationY() + z58Var.getTop() + top;
                float f = rectF.left;
                k68 k68Var = wkbVar.Q0;
                rectF.set(nm.V1(f, k68Var.getLeft(), wkbVar.Z0), nm.V1(rectF.top + translationY, k68Var.getTop() - k68Var.getTranslationY(), wkbVar.Z0), nm.V1(rectF.right, k68Var.getRight(), wkbVar.Z0), nm.V1(translationY + rectF.bottom, k68Var.getBottom() - k68Var.getTranslationY(), wkbVar.Z0));
                float M = nm.M(nm.Y1(wkbVar.Z0, 32, 16));
                Paint paint2 = wkbVar.Y0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * wkbVar.Z0));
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
                wkb wkbVar = this.b;
                LinearLayout linearLayout = wkbVar.S0;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = nm.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - nm.M(12.0f)) - wkbVar.U0.getMeasuredWidth();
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
                wkb wkbVar = this.b;
                int measuredWidth2 = (measuredWidth - wkbVar.U0.getMeasuredWidth()) - nm.M(12.0f);
                int M2 = nm.M(48.0f);
                TextView textView = wkbVar.T0;
                int ceil = M2 + ((int) Math.ceil(nu8.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) wkbVar.S0.getLayoutParams();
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
                    wkb wkbVar = this.b;
                    if (wkbVar.a1) {
                        wkbVar.J0(false);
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

    public a78(wkb wkbVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = wkbVar;
    }
}
