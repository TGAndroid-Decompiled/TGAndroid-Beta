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
public final class jv8 extends FrameLayout {
    private final Path a;
    public final ScrollView b;
    public final Drawable c;
    public final lv8 d;

    public jv8(lv8 lv8Var, Context context, ScrollView scrollView, Drawable drawable) {
        super(context);
        this.d = lv8Var;
        this.b = scrollView;
        this.c = drawable;
        this.a = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        lv8 lv8Var = this.d;
        lv8Var.q0.setBounds(0, xr1.k(2.0f, lv8Var.C1 + lv8Var.r0, 1), getMeasuredWidth(), getMeasuredHeight());
        lv8Var.q0.draw(canvas);
        super.dispatchDraw(canvas);
        e30 e30Var = lv8Var.D1;
        if (e30Var != null && e30Var.getVisibility() == 0 && lv8Var.D1.getAlpha() != 0.0f) {
            int bottom = lv8Var.D1.getBottom();
            int measuredWidth = getMeasuredWidth();
            int bottom2 = lv8Var.D1.getBottom();
            Drawable drawable = this.c;
            drawable.setBounds(0, bottom, measuredWidth, drawable.getIntrinsicHeight() + bottom2);
            drawable.setAlpha((int) (lv8Var.D1.getAlpha() * 255.0f));
            drawable.draw(canvas);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            lv8 lv8Var = this.d;
            if (y < bm.M(2.0f) + (lv8Var.C1 - lv8Var.r0)) {
                lv8Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.b) {
            canvas.save();
            this.a.rewind();
            RectF rectF = bm.P;
            rectF.set(getPaddingLeft(), bm.M(18.0f) + this.d.C1, getMeasuredWidth() - getPaddingRight(), getMeasuredHeight());
            this.a.addRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), Path.Direction.CW);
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
        lv8 lv8Var = this.d;
        lv8Var.B1 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), Integer.MIN_VALUE);
        ScrollView scrollView = this.b;
        scrollView.measure(i, makeMeasureSpec);
        lv8Var.B1 = (View.MeasureSpec.getSize(i2) - scrollView.getMeasuredHeight()) + lv8Var.r0;
        super.onMeasure(i, i2);
        lv8Var.z0();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.a0(f);
    }
}
