package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.FragmentContextView;
public final class c32 extends lo {
    public io0 s;
    private final Path w;
    public final RectF x;
    public FragmentContextView y;

    public c32(Context context) {
        super(context);
        this.w = new Path();
        this.x = new RectF();
        setOrientation(1);
        io0 io0Var = this.s;
        if (io0Var != null) {
            io0Var.updateColors();
        }
        l8c.v0(null, l8c.X5, false);
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        FragmentContextView fragmentContextView;
        int currentStyle;
        FragmentContextView fragmentContextView2;
        Canvas canvas2 = canvas;
        if (getMetadata().c.a == 0.0f) {
            return;
        }
        io0 io0Var = this.s;
        if (io0Var != null) {
            io0Var.draw(canvas2);
        }
        FragmentContextView fragmentContextView3 = this.y;
        hk6 hk6Var = this.c;
        if (fragmentContextView3 != null && ((currentStyle = fragmentContextView3.getCurrentStyle()) == 3 || currentStyle == 1)) {
            int entriesCount = getEntriesCount();
            boolean z2 = false;
            for (int i = 0; i < entriesCount; i++) {
                ek6 g = hk6Var.g(i);
                float paddingTop = getPaddingTop() + g.b().top;
                View view = ((ko) g.a).a;
                float c = g.c();
                if (c > 0.0f && ((fragmentContextView2 = this.y) == view || fragmentContextView2.getParent() == view)) {
                    ge1 capsuleBlobDrawable = this.y.getCapsuleBlobDrawable();
                    int M = cn.M(1.0f) + ((int) capsuleBlobDrawable.d());
                    int i2 = -M;
                    capsuleBlobDrawable.setBounds(getPaddingLeft() - M, i2, (getMeasuredWidth() - getPaddingRight()) + M, cn.M(36.0f) + (M << 1) + i2);
                    capsuleBlobDrawable.setAlpha((int) (c * 255.0f));
                    canvas2.save();
                    canvas2.translate(0.0f, paddingTop);
                    capsuleBlobDrawable.draw(canvas2);
                    canvas2.restore();
                    z2 = true;
                }
            }
            z = z2;
        } else {
            z = false;
        }
        canvas2.save();
        canvas2.clipPath(this.w);
        int entriesCount2 = getEntriesCount();
        int i3 = 0;
        while (i3 < entriesCount2) {
            ek6 g2 = hk6Var.g(i3);
            float paddingTop2 = getPaddingTop() + g2.b().top;
            View view2 = ((ko) g2.a).a;
            float min = Math.min(1.0f, g2.c.a) * g2.c();
            if (min > 0.0f && (!z || (fragmentContextView = this.y) == null || (fragmentContextView != view2 && fragmentContextView.getParent() != view2))) {
                int alpha = l8c.h0.getAlpha();
                l8c.h0.setAlpha((int) (alpha * min));
                float f = 1.0f - min;
                canvas2.drawLine(getPaddingLeft() + (cn.M(16.0f) * f), paddingTop2, getWidth() - ((cn.M(16.0f) * f) + getPaddingRight()), paddingTop2, l8c.h0);
                l8c.h0.setAlpha(alpha);
            }
            i3++;
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        io0 io0Var;
        if (!super.dispatchTouchEvent(motionEvent)) {
            if (motionEvent.getAction() != 0 || (io0Var = this.s) == null || !io0Var.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void f() {
        k();
        invalidate();
    }

    public final void k() {
        float f = getMetadata().g.a;
        float f2 = getMetadata().c.a;
        RectF rectF = this.x;
        rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getPaddingTop() + f);
        float min = Math.min(cn.M(18.0f), Math.min(rectF.width(), rectF.height()) / 2.0f);
        this.w.rewind();
        this.w.addRoundRect(rectF, min, min, Path.Direction.CW);
        io0 io0Var = this.s;
        if (io0Var != null) {
            io0Var.setAlpha((int) (f2 * 255.0f));
            this.s.setBounds(getPaddingLeft() - cn.M(7.0f), 0, cn.M(7.0f) + (getMeasuredWidth() - getPaddingRight()), getPaddingBottom() + getPaddingTop() + ((int) f));
            this.s.s(Math.min(cn.M(18.0f), f / 2.0f));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        k();
    }

    public void setBlurredBackground(io0 io0Var) {
        this.s = io0Var;
    }

    public void setCallFragmentContextView(FragmentContextView fragmentContextView) {
        this.y = fragmentContextView;
        fragmentContextView.getCapsuleBlobDrawable().setCallback(this);
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        k();
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable)) {
            FragmentContextView fragmentContextView = this.y;
            if (fragmentContextView == null || fragmentContextView.getCapsuleBlobDrawable() != drawable) {
                return false;
            }
            return true;
        }
        return true;
    }
}
