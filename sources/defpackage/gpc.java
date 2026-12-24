package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public class gpc extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final jpc e;

    public gpc(jpc jpcVar, Context context) {
        super(context);
        this.e = jpcVar;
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
        jpc jpcVar = this.e;
        Drawable drawable = jpcVar.m1;
        RectF rectF = jpcVar.s1;
        int M = bm.M(6.0f) + (jpcVar.t1 - jpcVar.r0);
        int M2 = (jpcVar.t1 - jpcVar.r0) - bm.M(13.0f);
        int M3 = bm.M(50.0f) + getMeasuredHeight();
        int i4 = jpcVar.r0;
        int i5 = bm.m;
        int i6 = M2 + i5;
        int i7 = M + i5;
        int i8 = (M3 + i4) - i5;
        float translationY = getTranslationY() + i4 + i6;
        int i9 = bm.m;
        boolean z3 = true;
        if (translationY < (i9 << 1)) {
            int min = (int) Math.min(i9, ((i - i6) - jpcVar.r0) - getTranslationY());
            i6 -= min;
            i8 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / bm.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + jpcVar.r0 + i6;
        float f2 = bm.m;
        if (translationY2 < f2) {
            i3 = (int) Math.min(f2, ((i2 - i6) - jpcVar.r0) - getTranslationY());
        } else {
            i3 = 0;
        }
        drawable.setBounds(0, i6, getMeasuredWidth(), i8);
        drawable.draw(canvas);
        if (!jpcVar.I1) {
            if (f != 1.0f) {
                p0c.q0.setColor(jpcVar.v1);
                rectF.set(jpcVar.s0, jpcVar.r0 + i6, getMeasuredWidth() - jpcVar.s0, bm.M(24.0f) + jpcVar.r0 + i6);
                canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, p0c.q0);
            }
            int M4 = bm.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i7, (getMeasuredWidth() + M4) / 2, bm.M(4.0f) + i7);
            p0c.q0.setColor(p0c.v0(null, jpcVar.y1, false));
            canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), p0c.q0);
        }
        if (i3 > 0) {
            p0c.q0.setColor(jpcVar.v1);
        }
        if (i3 > bm.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (bm.B(p0c.u0(p0c.b5, jpcVar.H0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (bm.B(p0c.s(p0c.u0(p0c.m8, jpcVar.H0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            bm.r3(jpcVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            jpc jpcVar = this.e;
            if (y < jpcVar.t1) {
                jpcVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.e.H0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i2);
        this.c = true;
        jpc jpcVar = this.e;
        r6a r6aVar = jpcVar.j1;
        int i3 = jpcVar.s0;
        setPadding(i3, bm.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (jpcVar.d) {
            M = bm.M(8.0f);
            jpcVar.n0(false);
            int i4 = jpcVar.t1;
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
                ofFloat.addUpdateListener(new wlb(this, (byte) 18));
                this.a.setDuration(250L);
                this.a.setInterpolator(kb.w);
                this.a.addListener(new eeb(this, (byte) 22));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + bm.M(8.0f);
            jpcVar.p0 = true;
        }
        if (r6aVar.getPaddingTop() != M) {
            this.c = true;
            r6aVar.setPadding(0, M, 0, 0);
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
