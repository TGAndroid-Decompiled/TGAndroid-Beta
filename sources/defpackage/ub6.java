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
public final class ub6 extends FrameLayout {
    public final byte a;
    public final ft8 b;

    public ub6(ft8 ft8Var, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = ft8Var;
                super(context);
                setWillNotDraw(false);
                return;
            default:
                this.b = ft8Var;
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                ft8 ft8Var = this.b;
                Paint paint = ft8Var.g1;
                ec8 ec8Var = ft8Var.Y0;
                paint.setAlpha((int) ((1.0f - ft8Var.i1) * ec8Var.getAlpha() * 102.0f));
                RectF rectF = cn.P;
                ec8Var.b(rectF);
                vb6 vb6Var = ft8Var.G0;
                int top = vb6Var.getTop();
                float translationY = ec8Var.getTranslationY() + vb6Var.getTranslationY() + ec8Var.getTop() + top;
                float f = rectF.left;
                pc8 pc8Var = ft8Var.Z0;
                rectF.set(cn.V1(f, pc8Var.getLeft(), ft8Var.i1), cn.V1(rectF.top + translationY, pc8Var.getTop() - pc8Var.getTranslationY(), ft8Var.i1), cn.V1(rectF.right, pc8Var.getRight(), ft8Var.i1), cn.V1(translationY + rectF.bottom, pc8Var.getBottom() - pc8Var.getTranslationY(), ft8Var.i1));
                float M = cn.M(cn.Y1(ft8Var.i1, 32, 16));
                Paint paint2 = ft8Var.h1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * ft8Var.i1));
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
                ft8 ft8Var = this.b;
                LinearLayout linearLayout = ft8Var.b1;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = cn.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - cn.M(12.0f)) - ft8Var.d1.getMeasuredWidth();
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
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - cn.M(52.0f);
                ft8 ft8Var = this.b;
                int measuredWidth2 = (measuredWidth - ft8Var.d1.getMeasuredWidth()) - cn.M(12.0f);
                int M2 = cn.M(48.0f);
                TextView textView = ft8Var.c1;
                int ceil = M2 + ((int) Math.ceil(j19.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ft8Var.b1.getLayoutParams();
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
            case 1:
                if (motionEvent.getActionMasked() == 0) {
                    ft8 ft8Var = this.b;
                    if (ft8Var.j1) {
                        ft8Var.v0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
