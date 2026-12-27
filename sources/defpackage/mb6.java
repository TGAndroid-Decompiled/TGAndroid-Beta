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
public final class mb6 extends FrameLayout {
    public final byte a;
    public final bt8 b;

    public mb6(bt8 bt8Var, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = bt8Var;
                super(context);
                setWillNotDraw(false);
                return;
            default:
                this.b = bt8Var;
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                bt8 bt8Var = this.b;
                Paint paint = bt8Var.g1;
                ac8 ac8Var = bt8Var.Y0;
                paint.setAlpha((int) ((1.0f - bt8Var.i1) * ac8Var.getAlpha() * 102.0f));
                RectF rectF = an.P;
                ac8Var.b(rectF);
                nb6 nb6Var = bt8Var.G0;
                int top = nb6Var.getTop();
                float translationY = ac8Var.getTranslationY() + nb6Var.getTranslationY() + ac8Var.getTop() + top;
                float f = rectF.left;
                lc8 lc8Var = bt8Var.Z0;
                rectF.set(an.V1(f, lc8Var.getLeft(), bt8Var.i1), an.V1(rectF.top + translationY, lc8Var.getTop() - lc8Var.getTranslationY(), bt8Var.i1), an.V1(rectF.right, lc8Var.getRight(), bt8Var.i1), an.V1(translationY + rectF.bottom, lc8Var.getBottom() - lc8Var.getTranslationY(), bt8Var.i1));
                float M = an.M(an.Y1(bt8Var.i1, 32, 16));
                Paint paint2 = bt8Var.h1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * bt8Var.i1));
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
                bt8 bt8Var = this.b;
                LinearLayout linearLayout = bt8Var.b1;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = an.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - an.M(12.0f)) - bt8Var.d1.getMeasuredWidth();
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
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - an.M(52.0f);
                bt8 bt8Var = this.b;
                int measuredWidth2 = (measuredWidth - bt8Var.d1.getMeasuredWidth()) - an.M(12.0f);
                int M2 = an.M(48.0f);
                TextView textView = bt8Var.c1;
                int ceil = M2 + ((int) Math.ceil(g19.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bt8Var.b1.getLayoutParams();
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
            case 1:
                if (motionEvent.getActionMasked() == 0) {
                    bt8 bt8Var = this.b;
                    if (bt8Var.j1) {
                        bt8Var.w0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
