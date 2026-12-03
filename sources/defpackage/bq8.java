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
public final class bq8 extends FrameLayout {
    private final Path a;
    public final ScrollView b;
    public final Drawable c;
    public final dq8 d;

    public bq8(dq8 dq8Var, Context context, ScrollView scrollView, Drawable drawable) {
        super(context);
        this.d = dq8Var;
        this.b = scrollView;
        this.c = drawable;
        this.a = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        dq8 dq8Var = this.d;
        dq8Var.q0.setBounds(0, a10.A(2.0f, dq8Var.C1 + dq8Var.r0, 1), getMeasuredWidth(), getMeasuredHeight());
        dq8Var.q0.draw(canvas);
        super.dispatchDraw(canvas);
        v20 v20Var = dq8Var.D1;
        if (v20Var != null && v20Var.getVisibility() == 0 && dq8Var.D1.getAlpha() != 0.0f) {
            int bottom = dq8Var.D1.getBottom();
            int measuredWidth = getMeasuredWidth();
            int bottom2 = dq8Var.D1.getBottom();
            Drawable drawable = this.c;
            drawable.setBounds(0, bottom, measuredWidth, drawable.getIntrinsicHeight() + bottom2);
            drawable.setAlpha((int) (dq8Var.D1.getAlpha() * 255.0f));
            drawable.draw(canvas);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            dq8 dq8Var = this.d;
            if (y < pl.M(2.0f) + (dq8Var.C1 - dq8Var.r0)) {
                dq8Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.b) {
            canvas.save();
            this.a.rewind();
            RectF rectF = pl.P;
            rectF.set(getPaddingLeft(), pl.M(18.0f) + this.d.C1, getMeasuredWidth() - getPaddingRight(), getMeasuredHeight());
            this.a.addRoundRect(rectF, pl.M(18.0f), pl.M(18.0f), Path.Direction.CW);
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
        dq8 dq8Var = this.d;
        dq8Var.B1 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), Integer.MIN_VALUE);
        ScrollView scrollView = this.b;
        scrollView.measure(i, makeMeasureSpec);
        dq8Var.B1 = (View.MeasureSpec.getSize(i2) - scrollView.getMeasuredHeight()) + dq8Var.r0;
        super.onMeasure(i, i2);
        dq8Var.y0();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.a0(f);
    }
}
