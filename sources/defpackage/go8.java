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
public final class go8 extends FrameLayout {
    private final Path a;
    public final ScrollView b;
    public final Drawable c;
    public final io8 d;

    public go8(io8 io8Var, Context context, ScrollView scrollView, Drawable drawable) {
        super(context);
        this.d = io8Var;
        this.b = scrollView;
        this.c = drawable;
        this.a = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        io8 io8Var = this.d;
        io8Var.s0.setBounds(0, b00.A(2.0f, io8Var.G1 + io8Var.t0, 1), getMeasuredWidth(), getMeasuredHeight());
        io8Var.s0.draw(canvas);
        super.dispatchDraw(canvas);
        x10 x10Var = io8Var.H1;
        if (x10Var != null && x10Var.getVisibility() == 0 && io8Var.H1.getAlpha() != 0.0f) {
            int bottom = io8Var.H1.getBottom();
            int measuredWidth = getMeasuredWidth();
            int bottom2 = io8Var.H1.getBottom();
            Drawable drawable = this.c;
            drawable.setBounds(0, bottom, measuredWidth, drawable.getIntrinsicHeight() + bottom2);
            drawable.setAlpha((int) (io8Var.H1.getAlpha() * 255.0f));
            drawable.draw(canvas);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            io8 io8Var = this.d;
            if (y < hl.M(2.0f) + (io8Var.G1 - io8Var.t0)) {
                io8Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.b) {
            canvas.save();
            this.a.rewind();
            RectF rectF = hl.P;
            rectF.set(getPaddingLeft(), hl.M(18.0f) + this.d.G1, getMeasuredWidth() - getPaddingRight(), getMeasuredHeight());
            this.a.addRoundRect(rectF, hl.M(18.0f), hl.M(18.0f), Path.Direction.CW);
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
        io8 io8Var = this.d;
        io8Var.F1 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), Integer.MIN_VALUE);
        ScrollView scrollView = this.b;
        scrollView.measure(i, makeMeasureSpec);
        io8Var.F1 = (View.MeasureSpec.getSize(i2) - scrollView.getMeasuredHeight()) + io8Var.t0;
        super.onMeasure(i, i2);
        io8Var.E0();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.e0(f);
    }
}
