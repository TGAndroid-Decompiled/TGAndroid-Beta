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
public final class t56 extends FrameLayout {
    public final byte a;
    public final sm8 b;

    public t56(sm8 sm8Var, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = sm8Var;
                super(context);
                setWillNotDraw(false);
                return;
            default:
                this.b = sm8Var;
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                sm8 sm8Var = this.b;
                Paint paint = sm8Var.d1;
                r58 r58Var = sm8Var.V0;
                paint.setAlpha((int) ((1.0f - sm8Var.f1) * r58Var.getAlpha() * 102.0f));
                RectF rectF = bm.P;
                r58Var.b(rectF);
                u56 u56Var = sm8Var.D0;
                int top = u56Var.getTop();
                float translationY = r58Var.getTranslationY() + u56Var.getTranslationY() + r58Var.getTop() + top;
                float f = rectF.left;
                d68 d68Var = sm8Var.W0;
                rectF.set(bm.V1(f, d68Var.getLeft(), sm8Var.f1), bm.V1(rectF.top + translationY, d68Var.getTop() - d68Var.getTranslationY(), sm8Var.f1), bm.V1(rectF.right, d68Var.getRight(), sm8Var.f1), bm.V1(translationY + rectF.bottom, d68Var.getBottom() - d68Var.getTranslationY(), sm8Var.f1));
                float M = bm.M(bm.Y1(sm8Var.f1, 32, 16));
                Paint paint2 = sm8Var.e1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * sm8Var.f1));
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
                sm8 sm8Var = this.b;
                LinearLayout linearLayout = sm8Var.Y0;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = bm.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - bm.M(12.0f)) - sm8Var.a1.getMeasuredWidth();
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
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - bm.M(52.0f);
                sm8 sm8Var = this.b;
                int measuredWidth2 = (measuredWidth - sm8Var.a1.getMeasuredWidth()) - bm.M(12.0f);
                int M2 = bm.M(48.0f);
                TextView textView = sm8Var.Z0;
                int ceil = M2 + ((int) Math.ceil(vu8.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) sm8Var.Y0.getLayoutParams();
                if (ceil <= measuredWidth2) {
                    M = 0;
                } else {
                    M = bm.M(40.0f);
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
                    sm8 sm8Var = this.b;
                    if (sm8Var.g1) {
                        sm8Var.w0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
