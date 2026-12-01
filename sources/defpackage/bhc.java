package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public class bhc extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final dhc e;

    public bhc(dhc dhcVar, Context context) {
        super(context);
        this.e = dhcVar;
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
        dhc dhcVar = this.e;
        Drawable drawable = dhcVar.m1;
        RectF rectF = dhcVar.s1;
        int M = gl.M(6.0f) + (dhcVar.t1 - dhcVar.r0);
        int M2 = (dhcVar.t1 - dhcVar.r0) - gl.M(13.0f);
        int M3 = gl.M(50.0f) + getMeasuredHeight();
        int i4 = dhcVar.r0;
        int i5 = gl.m;
        int i6 = M2 + i5;
        int i7 = M + i5;
        int i8 = (M3 + i4) - i5;
        float translationY = getTranslationY() + i4 + i6;
        int i9 = gl.m;
        boolean z3 = true;
        if (translationY < (i9 << 1)) {
            int min = (int) Math.min(i9, ((i - i6) - dhcVar.r0) - getTranslationY());
            i6 -= min;
            i8 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / gl.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + dhcVar.r0 + i6;
        float f2 = gl.m;
        if (translationY2 < f2) {
            i3 = (int) Math.min(f2, ((i2 - i6) - dhcVar.r0) - getTranslationY());
        } else {
            i3 = 0;
        }
        drawable.setBounds(0, i6, getMeasuredWidth(), i8);
        drawable.draw(canvas);
        if (!dhcVar.I1) {
            if (f != 1.0f) {
                etb.s0.setColor(dhcVar.v1);
                rectF.set(dhcVar.s0, dhcVar.r0 + i6, getMeasuredWidth() - dhcVar.s0, gl.M(24.0f) + dhcVar.r0 + i6);
                canvas.drawRoundRect(rectF, gl.M(12.0f) * f, gl.M(12.0f) * f, etb.s0);
            }
            int M4 = gl.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i7, (getMeasuredWidth() + M4) / 2, gl.M(4.0f) + i7);
            etb.s0.setColor(etb.w0(null, dhcVar.y1, false));
            canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), etb.s0);
        }
        if (i3 > 0) {
            etb.s0.setColor(dhcVar.v1);
        }
        if (i3 > gl.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (gl.B(etb.v0(etb.h5, dhcVar.H0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (gl.B(etb.v(etb.v0(etb.s8, dhcVar.H0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            gl.o3(dhcVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            dhc dhcVar = this.e;
            if (y < dhcVar.t1) {
                dhcVar.dismiss();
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
        dhc dhcVar = this.e;
        c1a c1aVar = dhcVar.j1;
        int i3 = dhcVar.s0;
        setPadding(i3, gl.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (dhcVar.d) {
            M = gl.M(8.0f);
            dhcVar.n0(false);
            int i4 = dhcVar.t1;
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
                ofFloat.addUpdateListener(new a2c(this, (byte) 9));
                this.a.setDuration(250L);
                this.a.setInterpolator(gb.w);
                this.a.addListener(new reb(this, (byte) 15));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + gl.M(8.0f);
            dhcVar.p0 = true;
        }
        if (c1aVar.getPaddingTop() != M) {
            this.c = true;
            c1aVar.setPadding(0, M, 0, 0);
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
