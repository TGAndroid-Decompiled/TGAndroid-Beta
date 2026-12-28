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
public final class o56 extends FrameLayout {
    public final byte a;
    public final rk8 b;

    public o56(rk8 rk8Var, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = rk8Var;
                super(context);
                setWillNotDraw(false);
                return;
            default:
                this.b = rk8Var;
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                rk8 rk8Var = this.b;
                Paint paint = rk8Var.g1;
                g48 g48Var = rk8Var.Y0;
                paint.setAlpha((int) ((1.0f - rk8Var.i1) * g48Var.getAlpha() * 102.0f));
                RectF rectF = nm.P;
                g48Var.b(rectF);
                p56 p56Var = rk8Var.G0;
                int top = p56Var.getTop();
                float translationY = g48Var.getTranslationY() + p56Var.getTranslationY() + g48Var.getTop() + top;
                float f = rectF.left;
                r48 r48Var = rk8Var.Z0;
                rectF.set(nm.V1(f, r48Var.getLeft(), rk8Var.i1), nm.V1(rectF.top + translationY, r48Var.getTop() - r48Var.getTranslationY(), rk8Var.i1), nm.V1(rectF.right, r48Var.getRight(), rk8Var.i1), nm.V1(translationY + rectF.bottom, r48Var.getBottom() - r48Var.getTranslationY(), rk8Var.i1));
                float M = nm.M(nm.Y1(rk8Var.i1, 32, 16));
                Paint paint2 = rk8Var.h1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * rk8Var.i1));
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
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                rk8 rk8Var = this.b;
                LinearLayout linearLayout = rk8Var.b1;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = nm.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - nm.M(12.0f)) - rk8Var.d1.getMeasuredWidth();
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
            case 0:
                super.onMeasure(i, i2);
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - nm.M(52.0f);
                rk8 rk8Var = this.b;
                int measuredWidth2 = (measuredWidth - rk8Var.d1.getMeasuredWidth()) - nm.M(12.0f);
                int M2 = nm.M(48.0f);
                TextView textView = rk8Var.c1;
                int ceil = M2 + ((int) Math.ceil(vs8.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) rk8Var.b1.getLayoutParams();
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
            case 1:
                if (motionEvent.getActionMasked() == 0) {
                    rk8 rk8Var = this.b;
                    if (rk8Var.j1) {
                        rk8Var.v0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
