package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public class vhc extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final xhc e;

    public vhc(xhc xhcVar, Context context) {
        super(context);
        this.e = xhcVar;
        this.c = false;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0, getPaddingTop(), getMeasuredWidth(), getMeasuredHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        canvas.save();
        xhc xhcVar = this.e;
        Drawable drawable = xhcVar.m1;
        RectF rectF = xhcVar.s1;
        int M = ol.M(6.0f) + (xhcVar.t1 - xhcVar.r0);
        int M2 = (xhcVar.t1 - xhcVar.r0) - ol.M(13.0f);
        int M3 = ol.M(50.0f) + getMeasuredHeight();
        int i4 = xhcVar.r0;
        int i5 = ol.m;
        int i6 = M2 + i5;
        int i7 = M + i5;
        int i8 = (M3 + i4) - i5;
        float translationY = getTranslationY() + i4 + i6;
        int i9 = ol.m;
        boolean z3 = true;
        if (translationY < (i9 << 1)) {
            int min = (int) Math.min(i9, ((i - i6) - xhcVar.r0) - getTranslationY());
            i6 -= min;
            i8 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / ol.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + xhcVar.r0 + i6;
        float f2 = ol.m;
        if (translationY2 < f2) {
            i3 = (int) Math.min(f2, ((i2 - i6) - xhcVar.r0) - getTranslationY());
        } else {
            i3 = 0;
        }
        drawable.setBounds(0, i6, getMeasuredWidth(), i8);
        drawable.draw(canvas);
        if (!xhcVar.I1) {
            if (f != 1.0f) {
                wtb.s0.setColor(xhcVar.v1);
                rectF.set(xhcVar.s0, xhcVar.r0 + i6, getMeasuredWidth() - xhcVar.s0, ol.M(24.0f) + xhcVar.r0 + i6);
                canvas.drawRoundRect(rectF, ol.M(12.0f) * f, ol.M(12.0f) * f, wtb.s0);
            }
            int M4 = ol.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i7, (getMeasuredWidth() + M4) / 2, ol.M(4.0f) + i7);
            wtb.s0.setColor(wtb.w0(null, xhcVar.y1, false));
            canvas.drawRoundRect(rectF, ol.M(2.0f), ol.M(2.0f), wtb.s0);
        }
        if (i3 > 0) {
            wtb.s0.setColor(xhcVar.v1);
        }
        if (i3 > ol.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (ol.B(wtb.v0(wtb.h5, xhcVar.H0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ol.B(wtb.v(wtb.v0(wtb.s8, xhcVar.H0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            ol.o3(xhcVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            xhc xhcVar = this.e;
            if (y < xhcVar.t1) {
                xhcVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.e.G0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i2);
        this.c = true;
        xhc xhcVar = this.e;
        r1a r1aVar = xhcVar.j1;
        int i3 = xhcVar.s0;
        setPadding(i3, ol.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (xhcVar.d) {
            M = ol.M(8.0f);
            xhcVar.n0(false);
            int i4 = xhcVar.t1;
            if (i4 != 0) {
                float f = i4;
                this.b = f;
                setTranslationY(f);
                ValueAnimator valueAnimator = this.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b, 0.0f);
                this.a = ofFloat;
                ofFloat.addUpdateListener(new s2c(this, (byte) 9));
                this.a.setDuration(250L);
                this.a.setInterpolator(hb.w);
                this.a.addListener(new jfb(this, (byte) 15));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + ol.M(8.0f);
            xhcVar.p0 = true;
        }
        if (r1aVar.getPaddingTop() != M) {
            this.c = true;
            r1aVar.setPadding(0, M, 0, 0);
            this.c = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.e.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.c) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        invalidate();
    }
}
