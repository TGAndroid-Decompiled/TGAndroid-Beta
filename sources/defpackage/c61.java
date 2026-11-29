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
public class c61 extends FrameLayout implements jc6, tqb {
    public int E;
    public boolean F;
    public int G;
    public int H;
    public boolean I;
    public int J;
    public z31 K;
    public float L;
    public ValueAnimator M;
    public boolean N;
    public uc6 O;
    public boolean P;
    public float Q;
    public boolean R;
    public ValueAnimator S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public int W;
    public wqb a;
    public boolean a0;
    public int b;
    public boolean b0;
    public final Paint c;
    public Drawable c0;
    public final io d;
    public float d0;
    public final io e;
    public boolean e0;
    public final io f;
    public ValueAnimator f0;
    public kj2 g0;
    public float h;
    public int h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public int l0;
    public final mn n;
    public final View r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public c61(wqb wqbVar, Context context, boolean z) {
        super(context);
        this.b = 8;
        r53 r53Var = r53.h;
        this.n = new mn(350L, r53Var);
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
        this.a = wqbVar;
        s1f.b(this, 0.02f, 1.2f);
        View view = new View(context);
        this.r = view;
        addView(view, dve.c(-1.0f, -1));
        if (z) {
            int L = hm.L(8.0f);
            int i = brb.Fi;
            int v0 = brb.v0(i, wqbVar);
            this.E = v0;
            ShapeDrawable b0 = brb.b0(L, v0);
            wrb M = asb.M(i);
            setBackground(b0);
            asb.j(this, b0, M, null, wqbVar);
        }
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(brb.v0(brb.Ji, wqbVar));
        io ioVar = new io(true, true, false, false, true);
        this.d = ioVar;
        ioVar.n(0.3f, 250L, r53Var);
        ioVar.setCallback(this);
        ioVar.w(hm.L(14.0f));
        if (z) {
            ioVar.x(hm.o());
        }
        ioVar.b = 1;
        io ioVar2 = new io(j(), true, false);
        this.e = ioVar2;
        ioVar2.n(0.3f, 250L, r53Var);
        ioVar2.setCallback(this);
        ioVar2.w(hm.L(12.0f));
        ioVar2.b = 1;
        io ioVar3 = new io(false, false, true);
        this.f = ioVar3;
        ioVar3.n(0.3f, 250L, r53Var);
        ioVar3.setCallback(this);
        ioVar3.w(hm.L(12.0f));
        ioVar3.x(hm.o());
        ioVar3.t("", true, true);
        ioVar3.b = 1;
        setWillNotDraw(false);
        updateColors();
    }

    private int getWrapWidth() {
        float f;
        float e = this.n.e(false, this.h);
        if (this.b0) {
            f = hm.L(12.0f);
        } else {
            f = 0.0f;
        }
        return getPaddingRight() + getPaddingLeft() + ((int) (b(this.f.c() + hm.L(15.66f), e) + this.d.c() + f));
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
        view.setBackground(brb.Y(i, i2, i2));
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
        io ioVar = this.f;
        if (z) {
            ioVar.a();
            int i2 = this.W;
            if (i != i2 && i > 0 && i2 > 0) {
                ValueAnimator valueAnimator = this.V;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.V = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.V = ofFloat;
                ofFloat.addUpdateListener(new a61(this, (byte) 0));
                this.V.addListener(new b61(this, (byte) 1));
                b10.o(2.0f, this.V);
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
        ioVar.t(nd6.E(i, ' '), z, true);
        invalidate();
    }

    public final void d() {
        int i;
        ShapeDrawable b0 = brb.b0(hm.L(this.b), this.E);
        if (this.y) {
            setBackground(b0);
            return;
        }
        if (this.x) {
            i = brb.ob;
        } else {
            i = brb.Fi;
        }
        wrb M = asb.M(i);
        wqb wqbVar = this.a;
        setBackground(b0);
        asb.j(this, b0, M, null, wqbVar);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final void e() {
        this.x = true;
        setFilled(true);
        if (!this.y) {
            this.E = brb.v0(brb.ob, this.a);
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
        io ioVar = this.e;
        if (z) {
            ioVar.a();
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
            ofFloat.addUpdateListener(new a61(this, (byte) 3));
            this.M.addListener(new b61(this, (byte) 0));
            this.M.setDuration(200L);
            this.M.setInterpolator(r53.f);
            this.M.start();
        } else {
            ioVar.t(charSequence, z, true);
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
            ofFloat2.addUpdateListener(new a61(this, (byte) 4));
            this.M.setDuration(200L);
            this.M.setInterpolator(r53.f);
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
        io ioVar = this.d;
        if (z) {
            ioVar.a();
        }
        ioVar.t(charSequence, z, z2);
        setContentDescription(charSequence);
        invalidate();
    }

    @Override
    public final boolean isEnabled() {
        return this.e0;
    }

    public boolean j() {
        return !(this instanceof yj1);
    }

    public final void k() {
        this.b0 = true;
        Drawable mutate = getContext().getDrawable(2131231934).mutate();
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
            uc6 uc6Var = this.O;
            if (z2) {
                if (uc6Var == null) {
                    uc6 uc6Var2 = new uc6(this.a);
                    this.O = uc6Var2;
                    uc6Var2.setCallback(this);
                    uc6 uc6Var3 = this.O;
                    uc6Var3.t = 2.0f;
                    uc6Var3.D = true;
                    uc6Var3.x.setStrokeWidth(0.0f);
                    this.O.f(brb.p1(0.02f, -1), brb.p1(0.375f, -1));
                }
                uc6 uc6Var4 = this.O;
                uc6Var4.c = -1L;
                uc6Var4.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.O.j(this.b);
                this.O.draw(canvas);
            } else if (uc6Var != null) {
                uc6Var.a();
                this.O.draw(canvas);
                if (this.O.c()) {
                    this.O.b = -1L;
                }
            }
        }
        int i3 = (this.Q > 0.0f ? 1 : (this.Q == 0.0f ? 0 : -1));
        io ioVar = this.d;
        if (i3 > 0) {
            kj2 kj2Var = this.g0;
            if (kj2Var == null) {
                kj2Var = new kj2(ioVar.a.getColor());
                this.g0 = kj2Var;
            }
            if (this.T) {
                kj2Var.setBounds(0, 0, getWidth(), getHeight());
                this.g0.setAlpha((int) (this.Q * 255.0f));
                float R1 = hm.R1(0.6f, 1.0f, this.Q);
                canvas.save();
                canvas.scale(R1, R1, getWidth() / 2.0f, getHeight() / 2.0f);
                this.g0.draw(canvas);
                canvas.restore();
            } else {
                int L = (int) ((1.0f - this.Q) * hm.L(24.0f));
                this.g0.setBounds(0, L, getWidth(), getHeight() + L);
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
                    canvas.translate(0.0f, (int) (f7 * hm.L(-24.0f)));
                    canvas.scale(1.0f, 1.0f - (this.Q * 0.4f));
                }
                z = true;
            } else {
                z = false;
            }
            float c = ioVar.c();
            float e = this.n.e(false, this.h);
            if (this.b0) {
                f = hm.L(12.0f);
            } else {
                f = 0.0f;
            }
            io ioVar2 = this.f;
            float b = b(ioVar2.c() + hm.L(15.66f), e) + c + f;
            Rect rect = hm.Q;
            rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - ioVar.e) / 2.0f) - hm.L(1.0f)), (int) te4.e(getMeasuredWidth() - b, getWidth(), 2.0f, c), (int) (((getMeasuredHeight() + ioVar.e) / 2.0f) - hm.L(1.0f)));
            rect.offset(0, (int) ((-hm.L(7.0f)) * this.L));
            ioVar.C = (int) (hm.R1(0.5f, 1.0f, this.d0) * (1.0f - this.Q) * this.h0);
            ioVar.setBounds(rect);
            ioVar.draw(canvas);
            if (this.N) {
                io ioVar3 = this.e;
                b = ioVar3.c();
                rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - ioVar3.e) / 2.0f) - hm.L(1.0f)), (int) te4.e(getMeasuredWidth() - b, getWidth(), 2.0f, b), (int) (((getMeasuredHeight() + ioVar3.e) / 2.0f) - hm.L(1.0f)));
                rect.offset(0, hm.L(11.0f));
                canvas.save();
                float R12 = hm.R1(0.1f, 1.0f, this.L);
                canvas.scale(R12, R12, rect.centerX(), rect.bottom);
                ioVar3.C = (int) (hm.R1(0.5f, 1.0f, this.d0) * (1.0f - this.Q) * 200.0f * this.L);
                ioVar3.setBounds(rect);
                ioVar3.draw(canvas);
                canvas.restore();
            }
            float z4 = bq1.z(getMeasuredWidth(), b, 2.0f, c);
            if (this.I) {
                f2 = 5.0f;
            } else {
                f2 = 2.0f;
            }
            int L2 = (int) (z4 + hm.L(f2));
            int measuredHeight = (int) ((getMeasuredHeight() - hm.L(18.0f)) / 2.0f);
            float z5 = bq1.z(getMeasuredWidth(), b, 2.0f, c);
            if (this.I) {
                i = 5;
            } else {
                i = 2;
            }
            rect.set(L2, measuredHeight, (int) (Math.max(hm.L(9.0f), ioVar2.c() + f) + z5 + hm.L(i + 8)), (int) ((hm.L(18.0f) + getMeasuredHeight()) / 2.0f));
            RectF rectF = hm.P;
            rectF.set(rect);
            if (this.U != 1.0f) {
                canvas.save();
                float f9 = this.U;
                canvas.scale(f9, f9, rect.centerX(), rect.centerY());
            }
            if (this.I) {
                float f10 = 1.0f - this.Q;
                f3 = 0.5f;
                float R13 = hm.R1(0.5f, 1.0f, this.d0);
                Paint paint = this.c;
                paint.setAlpha((int) (R13 * f10 * this.h0 * e * e));
                if (this.b0) {
                    f5 = 4.0f;
                } else {
                    f5 = 10.0f;
                }
                float L3 = hm.L(f5);
                canvas.drawRoundRect(rectF, L3, L3, paint);
            } else {
                f3 = 0.5f;
            }
            CharSequence charSequence = ioVar2.i;
            if (charSequence != null) {
                i2 = charSequence.length();
            }
            if (i2 > 1) {
                f4 = 0.3f;
            } else {
                f4 = 0.0f;
            }
            rect.offset(-hm.L(f4), -hm.L(0.4f));
            float z6 = te4.z(1.0f, this.Q, this.h0, e);
            if (this.I) {
                f3 = 1.0f;
            }
            ioVar2.C = (int) (z6 * f3);
            ioVar2.setBounds(rect);
            canvas.save();
            if (this.I && this.b0) {
                this.c0.setAlpha((int) ((1.0f - this.Q) * this.h0 * e * 1.0f));
                this.c0.setBounds(hm.L(1.0f) + rect.left, hm.L(2.0f) + rect.top, this.c0.getIntrinsicWidth() + hm.L(1.0f) + rect.left, this.c0.getIntrinsicHeight() + hm.L(2.0f) + rect.top);
                this.c0.draw(canvas);
                canvas.translate(f / 2.0f, 0.0f);
            }
            ioVar2.draw(canvas);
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
            int L = hm.L(this.b);
            this.E = i;
            setBackground(brb.b0(L, i));
            return;
        }
        this.F = true;
        this.d.u(i);
        int p1 = brb.p1(0.1f, i);
        int i2 = this.b;
        this.r.setBackground(brb.Y(p1, i2, i2));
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
        io ioVar = this.f;
        ioVar.w(hm.L(f));
        if (this.I) {
            color = this.E;
        } else {
            color = this.d.a.getColor();
        }
        ioVar.u(color);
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
            ofFloat.addUpdateListener(new a61(this, (byte) 1));
            this.f0.start();
        }
        super.setEnabled(z);
    }

    public void setFilled(boolean z) {
        if (this.s == z) {
            return;
        }
        this.s = z;
        io ioVar = this.d;
        if (z) {
            d();
            ioVar.x(hm.o());
        } else {
            setBackground(null);
            ioVar.x(null);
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
            ofFloat.addUpdateListener(new a61(this, (byte) 2));
            this.S.addListener(new y7((byte) 10, this, z));
            ValueAnimator valueAnimator2 = this.S;
            if (this.T) {
                j = 240;
            } else {
                j = 320;
            }
            valueAnimator2.setDuration(j);
            this.S.setInterpolator(r53.h);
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
        io ioVar = this.d;
        ioVar.u(i);
        if (!this.s) {
            setRippleColor(brb.p1(0.1f, ioVar.a.getColor()));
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

    @Override
    public void updateColors() {
        int i;
        int i2;
        if (!this.y) {
            if (this.x) {
                i2 = brb.ob;
            } else {
                i2 = brb.Fi;
            }
            this.E = brb.v0(i2, this.a);
        }
        boolean z = this.F;
        io ioVar = this.d;
        if (!z) {
            int i3 = this.G;
            if (i3 < 0) {
                if (this.s) {
                    if (this.x) {
                        i3 = brb.pb;
                    } else {
                        i3 = brb.Ji;
                    }
                } else {
                    i3 = brb.Fi;
                }
            }
            ioVar.u(brb.v0(i3, this.a));
        }
        if (this.s) {
            setRippleColor(brb.v0(brb.i6, this.a));
        } else if (!this.F) {
            setRippleColor(brb.p1(0.1f, ioVar.a.getColor()));
        }
        if (!this.F) {
            if (this.s) {
                if (this.x) {
                    i = brb.pb;
                } else {
                    i = brb.Ji;
                }
            } else {
                i = brb.Fi;
            }
            this.e.u(brb.v0(i, this.a));
        }
        this.f.u(this.E);
        this.c.setColor(brb.v0(brb.Ji, this.a));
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

    public c61(Context context, wqb wqbVar) {
        this(wqbVar, context, true);
    }
}
