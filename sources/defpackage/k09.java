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
public final class k09 extends FrameLayout {
    private final Path a;
    public final ScrollView b;
    public final Drawable c;
    public final m09 d;

    public k09(m09 m09Var, Context context, ScrollView scrollView, Drawable drawable) {
        super(context);
        this.d = m09Var;
        this.b = scrollView;
        this.c = drawable;
        this.a = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        m09 m09Var = this.d;
        m09Var.t0.setBounds(0, fr1.h(2.0f, m09Var.F1 + m09Var.u0, 1), getMeasuredWidth(), getMeasuredHeight());
        m09Var.t0.draw(canvas);
        super.dispatchDraw(canvas);
        o30 o30Var = m09Var.G1;
        if (o30Var != null && o30Var.getVisibility() == 0 && m09Var.G1.getAlpha() != 0.0f) {
            int bottom = m09Var.G1.getBottom();
            int measuredWidth = getMeasuredWidth();
            int bottom2 = m09Var.G1.getBottom();
            Drawable drawable = this.c;
            drawable.setBounds(0, bottom, measuredWidth, drawable.getIntrinsicHeight() + bottom2);
            drawable.setAlpha((int) (m09Var.G1.getAlpha() * 255.0f));
            drawable.draw(canvas);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            m09 m09Var = this.d;
            if (y < cm.M(2.0f) + (m09Var.F1 - m09Var.u0)) {
                m09Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.b) {
            canvas.save();
            this.a.rewind();
            RectF rectF = cm.P;
            rectF.set(getPaddingLeft(), cm.M(18.0f) + this.d.F1, getMeasuredWidth() - getPaddingRight(), getMeasuredHeight());
            this.a.addRoundRect(rectF, cm.M(18.0f), cm.M(18.0f), Path.Direction.CW);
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
        m09 m09Var = this.d;
        m09Var.E1 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), Integer.MIN_VALUE);
        ScrollView scrollView = this.b;
        scrollView.measure(i, makeMeasureSpec);
        m09Var.E1 = (View.MeasureSpec.getSize(i2) - scrollView.getMeasuredHeight()) + m09Var.u0;
        super.onMeasure(i, i2);
        m09Var.x0();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.Z(f);
    }
}
