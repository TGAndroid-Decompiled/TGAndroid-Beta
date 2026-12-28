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
public final class jt8 extends FrameLayout {
    private final Path a;
    public final ScrollView b;
    public final Drawable c;
    public final lt8 d;

    public jt8(lt8 lt8Var, Context context, ScrollView scrollView, Drawable drawable) {
        super(context);
        this.d = lt8Var;
        this.b = scrollView;
        this.c = drawable;
        this.a = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        lt8 lt8Var = this.d;
        lt8Var.t0.setBounds(0, mq1.h(2.0f, lt8Var.F1 + lt8Var.u0, 1), getMeasuredWidth(), getMeasuredHeight());
        lt8Var.t0.draw(canvas);
        super.dispatchDraw(canvas);
        y30 y30Var = lt8Var.G1;
        if (y30Var != null && y30Var.getVisibility() == 0 && lt8Var.G1.getAlpha() != 0.0f) {
            int bottom = lt8Var.G1.getBottom();
            int measuredWidth = getMeasuredWidth();
            int bottom2 = lt8Var.G1.getBottom();
            Drawable drawable = this.c;
            drawable.setBounds(0, bottom, measuredWidth, drawable.getIntrinsicHeight() + bottom2);
            drawable.setAlpha((int) (lt8Var.G1.getAlpha() * 255.0f));
            drawable.draw(canvas);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            lt8 lt8Var = this.d;
            if (y < nm.M(2.0f) + (lt8Var.F1 - lt8Var.u0)) {
                lt8Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.b) {
            canvas.save();
            this.a.rewind();
            RectF rectF = nm.P;
            rectF.set(getPaddingLeft(), nm.M(18.0f) + this.d.F1, getMeasuredWidth() - getPaddingRight(), getMeasuredHeight());
            this.a.addRoundRect(rectF, nm.M(18.0f), nm.M(18.0f), Path.Direction.CW);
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
        lt8 lt8Var = this.d;
        lt8Var.E1 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), Integer.MIN_VALUE);
        ScrollView scrollView = this.b;
        scrollView.measure(i, makeMeasureSpec);
        lt8Var.E1 = (View.MeasureSpec.getSize(i2) - scrollView.getMeasuredHeight()) + lt8Var.u0;
        super.onMeasure(i, i2);
        lt8Var.z0();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.b0(f);
    }
}
