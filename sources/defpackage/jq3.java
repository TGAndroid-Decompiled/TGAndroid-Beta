package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.Components.FragmentContextView;
public class jq3 extends lo implements e8c {
    public FragmentContextView H;
    public boolean I;
    public boolean J;
    public io0 s;
    private final Path w;
    public final RectF x;
    public int y;

    public jq3(Context context) {
        super(context);
        this.w = new Path();
        this.x = new RectF();
        this.y = 24;
        setOrientation(1);
        updateColors();
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        boolean z;
        int currentStyle;
        FragmentContextView fragmentContextView;
        Canvas canvas2 = canvas;
        if (getMetadata().c.a != 0.0f) {
            io0 io0Var = this.s;
            if (io0Var != null) {
                io0Var.draw(canvas2);
            }
            FragmentContextView fragmentContextView2 = this.H;
            hk6 hk6Var = this.c;
            View view = null;
            if (fragmentContextView2 != null && ((currentStyle = fragmentContextView2.getCurrentStyle()) == 3 || currentStyle == 1)) {
                int entriesCount = getEntriesCount();
                for (int i = 0; i < entriesCount; i++) {
                    ek6 g = hk6Var.g(i);
                    float paddingTop = getPaddingTop() + g.b().top;
                    View view2 = ((ko) g.a).a;
                    float c = g.c();
                    if (c > 0.0f && (fragmentContextView = this.H) != null && (fragmentContextView == view2 || fragmentContextView.getParent() == view2)) {
                        ge1 capsuleBlobDrawable = this.H.getCapsuleBlobDrawable();
                        int M = cn.M(1.0f) + ((int) capsuleBlobDrawable.d());
                        int i2 = -M;
                        capsuleBlobDrawable.setBounds(getPaddingLeft() - M, i2, (getMeasuredWidth() - getPaddingRight()) + M, cn.M(36.0f) + (M << 1) + i2);
                        capsuleBlobDrawable.setAlpha((int) (c * 255.0f));
                        canvas2.save();
                        canvas2.translate(0.0f, paddingTop);
                        capsuleBlobDrawable.draw(canvas2);
                        canvas2.restore();
                        view = view2;
                    }
                }
            }
            View view3 = view;
            canvas2.save();
            canvas2.clipPath(this.w);
            int entriesCount2 = getEntriesCount();
            int i3 = 0;
            while (i3 < entriesCount2) {
                ek6 g2 = hk6Var.g(i3);
                float paddingTop2 = getPaddingTop() + g2.b().top;
                View view4 = ((ko) g2.a).a;
                float min = Math.min(1.0f, g2.c.a) * g2.c();
                if (min > 0.0f && view3 != view4) {
                    int alpha = l8c.h0.getAlpha();
                    l8c.h0.setAlpha((int) (alpha * min));
                    float f = 1.0f - min;
                    canvas2.drawLine(getPaddingLeft() + (cn.M(16.0f) * f), paddingTop2, getWidth() - ((cn.M(16.0f) * f) + getPaddingRight()), paddingTop2, l8c.h0);
                    l8c.h0.setAlpha(alpha);
                }
                i3++;
                canvas2 = canvas;
            }
            if (view3 != null) {
                z = true;
            } else {
                z = false;
            }
            this.I = z;
            this.J = false;
            super.dispatchDraw(canvas);
            canvas.restore();
            if (view3 != null) {
                this.J = true;
                this.I = false;
                super.dispatchDraw(canvas);
            }
        }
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
    public final boolean drawChild(Canvas canvas, View view, long j) {
        FragmentContextView fragmentContextView = this.H;
        if (fragmentContextView != null && (fragmentContextView == view || fragmentContextView.getParent() == view)) {
            if (this.I) {
                return false;
            }
        } else if (this.J) {
            return false;
        }
        return super.drawChild(canvas, view, j);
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
        float min = Math.min(cn.M(this.y), Math.min(rectF.width(), rectF.height()) / 2.0f);
        this.w.rewind();
        this.w.addRoundRect(rectF, min, min, Path.Direction.CW);
        io0 io0Var = this.s;
        if (io0Var != null) {
            io0Var.setAlpha((int) (f2 * 255.0f));
            this.s.setBounds(cn.M(4.0f), cn.M(14.0f), getMeasuredWidth() - cn.M(4.0f), ((getPaddingBottom() + getPaddingTop()) + ((int) f)) - cn.M(14.0f));
            this.s.s(Math.min(cn.M(this.y), f / 2.0f));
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
        this.H = fragmentContextView;
        fragmentContextView.getCapsuleBlobDrawable().setCallback(this);
    }

    public void setDefaultRadiusDp(int i) {
        this.y = i;
    }

    @Override
    public final void updateColors() {
        io0 io0Var = this.s;
        if (io0Var != null) {
            io0Var.updateColors();
        }
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable)) {
            FragmentContextView fragmentContextView = this.H;
            if (fragmentContextView == null || fragmentContextView.getCapsuleBlobDrawable() != drawable) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
