package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
public final class ip8 extends FrameLayout {
    private final Path a;
    public final ScrollView b;
    public final Drawable c;
    public final kp8 d;

    public ip8(kp8 kp8Var, Context context, ScrollView scrollView, Drawable drawable) {
        super(context);
        this.d = kp8Var;
        this.b = scrollView;
        this.c = drawable;
        this.a = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        kp8 kp8Var = this.d;
        kp8Var.q0.setBounds(0, m00.A(2.0f, kp8Var.C1 + kp8Var.r0, 1), getMeasuredWidth(), getMeasuredHeight());
        kp8Var.q0.draw(canvas);
        super.dispatchDraw(canvas);
        h20 h20Var = kp8Var.D1;
        if (h20Var != null && h20Var.getVisibility() == 0 && kp8Var.D1.getAlpha() != 0.0f) {
            int bottom = kp8Var.D1.getBottom();
            int measuredWidth = getMeasuredWidth();
            int bottom2 = kp8Var.D1.getBottom();
            Drawable drawable = this.c;
            drawable.setBounds(0, bottom, measuredWidth, drawable.getIntrinsicHeight() + bottom2);
            drawable.setAlpha((int) (kp8Var.D1.getAlpha() * 255.0f));
            drawable.draw(canvas);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            kp8 kp8Var = this.d;
            if (y < gl.M(2.0f) + (kp8Var.C1 - kp8Var.r0)) {
                kp8Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.b) {
            canvas.save();
            this.a.rewind();
            RectF rectF = gl.P;
            rectF.set(getPaddingLeft(), gl.M(18.0f) + this.d.C1, getMeasuredWidth() - getPaddingRight(), getMeasuredHeight());
            this.a.addRoundRect(rectF, gl.M(18.0f), gl.M(18.0f), Path.Direction.CW);
            canvas.clipPath(this.a);
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        kp8 kp8Var = this.d;
        kp8Var.B1 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), Integer.MIN_VALUE);
        ScrollView scrollView = this.b;
        scrollView.measure(i, makeMeasureSpec);
        kp8Var.B1 = (View.MeasureSpec.getSize(i2) - scrollView.getMeasuredHeight()) + kp8Var.r0;
        super.onMeasure(i, i2);
        kp8Var.y0();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.a0(f);
    }
}
