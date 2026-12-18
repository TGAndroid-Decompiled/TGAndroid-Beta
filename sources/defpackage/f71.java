package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
public class f71 extends FrameLayout implements jm6, c6c {
    public int H;
    public boolean I;
    public int J;
    public int K;
    public boolean L;
    public int M;
    public m21 N;
    public float O;
    public ValueAnimator P;
    public boolean Q;
    public um6 R;
    public boolean S;
    public float T;
    public boolean U;
    public ValueAnimator V;
    public boolean W;
    public f6c a;
    public float a0;
    public int b;
    public ValueAnimator b0;
    public final Paint c;
    public int c0;
    public final jo d;
    public boolean d0;
    public final jo e;
    public boolean e0;
    public final jo f;
    public Drawable f0;
    public float g0;
    public float h;
    public boolean h0;
    public ValueAnimator i0;
    public ql2 j0;
    public int k0;
    public boolean l0;
    public int m0;
    public final hn n;
    public boolean n0;
    public int o0;
    public final View r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public f71(f6c f6cVar, Context context, boolean z) {
        super(context);
        this.b = 8;
        i83 i83Var = i83.h;
        this.n = new hn(350L, i83Var);
        this.J = -1;
        this.L = true;
        this.M = 0;
        this.O = 0.0f;
        this.T = 0.0f;
        this.a0 = 1.0f;
        this.g0 = 1.0f;
        this.h0 = true;
        this.k0 = 255;
        this.s = z;
        this.a = f6cVar;
        nkf.b(this, 0.02f, 1.2f);
        View view = new View(context);
        this.r = view;
        addView(view, zdf.c(-1.0f, -1));
        if (z) {
            int M = cm.M(8.0f);
            int i = j6c.xi;
            int u0 = j6c.u0(i, f6cVar);
            this.H = u0;
            ShapeDrawable Y = j6c.Y(M, u0);
            i7c M2 = m7c.M(i);
            setBackground(Y);
            m7c.j(this, Y, M2, null, f6cVar);
        }
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(j6c.u0(j6c.Bi, f6cVar));
        jo joVar = new jo(true, true, false, false, true);
        this.d = joVar;
        joVar.n(0.3f, 250L, i83Var);
        joVar.setCallback(this);
        joVar.w(cm.M(14.0f));
        if (z) {
            joVar.x(cm.o());
        }
        joVar.b = 1;
        jo joVar2 = new jo(j(), true, false);
        this.e = joVar2;
        joVar2.n(0.3f, 250L, i83Var);
        joVar2.setCallback(this);
        joVar2.w(cm.M(12.0f));
        joVar2.b = 1;
        jo joVar3 = new jo(false, false, true);
        this.f = joVar3;
        joVar3.n(0.3f, 250L, i83Var);
        joVar3.setCallback(this);
        joVar3.w(cm.M(12.0f));
        joVar3.x(cm.o());
        joVar3.t("", true, true);
        joVar3.b = 1;
        setWillNotDraw(false);
        updateColors();
    }

    private int getWrapWidth() {
        float f;
        float e = this.n.e(false, this.h);
        if (this.e0) {
            f = cm.M(12.0f);
        } else {
            f = 0.0f;
        }
        return getPaddingRight() + getPaddingLeft() + ((int) (b(this.f.c() + cm.M(15.66f), e) + this.d.c() + f));
    }

    private void setRippleColor(int i) {
        View view = this.r;
        Drawable background = view.getBackground();
        if (background != null && this.K == i) {
            return;
        }
        this.K = i;
        if (background instanceof RippleDrawable) {
            ((RippleDrawable) background).setColor(ColorStateList.valueOf(i));
            return;
        }
        int i2 = this.b;
        view.setBackground(j6c.V(i, i2, i2));
    }

    @Override
    public final boolean a() {
        return this.U;
    }

    public float b(float f, float f2) {
        return f * f2;
    }

    public final void c(int i, boolean z) {
        float f;
        jo joVar = this.f;
        if (z) {
            joVar.a();
            int i2 = this.c0;
            if (i != i2 && i > 0 && i2 > 0) {
                ValueAnimator valueAnimator = this.b0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.b0 = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.b0 = ofFloat;
                ofFloat.addUpdateListener(new d71(this, (byte) 0));
                this.b0.addListener(new e71(this, (byte) 1));
                y40.p(2.0f, this.b0);
                this.b0.setDuration(200L);
                this.b0.start();
            }
        }
        this.c0 = i;
        if (i == 0 && !this.d0) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.h = f;
        joVar.t(on6.E(i, ' '), z, true);
        invalidate();
    }

    public final void d() {
        int i;
        ShapeDrawable Y = j6c.Y(cm.M(this.b), this.H);
        if (this.y) {
            setBackground(Y);
            return;
        }
        if (this.x) {
            i = j6c.ib;
        } else {
            i = j6c.xi;
        }
        i7c M = m7c.M(i);
        f6c f6cVar = this.a;
        setBackground(Y);
        m7c.j(this, Y, M, null, f6cVar);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final void e() {
        this.x = true;
        setFilled(true);
        if (!this.y) {
            this.H = j6c.u0(j6c.ib, this.a);
            d();
        }
        updateColors();
    }

    public final void f() {
        setRoundRadius(24);
    }

    public final void g(CharSequence charSequence, boolean z) {
        boolean z2;
        if (charSequence != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        jo joVar = this.e;
        if (z) {
            joVar.a();
        }
        setContentDescription(charSequence);
        invalidate();
        if (this.Q && !z2) {
            ValueAnimator valueAnimator = this.P;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.P = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.O, 0.0f);
            this.P = ofFloat;
            ofFloat.addUpdateListener(new d71(this, (byte) 3));
            this.P.addListener(new e71(this, (byte) 0));
            this.P.setDuration(200L);
            this.P.setInterpolator(i83.f);
            this.P.start();
        } else {
            joVar.t(charSequence, z, true);
        }
        if (!this.Q && z2) {
            this.Q = true;
            ValueAnimator valueAnimator2 = this.P;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.P = null;
            }
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.O, 1.0f);
            this.P = ofFloat2;
            ofFloat2.addUpdateListener(new d71(this, (byte) 4));
            this.P.setDuration(200L);
            this.P.setInterpolator(i83.f);
            this.P.start();
        }
    }

    public TextPaint getTextPaint() {
        return this.d.a;
    }

    public final void h(CharSequence charSequence, boolean z) {
        i(charSequence, false, true);
    }

    public final void i(CharSequence charSequence, boolean z, boolean z2) {
        jo joVar = this.d;
        if (z) {
            joVar.a();
        }
        joVar.t(charSequence, z, z2);
        setContentDescription(charSequence);
        invalidate();
    }

    @Override
    public final boolean isEnabled() {
        return this.h0;
    }

    public boolean j() {
        return !(this instanceof gl1);
    }

    public final void k() {
        this.e0 = true;
        Drawable mutate = getContext().getDrawable(2131231941).mutate();
        this.f0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(this.H, PorterDuff.Mode.SRC_IN));
    }

    public final void l() {
        this.l0 = true;
    }

    @Override
    public void onDraw(Canvas canvas) {
        int wrapWidth;
        boolean z;
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        float f5;
        this.r.draw(canvas);
        int i2 = 0;
        if (this.S) {
            boolean z2 = this.U;
            um6 um6Var = this.R;
            if (z2) {
                if (um6Var == null) {
                    um6 um6Var2 = new um6(this.a);
                    this.R = um6Var2;
                    um6Var2.setCallback(this);
                    um6 um6Var3 = this.R;
                    um6Var3.t = 2.0f;
                    um6Var3.D = true;
                    um6Var3.x.setStrokeWidth(0.0f);
                    this.R.g(j6c.p1(0.02f, -1), j6c.p1(0.375f, -1));
                }
                um6 um6Var4 = this.R;
                um6Var4.c = -1L;
                um6Var4.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.R.k(this.b);
                this.R.draw(canvas);
            } else if (um6Var != null) {
                um6Var.a();
                this.R.draw(canvas);
                if (this.R.c()) {
                    this.R.b = -1L;
                }
            }
        }
        int i3 = (this.T > 0.0f ? 1 : (this.T == 0.0f ? 0 : -1));
        jo joVar = this.d;
        if (i3 > 0) {
            ql2 ql2Var = this.j0;
            if (ql2Var == null) {
                ql2Var = new ql2(joVar.a.getColor());
                this.j0 = ql2Var;
            }
            if (this.W) {
                ql2Var.setBounds(0, 0, getWidth(), getHeight());
                this.j0.setAlpha((int) (this.T * 255.0f));
                float U1 = cm.U1(0.6f, 1.0f, this.T);
                canvas.save();
                canvas.scale(U1, U1, getWidth() / 2.0f, getHeight() / 2.0f);
                this.j0.draw(canvas);
                canvas.restore();
            } else {
                int M = (int) ((1.0f - this.T) * cm.M(24.0f));
                this.j0.setBounds(0, M, getWidth(), getHeight() + M);
                this.j0.setAlpha((int) (this.T * 255.0f));
                this.j0.draw(canvas);
            }
            invalidate();
        }
        float f6 = this.T;
        if (f6 < 1.0f) {
            if (f6 != 0.0f) {
                canvas.save();
                boolean z3 = this.W;
                float f7 = this.T;
                if (z3) {
                    float f8 = 1.0f - (f7 * 0.2f);
                    canvas.scale(f8, f8, getWidth() / 2.0f, getHeight() / 2.0f);
                } else {
                    canvas.translate(0.0f, (int) (f7 * cm.M(-24.0f)));
                    canvas.scale(1.0f, 1.0f - (this.T * 0.4f));
                }
                z = true;
            } else {
                z = false;
            }
            float c = joVar.c();
            float e = this.n.e(false, this.h);
            if (this.e0) {
                f = cm.M(12.0f);
            } else {
                f = 0.0f;
            }
            jo joVar2 = this.f;
            float b = b(joVar2.c() + cm.M(15.66f), e) + c + f;
            Rect rect = cm.Q;
            rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - joVar.e) / 2.0f) - cm.M(1.0f)), (int) nk4.x(getMeasuredWidth() - b, getWidth(), 2.0f, c), (int) (((getMeasuredHeight() + joVar.e) / 2.0f) - cm.M(1.0f)));
            rect.offset(0, (int) ((-cm.M(7.0f)) * this.O));
            joVar.C = (int) (cm.U1(0.5f, 1.0f, this.g0) * (1.0f - this.T) * this.k0);
            joVar.setBounds(rect);
            joVar.draw(canvas);
            if (this.Q) {
                jo joVar3 = this.e;
                b = joVar3.c();
                rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - joVar3.e) / 2.0f) - cm.M(1.0f)), (int) nk4.x(getMeasuredWidth() - b, getWidth(), 2.0f, b), (int) (((getMeasuredHeight() + joVar3.e) / 2.0f) - cm.M(1.0f)));
                rect.offset(0, cm.M(11.0f));
                canvas.save();
                float U12 = cm.U1(0.1f, 1.0f, this.O);
                canvas.scale(U12, U12, rect.centerX(), rect.bottom);
                joVar3.C = (int) (cm.U1(0.5f, 1.0f, this.g0) * (1.0f - this.T) * 200.0f * this.O);
                joVar3.setBounds(rect);
                joVar3.draw(canvas);
                canvas.restore();
            }
            float x = fr1.x(getMeasuredWidth(), b, 2.0f, c);
            if (this.L) {
                f2 = 5.0f;
            } else {
                f2 = 2.0f;
            }
            int M2 = (int) (x + cm.M(f2));
            int measuredHeight = (int) ((getMeasuredHeight() - cm.M(18.0f)) / 2.0f);
            float x2 = fr1.x(getMeasuredWidth(), b, 2.0f, c);
            if (this.L) {
                i = 5;
            } else {
                i = 2;
            }
            rect.set(M2, measuredHeight, (int) (Math.max(cm.M(9.0f), joVar2.c() + f) + x2 + cm.M(i + 8)), (int) ((cm.M(18.0f) + getMeasuredHeight()) / 2.0f));
            RectF rectF = cm.P;
            rectF.set(rect);
            if (this.a0 != 1.0f) {
                canvas.save();
                float f9 = this.a0;
                canvas.scale(f9, f9, rect.centerX(), rect.centerY());
            }
            if (this.L) {
                float f10 = 1.0f - this.T;
                f3 = 0.5f;
                float U13 = cm.U1(0.5f, 1.0f, this.g0);
                Paint paint = this.c;
                paint.setAlpha((int) (U13 * f10 * this.k0 * e * e));
                if (this.e0) {
                    f5 = 4.0f;
                } else {
                    f5 = 10.0f;
                }
                float M3 = cm.M(f5);
                canvas.drawRoundRect(rectF, M3, M3, paint);
            } else {
                f3 = 0.5f;
            }
            CharSequence charSequence = joVar2.i;
            if (charSequence != null) {
                i2 = charSequence.length();
            }
            if (i2 > 1) {
                f4 = 0.3f;
            } else {
                f4 = 0.0f;
            }
            rect.offset(-cm.M(f4), -cm.M(0.4f));
            float h = nk4.h(1.0f, this.T, this.k0, e);
            if (this.L) {
                f3 = 1.0f;
            }
            joVar2.C = (int) (h * f3);
            joVar2.setBounds(rect);
            canvas.save();
            if (this.L && this.e0) {
                this.f0.setAlpha((int) ((1.0f - this.T) * this.k0 * e * 1.0f));
                this.f0.setBounds(cm.M(1.0f) + rect.left, cm.M(2.0f) + rect.top, this.f0.getIntrinsicWidth() + cm.M(1.0f) + rect.left, this.f0.getIntrinsicHeight() + cm.M(2.0f) + rect.top);
                this.f0.draw(canvas);
                canvas.translate(f / 2.0f, 0.0f);
            }
            joVar2.draw(canvas);
            canvas.restore();
            if (this.a0 != 1.0f) {
                canvas.restore();
            }
            if (z) {
                canvas.restore();
            }
        }
        if (this.w && this.o0 != (wrapWidth = getWrapWidth())) {
            this.o0 = wrapWidth;
            requestLayout();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.s && isClickable() && getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public void onMeasure(int i, int i2) {
        if (this.w) {
            int wrapWidth = getWrapWidth();
            this.o0 = wrapWidth;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(wrapWidth, View.MeasureSpec.getSize(i)), 1073741824), i2);
            View view = this.r;
            if (view != null) {
                view.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            }
        } else if (this.n0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(Math.max(this.d.c() + getPaddingLeft() + getPaddingRight(), this.m0), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setColor(int i) {
        if (this.s) {
            this.y = true;
            int M = cm.M(this.b);
            this.H = i;
            setBackground(j6c.Y(M, i));
            return;
        }
        this.I = true;
        this.d.u(i);
        int p1 = j6c.p1(0.1f, i);
        int i2 = this.b;
        this.r.setBackground(j6c.V(p1, i2, i2));
    }

    public void setCountFilled(boolean z) {
        float f;
        int color;
        this.L = z;
        if (z) {
            f = 12.0f;
        } else {
            f = 14.0f;
        }
        jo joVar = this.f;
        joVar.w(cm.M(f));
        if (this.L) {
            color = this.H;
        } else {
            color = this.d.a.getColor();
        }
        joVar.u(color);
    }

    public void setCounterColor(int i) {
        this.f.u(i);
        this.f0.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public void setEnabled(boolean z) {
        float f;
        if (this.h0 != z) {
            ValueAnimator valueAnimator = this.i0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.i0 = null;
            }
            float f2 = this.g0;
            this.h0 = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.i0 = ofFloat;
            ofFloat.addUpdateListener(new d71(this, (byte) 1));
            this.i0.start();
        }
        super.setEnabled(z);
    }

    public void setFilled(boolean z) {
        if (this.s == z) {
            return;
        }
        this.s = z;
        jo joVar = this.d;
        if (z) {
            d();
            joVar.x(cm.o());
        } else {
            setBackground(null);
            joVar.x(null);
        }
        updateColors();
    }

    public void setFlickeringLoading(boolean z) {
        this.S = z;
    }

    public void setGlobalAlpha(float f) {
        this.k0 = (int) (f * 255.0f);
    }

    @Override
    public void setLoading(boolean z) {
        float f;
        long j;
        if (this.U != z) {
            if (this.S) {
                this.U = z;
                invalidate();
                return;
            }
            ValueAnimator valueAnimator = this.V;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.V = null;
            }
            float f2 = this.T;
            this.U = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.V = ofFloat;
            ofFloat.addUpdateListener(new d71(this, (byte) 2));
            this.V.addListener(new a8((byte) 9, this, z));
            ValueAnimator valueAnimator2 = this.V;
            if (this.W) {
                j = 240;
            } else {
                j = 320;
            }
            valueAnimator2.setDuration(j);
            this.V.setInterpolator(i83.h);
            this.V.start();
        }
    }

    public void setMinWidth(int i) {
        this.n0 = true;
        this.m0 = i;
    }

    public void setRoundRadius(int i) {
        this.b = i;
        if (this.s) {
            d();
        } else {
            setBackground(null);
        }
        this.r.setBackground(null);
        updateColors();
    }

    public void setScaleLoading(boolean z) {
        this.W = z;
    }

    public void setShowZero(boolean z) {
        this.d0 = z;
    }

    public void setText(CharSequence charSequence) {
        i(charSequence, false, true);
    }

    public void setTextAlpha(float f) {
        this.d.C = (int) (f * 255.0f);
    }

    public void setTextColor(int i) {
        this.J = -1;
        this.I = true;
        jo joVar = this.d;
        joVar.u(i);
        if (!this.s) {
            setRippleColor(j6c.p1(0.1f, joVar.a.getColor()));
        }
    }

    public void setTextColorKey(int i) {
        this.J = i;
        this.I = false;
        updateColors();
    }

    public void setUseWrapContent(boolean z) {
        this.w = z;
    }

    @Override
    public void updateColors() {
        int i;
        int i2;
        if (!this.y) {
            if (this.x) {
                i2 = j6c.ib;
            } else {
                i2 = j6c.xi;
            }
            this.H = j6c.u0(i2, this.a);
        }
        boolean z = this.I;
        jo joVar = this.d;
        if (!z) {
            int i3 = this.J;
            if (i3 < 0) {
                if (this.s) {
                    if (this.x) {
                        i3 = j6c.jb;
                    } else {
                        i3 = j6c.Bi;
                    }
                } else {
                    i3 = j6c.xi;
                }
            }
            joVar.u(j6c.u0(i3, this.a));
        }
        if (this.s) {
            setRippleColor(j6c.u0(j6c.c6, this.a));
        } else if (!this.I) {
            setRippleColor(j6c.p1(0.1f, joVar.a.getColor()));
        }
        if (!this.I) {
            if (this.s) {
                if (this.x) {
                    i = j6c.jb;
                } else {
                    i = j6c.Bi;
                }
            } else {
                i = j6c.xi;
            }
            this.e.u(j6c.u0(i, this.a));
        }
        this.f.u(this.H);
        this.c.setColor(j6c.u0(j6c.Bi, this.a));
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.R != drawable && this.d != drawable && this.e != drawable && this.f != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public f71(Context context, f6c f6cVar) {
        this(f6cVar, context, true);
    }
}
