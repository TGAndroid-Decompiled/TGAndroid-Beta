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
public final class bv8 extends FrameLayout {
    private final Path a;
    public final ScrollView b;
    public final Drawable c;
    public final dv8 d;

    public bv8(dv8 dv8Var, Context context, ScrollView scrollView, Drawable drawable) {
        super(context);
        this.d = dv8Var;
        this.b = scrollView;
        this.c = drawable;
        this.a = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        dv8 dv8Var = this.d;
        dv8Var.t0.setBounds(0, oq1.h(2.0f, dv8Var.F1 + dv8Var.u0, 1), getMeasuredWidth(), getMeasuredHeight());
        dv8Var.t0.draw(canvas);
        super.dispatchDraw(canvas);
        y30 y30Var = dv8Var.G1;
        if (y30Var != null && y30Var.getVisibility() == 0 && dv8Var.G1.getAlpha() != 0.0f) {
            int bottom = dv8Var.G1.getBottom();
            int measuredWidth = getMeasuredWidth();
            int bottom2 = dv8Var.G1.getBottom();
            Drawable drawable = this.c;
            drawable.setBounds(0, bottom, measuredWidth, drawable.getIntrinsicHeight() + bottom2);
            drawable.setAlpha((int) (dv8Var.G1.getAlpha() * 255.0f));
            drawable.draw(canvas);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            dv8 dv8Var = this.d;
            if (y < nm.M(2.0f) + (dv8Var.F1 - dv8Var.u0)) {
                dv8Var.dismiss();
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
        dv8 dv8Var = this.d;
        dv8Var.E1 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), Integer.MIN_VALUE);
        ScrollView scrollView = this.b;
        scrollView.measure(i, makeMeasureSpec);
        dv8Var.E1 = (View.MeasureSpec.getSize(i2) - scrollView.getMeasuredHeight()) + dv8Var.u0;
        super.onMeasure(i, i2);
        dv8Var.z0();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.b0(f);
    }
}
