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
public class g61 extends FrameLayout implements af6, kvb {
    public int E;
    public boolean F;
    public int G;
    public int H;
    public boolean I;
    public int J;
    public d41 K;
    public float L;
    public ValueAnimator M;
    public boolean N;
    public lf6 O;
    public boolean P;
    public float Q;
    public boolean R;
    public ValueAnimator S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public int W;
    public nvb a;
    public boolean a0;
    public int b;
    public boolean b0;
    public final Paint c;
    public Drawable c0;
    public final zn d;
    public float d0;
    public final zn e;
    public boolean e0;
    public final zn f;
    public ValueAnimator f0;
    public xj2 g0;
    public float h;
    public int h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public int l0;
    public final zm n;
    public final View r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public g61(nvb nvbVar, Context context, boolean z) {
        super(context);
        this.b = 8;
        n63 n63Var = n63.h;
        this.n = new zm(350L, n63Var);
        this.G = -1;
        this.I = true;
        this.J = 0;
        this.L = 0.0f;
        this.Q = 0.0f;
        this.U = 1.0f;
        this.d0 = 1.0f;
        this.e0 = true;
        this.h0 = 255;
        this.s = z;
        this.a = nvbVar;
        b7f.b(this, 0.02f, 1.2f);
        View view = new View(context);
        this.r = view;
        addView(view, n0f.c(-1.0f, -1));
        if (z) {
            int M = ul.M(8.0f);
            int i = svb.Di;
            int w0 = svb.w0(i, nvbVar);
            this.E = w0;
            ShapeDrawable b0 = svb.b0(M, w0);
            mwb M2 = qwb.M(i);
            setBackground(b0);
            qwb.j(this, b0, M2, null, nvbVar);
        }
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(svb.w0(svb.Hi, nvbVar));
        zn znVar = new zn(true, true, false, false, true);
        this.d = znVar;
        znVar.n(0.3f, 250L, n63Var);
        znVar.setCallback(this);
        znVar.w(ul.M(14.0f));
        if (z) {
            znVar.x(ul.o());
        }
        znVar.b = 1;
        zn znVar2 = new zn(j(), true, false);
        this.e = znVar2;
        znVar2.n(0.3f, 250L, n63Var);
        znVar2.setCallback(this);
        znVar2.w(ul.M(12.0f));
        znVar2.b = 1;
        zn znVar3 = new zn(false, false, true);
        this.f = znVar3;
        znVar3.n(0.3f, 250L, n63Var);
        znVar3.setCallback(this);
        znVar3.w(ul.M(12.0f));
        znVar3.x(ul.o());
        znVar3.t("", true, true);
        znVar3.b = 1;
        setWillNotDraw(false);
        updateColors();
    }

    private int getWrapWidth() {
        float f;
        float e = this.n.e(false, this.h);
        if (this.b0) {
            f = ul.M(12.0f);
        } else {
            f = 0.0f;
        }
        return getPaddingRight() + getPaddingLeft() + ((int) (b(this.f.c() + ul.M(15.66f), e) + this.d.c() + f));
    }

    private void setRippleColor(int i) {
        View view = this.r;
        Drawable background = view.getBackground();
        if (background != null && this.H == i) {
            return;
        }
        this.H = i;
        if (background instanceof RippleDrawable) {
            ((RippleDrawable) background).setColor(ColorStateList.valueOf(i));
            return;
        }
        int i2 = this.b;
        view.setBackground(svb.Y(i, i2, i2));
    }

    @Override
    public final boolean a() {
        return this.R;
    }

    public float b(float f, float f2) {
        return f * f2;
    }

    public final void c(int i, boolean z) {
        float f;
        zn znVar = this.f;
        if (z) {
            znVar.a();
            int i2 = this.W;
            if (i != i2 && i > 0 && i2 > 0) {
                ValueAnimator valueAnimator = this.V;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.V = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.V = ofFloat;
                ofFloat.addUpdateListener(new e61(this, (byte) 0));
                this.V.addListener(new f61(this, (byte) 1));
                f10.o(2.0f, this.V);
                this.V.setDuration(200L);
                this.V.start();
            }
        }
        this.W = i;
        if (i == 0 && !this.a0) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.h = f;
        znVar.t(fg6.E(i, ' '), z, true);
        invalidate();
    }

    public final void d() {
        int i;
        ShapeDrawable b0 = svb.b0(ul.M(this.b), this.E);
        if (this.y) {
            setBackground(b0);
            return;
        }
        if (this.x) {
            i = svb.ob;
        } else {
            i = svb.Di;
        }
        mwb M = qwb.M(i);
        nvb nvbVar = this.a;
        setBackground(b0);
        qwb.j(this, b0, M, null, nvbVar);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final void e() {
        this.x = true;
        setFilled(true);
        if (!this.y) {
            this.E = svb.w0(svb.ob, this.a);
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
        zn znVar = this.e;
        if (z) {
            znVar.a();
        }
        setContentDescription(charSequence);
        invalidate();
        if (this.N && !z2) {
            ValueAnimator valueAnimator = this.M;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.M = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L, 0.0f);
            this.M = ofFloat;
            ofFloat.addUpdateListener(new e61(this, (byte) 3));
            this.M.addListener(new f61(this, (byte) 0));
            this.M.setDuration(200L);
            this.M.setInterpolator(n63.f);
            this.M.start();
        } else {
            znVar.t(charSequence, z, true);
        }
        if (!this.N && z2) {
            this.N = true;
            ValueAnimator valueAnimator2 = this.M;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.M = null;
            }
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.L, 1.0f);
            this.M = ofFloat2;
            ofFloat2.addUpdateListener(new e61(this, (byte) 4));
            this.M.setDuration(200L);
            this.M.setInterpolator(n63.f);
            this.M.start();
        }
    }

    public TextPaint getTextPaint() {
        return this.d.a;
    }

    public final void h(CharSequence charSequence, boolean z) {
        i(charSequence, false, true);
    }

    public final void i(CharSequence charSequence, boolean z, boolean z2) {
        zn znVar = this.d;
        if (z) {
            znVar.a();
        }
        znVar.t(charSequence, z, z2);
        setContentDescription(charSequence);
        invalidate();
    }

    @Override
    public final boolean isEnabled() {
        return this.e0;
    }

    public boolean j() {
        return !(this instanceof ek1);
    }

    public final void k() {
        this.b0 = true;
        Drawable mutate = getContext().getDrawable(2131231936).mutate();
        this.c0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(this.E, PorterDuff.Mode.SRC_IN));
    }

    public final void l() {
        this.i0 = true;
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
        if (this.P) {
            boolean z2 = this.R;
            lf6 lf6Var = this.O;
            if (z2) {
                if (lf6Var == null) {
                    lf6 lf6Var2 = new lf6(this.a);
                    this.O = lf6Var2;
                    lf6Var2.setCallback(this);
                    lf6 lf6Var3 = this.O;
                    lf6Var3.t = 2.0f;
                    lf6Var3.D = true;
                    lf6Var3.x.setStrokeWidth(0.0f);
                    this.O.f(svb.r1(0.02f, -1), svb.r1(0.375f, -1));
                }
                lf6 lf6Var4 = this.O;
                lf6Var4.c = -1L;
                lf6Var4.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.O.j(this.b);
                this.O.draw(canvas);
            } else if (lf6Var != null) {
                lf6Var.a();
                this.O.draw(canvas);
                if (this.O.c()) {
                    this.O.b = -1L;
                }
            }
        }
        int i3 = (this.Q > 0.0f ? 1 : (this.Q == 0.0f ? 0 : -1));
        zn znVar = this.d;
        if (i3 > 0) {
            xj2 xj2Var = this.g0;
            if (xj2Var == null) {
                xj2Var = new xj2(znVar.a.getColor());
                this.g0 = xj2Var;
            }
            if (this.T) {
                xj2Var.setBounds(0, 0, getWidth(), getHeight());
                this.g0.setAlpha((int) (this.Q * 255.0f));
                float T1 = ul.T1(0.6f, 1.0f, this.Q);
                canvas.save();
                canvas.scale(T1, T1, getWidth() / 2.0f, getHeight() / 2.0f);
                this.g0.draw(canvas);
                canvas.restore();
            } else {
                int M = (int) ((1.0f - this.Q) * ul.M(24.0f));
                this.g0.setBounds(0, M, getWidth(), getHeight() + M);
                this.g0.setAlpha((int) (this.Q * 255.0f));
                this.g0.draw(canvas);
            }
            invalidate();
        }
        float f6 = this.Q;
        if (f6 < 1.0f) {
            if (f6 != 0.0f) {
                canvas.save();
                boolean z3 = this.T;
                float f7 = this.Q;
                if (z3) {
                    float f8 = 1.0f - (f7 * 0.2f);
                    canvas.scale(f8, f8, getWidth() / 2.0f, getHeight() / 2.0f);
                } else {
                    canvas.translate(0.0f, (int) (f7 * ul.M(-24.0f)));
                    canvas.scale(1.0f, 1.0f - (this.Q * 0.4f));
                }
                z = true;
            } else {
                z = false;
            }
            float c = znVar.c();
            float e = this.n.e(false, this.h);
            if (this.b0) {
                f = ul.M(12.0f);
            } else {
                f = 0.0f;
            }
            zn znVar2 = this.f;
            float b = b(znVar2.c() + ul.M(15.66f), e) + c + f;
            Rect rect = ul.Q;
            rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - znVar.e) / 2.0f) - ul.M(1.0f)), (int) xg4.e(getMeasuredWidth() - b, getWidth(), 2.0f, c), (int) (((getMeasuredHeight() + znVar.e) / 2.0f) - ul.M(1.0f)));
            rect.offset(0, (int) ((-ul.M(7.0f)) * this.L));
            znVar.C = (int) (ul.T1(0.5f, 1.0f, this.d0) * (1.0f - this.Q) * this.h0);
            znVar.setBounds(rect);
            znVar.draw(canvas);
            if (this.N) {
                zn znVar3 = this.e;
                b = znVar3.c();
                rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - znVar3.e) / 2.0f) - ul.M(1.0f)), (int) xg4.e(getMeasuredWidth() - b, getWidth(), 2.0f, b), (int) (((getMeasuredHeight() + znVar3.e) / 2.0f) - ul.M(1.0f)));
                rect.offset(0, ul.M(11.0f));
                canvas.save();
                float T12 = ul.T1(0.1f, 1.0f, this.L);
                canvas.scale(T12, T12, rect.centerX(), rect.bottom);
                znVar3.C = (int) (ul.T1(0.5f, 1.0f, this.d0) * (1.0f - this.Q) * 200.0f * this.L);
                znVar3.setBounds(rect);
                znVar3.draw(canvas);
                canvas.restore();
            }
            float y = iq1.y(getMeasuredWidth(), b, 2.0f, c);
            if (this.I) {
                f2 = 5.0f;
            } else {
                f2 = 2.0f;
            }
            int M2 = (int) (y + ul.M(f2));
            int measuredHeight = (int) ((getMeasuredHeight() - ul.M(18.0f)) / 2.0f);
            float y2 = iq1.y(getMeasuredWidth(), b, 2.0f, c);
            if (this.I) {
                i = 5;
            } else {
                i = 2;
            }
            rect.set(M2, measuredHeight, (int) (Math.max(ul.M(9.0f), znVar2.c() + f) + y2 + ul.M(i + 8)), (int) ((ul.M(18.0f) + getMeasuredHeight()) / 2.0f));
            RectF rectF = ul.P;
            rectF.set(rect);
            if (this.U != 1.0f) {
                canvas.save();
                float f9 = this.U;
                canvas.scale(f9, f9, rect.centerX(), rect.centerY());
            }
            if (this.I) {
                float f10 = 1.0f - this.Q;
                f3 = 0.5f;
                float T13 = ul.T1(0.5f, 1.0f, this.d0);
                Paint paint = this.c;
                paint.setAlpha((int) (T13 * f10 * this.h0 * e * e));
                if (this.b0) {
                    f5 = 4.0f;
                } else {
                    f5 = 10.0f;
                }
                float M3 = ul.M(f5);
                canvas.drawRoundRect(rectF, M3, M3, paint);
            } else {
                f3 = 0.5f;
            }
            CharSequence charSequence = znVar2.i;
            if (charSequence != null) {
                i2 = charSequence.length();
            }
            if (i2 > 1) {
                f4 = 0.3f;
            } else {
                f4 = 0.0f;
            }
            rect.offset(-ul.M(f4), -ul.M(0.4f));
            float z4 = xg4.z(1.0f, this.Q, this.h0, e);
            if (this.I) {
                f3 = 1.0f;
            }
            znVar2.C = (int) (z4 * f3);
            znVar2.setBounds(rect);
            canvas.save();
            if (this.I && this.b0) {
                this.c0.setAlpha((int) ((1.0f - this.Q) * this.h0 * e * 1.0f));
                this.c0.setBounds(ul.M(1.0f) + rect.left, ul.M(2.0f) + rect.top, this.c0.getIntrinsicWidth() + ul.M(1.0f) + rect.left, this.c0.getIntrinsicHeight() + ul.M(2.0f) + rect.top);
                this.c0.draw(canvas);
                canvas.translate(f / 2.0f, 0.0f);
            }
            znVar2.draw(canvas);
            canvas.restore();
            if (this.U != 1.0f) {
                canvas.restore();
            }
            if (z) {
                canvas.restore();
            }
        }
        if (this.w && this.l0 != (wrapWidth = getWrapWidth())) {
            this.l0 = wrapWidth;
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
            this.l0 = wrapWidth;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(wrapWidth, View.MeasureSpec.getSize(i)), 1073741824), i2);
            View view = this.r;
            if (view != null) {
                view.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            }
        } else if (this.k0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(Math.max(this.d.c() + getPaddingLeft() + getPaddingRight(), this.j0), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setColor(int i) {
        if (this.s) {
            this.y = true;
            int M = ul.M(this.b);
            this.E = i;
            setBackground(svb.b0(M, i));
            return;
        }
        this.F = true;
        this.d.u(i);
        int r1 = svb.r1(0.1f, i);
        int i2 = this.b;
        this.r.setBackground(svb.Y(r1, i2, i2));
    }

    public void setCountFilled(boolean z) {
        float f;
        int color;
        this.I = z;
        if (z) {
            f = 12.0f;
        } else {
            f = 14.0f;
        }
        zn znVar = this.f;
        znVar.w(ul.M(f));
        if (this.I) {
            color = this.E;
        } else {
            color = this.d.a.getColor();
        }
        znVar.u(color);
    }

    public void setCounterColor(int i) {
        this.f.u(i);
        this.c0.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public void setEnabled(boolean z) {
        float f;
        if (this.e0 != z) {
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f0 = null;
            }
            float f2 = this.d0;
            this.e0 = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.f0 = ofFloat;
            ofFloat.addUpdateListener(new e61(this, (byte) 1));
            this.f0.start();
        }
        super.setEnabled(z);
    }

    public void setFilled(boolean z) {
        if (this.s == z) {
            return;
        }
        this.s = z;
        zn znVar = this.d;
        if (z) {
            d();
            znVar.x(ul.o());
        } else {
            setBackground(null);
            znVar.x(null);
        }
        updateColors();
    }

    public void setFlickeringLoading(boolean z) {
        this.P = z;
    }

    public void setGlobalAlpha(float f) {
        this.h0 = (int) (f * 255.0f);
    }

    @Override
    public void setLoading(boolean z) {
        float f;
        long j;
        if (this.R != z) {
            if (this.P) {
                this.R = z;
                invalidate();
                return;
            }
            ValueAnimator valueAnimator = this.S;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.S = null;
            }
            float f2 = this.Q;
            this.R = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.S = ofFloat;
            ofFloat.addUpdateListener(new e61(this, (byte) 2));
            this.S.addListener(new a8((byte) 10, this, z));
            ValueAnimator valueAnimator2 = this.S;
            if (this.T) {
                j = 240;
            } else {
                j = 320;
            }
            valueAnimator2.setDuration(j);
            this.S.setInterpolator(n63.h);
            this.S.start();
        }
    }

    public void setMinWidth(int i) {
        this.k0 = true;
        this.j0 = i;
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
        this.T = z;
    }

    public void setShowZero(boolean z) {
        this.a0 = z;
    }

    public void setText(CharSequence charSequence) {
        i(charSequence, false, true);
    }

    public void setTextAlpha(float f) {
        this.d.C = (int) (f * 255.0f);
    }

    public void setTextColor(int i) {
        this.G = -1;
        this.F = true;
        zn znVar = this.d;
        znVar.u(i);
        if (!this.s) {
            setRippleColor(svb.r1(0.1f, znVar.a.getColor()));
        }
    }

    public void setTextColorKey(int i) {
        this.G = i;
        this.F = false;
        updateColors();
    }

    public void setUseWrapContent(boolean z) {
        this.w = z;
    }

    public void updateColors() {
        int i;
        int i2;
        if (!this.y) {
            if (this.x) {
                i2 = svb.ob;
            } else {
                i2 = svb.Di;
            }
            this.E = svb.w0(i2, this.a);
        }
        boolean z = this.F;
        zn znVar = this.d;
        if (!z) {
            int i3 = this.G;
            if (i3 < 0) {
                if (this.s) {
                    if (this.x) {
                        i3 = svb.pb;
                    } else {
                        i3 = svb.Hi;
                    }
                } else {
                    i3 = svb.Di;
                }
            }
            znVar.u(svb.w0(i3, this.a));
        }
        if (this.s) {
            setRippleColor(svb.w0(svb.i6, this.a));
        } else if (!this.F) {
            setRippleColor(svb.r1(0.1f, znVar.a.getColor()));
        }
        if (!this.F) {
            if (this.s) {
                if (this.x) {
                    i = svb.pb;
                } else {
                    i = svb.Hi;
                }
            } else {
                i = svb.Di;
            }
            this.e.u(svb.w0(i, this.a));
        }
        this.f.u(this.E);
        this.c.setColor(svb.w0(svb.Hi, this.a));
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.O != drawable && this.d != drawable && this.e != drawable && this.f != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public g61(Context context, nvb nvbVar) {
        this(nvbVar, context, true);
    }
}
