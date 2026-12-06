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
public class am3 extends cn implements kvb {
    public FragmentContextView E;
    public boolean F;
    public boolean G;
    public lm0 s;
    private final Path w;
    public final RectF x;
    public int y;

    public am3(Context context) {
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
            lm0 lm0Var = this.s;
            if (lm0Var != null) {
                lm0Var.draw(canvas2);
            }
            FragmentContextView fragmentContextView2 = this.E;
            pb6 pb6Var = this.c;
            View view = null;
            if (fragmentContextView2 != null && ((currentStyle = fragmentContextView2.getCurrentStyle()) == 3 || currentStyle == 1)) {
                int entriesCount = getEntriesCount();
                for (int i = 0; i < entriesCount; i++) {
                    mb6 i2 = pb6Var.i(i);
                    float paddingTop = getPaddingTop() + i2.b().top;
                    View view2 = ((bn) i2.a).a;
                    float c = i2.c();
                    if (c > 0.0f && (fragmentContextView = this.E) != null && (fragmentContextView == view2 || fragmentContextView.getParent() == view2)) {
                        ic1 capsuleBlobDrawable = this.E.getCapsuleBlobDrawable();
                        int M = ul.M(1.0f) + ((int) capsuleBlobDrawable.d());
                        int i3 = -M;
                        capsuleBlobDrawable.setBounds(getPaddingLeft() - M, i3, (getMeasuredWidth() - getPaddingRight()) + M, ul.M(36.0f) + (M << 1) + i3);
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
            int i4 = 0;
            while (i4 < entriesCount2) {
                mb6 i5 = pb6Var.i(i4);
                float paddingTop2 = getPaddingTop() + i5.b().top;
                View view4 = ((bn) i5.a).a;
                float min = Math.min(1.0f, i5.c.a) * i5.c();
                if (min > 0.0f && view3 != view4) {
                    int alpha = svb.j0.getAlpha();
                    svb.j0.setAlpha((int) (alpha * min));
                    float f = 1.0f - min;
                    canvas2.drawLine(getPaddingLeft() + (ul.M(16.0f) * f), paddingTop2, getWidth() - ((ul.M(16.0f) * f) + getPaddingRight()), paddingTop2, svb.j0);
                    svb.j0.setAlpha(alpha);
                }
                i4++;
                canvas2 = canvas;
            }
            if (view3 != null) {
                z = true;
            } else {
                z = false;
            }
            this.F = z;
            this.G = false;
            super.dispatchDraw(canvas);
            canvas.restore();
            if (view3 != null) {
                this.G = true;
                this.F = false;
                super.dispatchDraw(canvas);
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        lm0 lm0Var;
        if (!super.dispatchTouchEvent(motionEvent)) {
            if (motionEvent.getAction() != 0 || (lm0Var = this.s) == null || !lm0Var.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        FragmentContextView fragmentContextView = this.E;
        if (fragmentContextView != null && (fragmentContextView == view || fragmentContextView.getParent() == view)) {
            if (this.F) {
                return false;
            }
        } else if (this.G) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e() {
        k();
        invalidate();
    }

    public final void k() {
        float f = getMetadata().g.a;
        float f2 = getMetadata().c.a;
        RectF rectF = this.x;
        rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getPaddingTop() + f);
        float min = Math.min(ul.M(this.y), Math.min(rectF.width(), rectF.height()) / 2.0f);
        this.w.rewind();
        this.w.addRoundRect(rectF, min, min, Path.Direction.CW);
        lm0 lm0Var = this.s;
        if (lm0Var != null) {
            lm0Var.setAlpha((int) (f2 * 255.0f));
            this.s.setBounds(ul.M(4.0f), ul.M(14.0f), getMeasuredWidth() - ul.M(4.0f), ((getPaddingBottom() + getPaddingTop()) + ((int) f)) - ul.M(14.0f));
            this.s.s(Math.min(ul.M(this.y), f / 2.0f));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        k();
    }

    public void setBlurredBackground(lm0 lm0Var) {
        this.s = lm0Var;
    }

    public void setCallFragmentContextView(FragmentContextView fragmentContextView) {
        this.E = fragmentContextView;
        fragmentContextView.getCapsuleBlobDrawable().setCallback(this);
    }

    public void setDefaultRadiusDp(int i) {
        this.y = i;
    }

    @Override
    public final void updateColors() {
        lm0 lm0Var = this.s;
        if (lm0Var != null) {
            lm0Var.updateColors();
        }
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable)) {
            FragmentContextView fragmentContextView = this.E;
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
