package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public class ljc extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final njc e;

    public ljc(njc njcVar, Context context) {
        super(context);
        this.e = njcVar;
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
        njc njcVar = this.e;
        Drawable drawable = njcVar.m1;
        RectF rectF = njcVar.s1;
        int M = pl.M(6.0f) + (njcVar.t1 - njcVar.r0);
        int M2 = (njcVar.t1 - njcVar.r0) - pl.M(13.0f);
        int M3 = pl.M(50.0f) + getMeasuredHeight();
        int i4 = njcVar.r0;
        int i5 = pl.m;
        int i6 = M2 + i5;
        int i7 = M + i5;
        int i8 = (M3 + i4) - i5;
        float translationY = getTranslationY() + i4 + i6;
        int i9 = pl.m;
        boolean z3 = true;
        if (translationY < (i9 << 1)) {
            int min = (int) Math.min(i9, ((i - i6) - njcVar.r0) - getTranslationY());
            i6 -= min;
            i8 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / pl.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + njcVar.r0 + i6;
        float f2 = pl.m;
        if (translationY2 < f2) {
            i3 = (int) Math.min(f2, ((i2 - i6) - njcVar.r0) - getTranslationY());
        } else {
            i3 = 0;
        }
        drawable.setBounds(0, i6, getMeasuredWidth(), i8);
        drawable.draw(canvas);
        if (!njcVar.I1) {
            if (f != 1.0f) {
                lvb.s0.setColor(njcVar.v1);
                rectF.set(njcVar.s0, njcVar.r0 + i6, getMeasuredWidth() - njcVar.s0, pl.M(24.0f) + njcVar.r0 + i6);
                canvas.drawRoundRect(rectF, pl.M(12.0f) * f, pl.M(12.0f) * f, lvb.s0);
            }
            int M4 = pl.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i7, (getMeasuredWidth() + M4) / 2, pl.M(4.0f) + i7);
            lvb.s0.setColor(lvb.w0(null, njcVar.y1, false));
            canvas.drawRoundRect(rectF, pl.M(2.0f), pl.M(2.0f), lvb.s0);
        }
        if (i3 > 0) {
            lvb.s0.setColor(njcVar.v1);
        }
        if (i3 > pl.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (pl.B(lvb.v0(lvb.h5, njcVar.H0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (pl.B(lvb.v(lvb.v0(lvb.s8, njcVar.H0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            pl.p3(njcVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            njc njcVar = this.e;
            if (y < njcVar.t1) {
                njcVar.dismiss();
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
        njc njcVar = this.e;
        y2a y2aVar = njcVar.j1;
        int i3 = njcVar.s0;
        setPadding(i3, pl.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (njcVar.d) {
            M = pl.M(8.0f);
            njcVar.n0(false);
            int i4 = njcVar.t1;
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
                ofFloat.addUpdateListener(new wwb(this, (byte) 13));
                this.a.setDuration(250L);
                this.a.setInterpolator(hb.w);
                this.a.addListener(new kcb(this, (byte) 19));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + pl.M(8.0f);
            njcVar.p0 = true;
        }
        if (y2aVar.getPaddingTop() != M) {
            this.c = true;
            y2aVar.setPadding(0, M, 0, 0);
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
