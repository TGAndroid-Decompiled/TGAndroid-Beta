package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import j$.util.Objects;
import org.telegram.messenger.Utilities;
import org.telegram.ui.z;
public abstract class ve1 extends re1 {
    public boolean V0;
    public final ImageView W0;
    public boolean X0;
    public final ImageView Y0;
    public final qe1 Z0;
    public d76 a1;
    public final ud b1;
    public final ImageView c1;
    public ss5 d1;
    public int e1;
    public final int[] f1;
    public final ss5 g1;
    public final Runnable h1;
    public final RectF i1;
    public final Drawable j1;
    public final jp k1;
    public final t71 l1;
    public ho0 m1;
    public final io n1;
    public final io o1;
    public final io p1;
    public boolean q1;
    public boolean r1;
    public final se1 s1;
    public boolean t1;
    public cxc u1;
    public boolean v1;

    public ve1(Context context, z zVar, j5b j5bVar, FrameLayout frameLayout, z6c z6cVar, so0 so0Var, Runnable runnable) {
        super(context, zVar, j5bVar, frameLayout, z6cVar, so0Var);
        int i;
        float f;
        float f2;
        float f3;
        int i2;
        float f4;
        float f5;
        int i3;
        float f6;
        int i4;
        this.e1 = 0;
        this.f1 = new int[]{Integer.MAX_VALUE, 3, 10, 30, 0};
        this.i1 = new RectF();
        jp jpVar = new jp(false, false, false);
        this.k1 = jpVar;
        this.l1 = new t71(this);
        k93 k93Var = k93.h;
        this.n1 = new io(this, 0L, 350L, k93Var);
        this.o1 = new io(this, 0L, 350L, k93Var);
        this.p1 = new io(this, 0L, 350L, k93Var);
        this.s1 = new se1(this, (byte) 0);
        this.h1 = runnable;
        jpVar.w(cn.M(14.0f));
        jpVar.N = cn.q.x;
        jpVar.u(-1);
        boolean z = this instanceof nr8;
        if (z) {
            jpVar.t(uo6.M0(2131747959, null), true, true);
            this.j1 = context.getResources().getDrawable(2131231852);
        } else {
            jpVar.t(uo6.M0(2131747958, null), true, true);
            this.j1 = context.getResources().getDrawable(2131231851);
        }
        ImageView imageView = new ImageView(context);
        this.W0 = imageView;
        imageView.setImageResource(2131231085);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(d7c.d0(1090519039, 1, cn.M(18.0f)));
        C(false);
        if (z) {
            i = 48;
        } else {
            i = 80;
        }
        int i5 = i | 3;
        if (z) {
            f = 6.0f;
        } else {
            f = 0.0f;
        }
        if (z) {
            f3 = 0.0f;
            f2 = 0.0f;
        } else {
            f2 = 6.0f;
            f3 = 0.0f;
        }
        float f7 = f3;
        addView(imageView, eff.d(44, 44.0f, i5, 14.0f, f, 0.0f, f2));
        ImageView imageView2 = new ImageView(context);
        this.Y0 = imageView2;
        qe1 qe1Var = new qe1(5);
        this.Z0 = qe1Var;
        imageView2.setImageDrawable(qe1Var);
        imageView2.setBackground(d7c.d0(1090519039, 1, cn.M(18.0f)));
        imageView2.setScaleType(scaleType);
        E(false, false);
        if (z) {
            i2 = 48;
        } else {
            i2 = 80;
        }
        int i6 = i2 | 5;
        if (z) {
            f4 = 6.0f;
        } else {
            f4 = f7;
        }
        if (z) {
            f5 = f7;
        } else {
            f5 = 6.0f;
        }
        addView(imageView2, eff.d(44, 44.0f, i6, 0.0f, f4, 10.0f, f5));
        if (z) {
            i3 = 1;
        } else {
            i3 = 3;
        }
        ss5 ss5Var = new ss5(context, i3);
        this.g1 = ss5Var;
        ss5Var.s(12.0f);
        int M = cn.M(12.0f);
        if (z) {
            f6 = 8.0f;
        } else {
            f6 = f7;
        }
        ss5Var.setPadding(M, cn.M(f6), cn.M(12.0f), cn.M(z ? f7 : 8.0f));
        ss5Var.p(1.0f, -21.0f);
        ss5Var.r(true);
        if (z) {
            i4 = 48;
        } else {
            i4 = 80;
        }
        addView(ss5Var, eff.e(-1, 80, i4 | 5));
        ImageView imageView3 = new ImageView(context);
        this.c1 = imageView3;
        ud udVar = new ud(context);
        this.b1 = udVar;
        imageView3.setImageDrawable(udVar);
        imageView3.setScaleType(scaleType);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1140850689, PorterDuff.Mode.MULTIPLY));
        imageView3.setBackground(d7c.d0(1090519039, 1, cn.M(16.0f)));
        addView(imageView3, eff.d(44, 44.0f, 53, 8.0f, 0.0f, 8.0f, 0.0f));
        imageView3.setContentDescription(uo6.M0(2131755003, null));
        slf.a(imageView3);
        this.f.getEditText().addTextChangedListener(new d7(this, (byte) 4));
        imageView3.setVisibility(8);
        imageView3.setAlpha(f7);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        imageView3.setOnClickListener(new x91(this, (byte) 6));
        imageView2.setOnClickListener(new te1(this, zVar, (byte) 0));
    }

    public abstract void A();

    public abstract void B();

    public final void C(boolean z) {
        int i;
        float f;
        this.V0 = z;
        ImageView imageView = this.W0;
        imageView.animate().cancel();
        int i2 = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        float f2 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        imageView.setAlpha(f);
        if (!z) {
            f2 = cn.M(-8.0f);
        }
        imageView.setTranslationX(f2);
        le1 le1Var = this.f;
        le1Var.getEditText().setTranslationX(cn.Y1(this.r0, getEditTextLeft() + cn.M(-26.0f), cn.M(2.0f)));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) le1Var.getLayoutParams();
        if (this.V0 && this.X0) {
            i2 = 33;
        }
        marginLayoutParams.rightMargin = cn.M(32 + i2);
        le1Var.setLayoutParams(marginLayoutParams);
    }

    public final void D(boolean z, boolean z2) {
        if (this.q1 == z && z2) {
            return;
        }
        this.q1 = z;
        if (!z2) {
            this.o1.g(z, true);
        }
        invalidate();
    }

    public final void E(boolean z, boolean z2) {
        int i;
        this.X0 = z;
        ImageView imageView = this.Y0;
        imageView.animate().cancel();
        float f = 1.0f;
        int i2 = 0;
        float f2 = 0.0f;
        if (z2) {
            imageView.setVisibility(0);
            ViewPropertyAnimator animate = imageView.animate();
            if (!z) {
                f = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            if (!z) {
                f2 = cn.M(8.0f);
            }
            alpha.translationX(f2).withEndAction(new ue1(this, z, (byte) 0)).start();
        } else {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
            if (!z) {
                f = 0.0f;
            }
            imageView.setAlpha(f);
            if (!z) {
                f2 = cn.M(8.0f);
            }
            imageView.setTranslationX(f2);
        }
        le1 le1Var = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) le1Var.getLayoutParams();
        if (this.V0 && this.X0) {
            i2 = 33;
        }
        marginLayoutParams.rightMargin = cn.M(32 + i2);
        le1Var.setLayoutParams(marginLayoutParams);
    }

    public final void F(boolean z) {
        float f;
        float f2;
        if (this.v1 != z) {
            if (z) {
                cq7.w1(this.b0).U1().b();
            }
            this.v1 = z;
            ImageView imageView = this.c1;
            imageView.setVisibility(0);
            ViewPropertyAnimator animate = imageView.animate();
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            float f3 = 0.6f;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.6f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (z) {
                f3 = 1.0f;
            }
            scaleX.scaleY(f3).setInterpolator(k93.h).setDuration(420L).withEndAction(new ue1(this, z, (byte) 1)).start();
            if (z) {
                ud udVar = this.b1;
                Objects.requireNonNull(udVar);
                imageView.postDelayed(new td(udVar, (byte) 1), 220L);
                ss5 ss5Var = this.d1;
                if (ss5Var != null) {
                    ss5Var.f(true);
                    this.d1 = null;
                }
                if (cq7.g1().getInt("aihintshown", 0) < 3) {
                    ss5 ss5Var2 = new ss5(getContext(), 3);
                    this.d1 = ss5Var2;
                    ss5Var2.r(true);
                    this.d1.v(uo6.M0(2131754989, null));
                    this.d1.q(1.0f, ((-imageView.getWidth()) / 2.0f) + cn.M(4.0f));
                    addView(this.d1, eff.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                    ss5 ss5Var3 = this.d1;
                    ss5Var3.u0 = new f31(this, ss5Var2, (byte) 17);
                    ss5Var3.d = 4000L;
                    ss5Var3.y();
                    cq7.g1().edit().putInt("aihintshown", cq7.g1().getInt("aihintshown", 0) + 1).apply();
                    return;
                }
                return;
            }
            ss5 ss5Var4 = this.d1;
            if (ss5Var4 != null) {
                ss5Var4.f(true);
                this.d1 = null;
            }
        }
    }

    public abstract boolean G();

    public final void H(z6c z6cVar) {
        this.a = z6cVar;
        this.h.setColorFilter(new PorterDuffColorFilter(d7c.v0(null, d7c.O5, false), PorterDuff.Mode.SRC_IN));
        int M = cn.M(16.0f);
        int i = d7c.ig;
        ShapeDrawable I = d7c.I(M, d7c.u0(i, z6cVar));
        qr2 qr2Var = this.n;
        qr2Var.a = I;
        qr2Var.invalidateSelf();
        this.Z0.g(-1, d7c.u0(i, z6cVar), -1);
    }

    @Override
    public final int a() {
        return 0;
    }

    @Override
    public final void c(boolean z) {
        int i;
        int i2 = 0;
        if (!z && this.X0) {
            i = 0;
        } else {
            i = 8;
        }
        ImageView imageView = this.Y0;
        imageView.setVisibility(i);
        if (z || !this.V0) {
            i2 = 8;
        }
        ImageView imageView2 = this.W0;
        imageView2.setVisibility(i2);
        if (z) {
            imageView.setVisibility(8);
            imageView2.setVisibility(8);
        }
    }

    @Override
    public final void d(boolean z) {
        int i;
        if (!z) {
            int i2 = 8;
            if (this.X0) {
                i = 0;
            } else {
                i = 8;
            }
            this.Y0.setVisibility(i);
            if (this.V0) {
                i2 = 0;
            }
            this.W0.setVisibility(i2);
        }
        ss5 ss5Var = this.g1;
        if (ss5Var != null) {
            ss5Var.f(true);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        super.dispatchDraw(canvas);
        RectF rectF = this.D0;
        ImageView imageView = this.c1;
        if (imageView != null) {
            imageView.setTranslationX(-cn.M((1.0f - this.r0) * 4.0f));
            if (this instanceof nr8) {
                f2 = rectF.bottom - cn.M(44.0f);
                i = 1;
            } else {
                f2 = rectF.top;
                i = -1;
            }
            imageView.setTranslationY((Utilities.l((-this.n1.f(false, this.f.getEditText().getLineCount())) + 4.0f) * cn.M(3.0f) * i) + f2);
        }
        float g = this.o1.g(this.q1, !G());
        float e = this.p1.e(this.r1);
        if (g > 0.0f) {
            float a = this.l1.a(0.03f);
            int M = cn.M((1.0f - this.r0) * 4.0f);
            boolean z = this instanceof nr8;
            jp jpVar = this.k1;
            RectF rectF2 = this.i1;
            if (z) {
                f = 1.0f;
                rectF2.set(cn.M(7.0f) + M, rectF.bottom + cn.M(10.0f), bxb.f(jpVar.c(), cn.M(11.0f), e, cn.M(44.0f) + M), rectF.bottom + cn.M(42.0f));
            } else {
                f = 1.0f;
                rectF2.set(cn.M(7.0f) + M, rectF.top - cn.M(42.0f), bxb.f(jpVar.c(), cn.M(11.0f), e, cn.M(44.0f) + M), rectF.top - cn.M(10.0f));
            }
            if (g < f) {
                canvas.saveLayerAlpha(rectF2, (int) (g * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            canvas.clipRect(rectF2);
            jo0 jo0Var = this.k0;
            if (jo0Var != null) {
                if (this.m1 == null) {
                    ho0 c = jo0Var.c(this, null, false);
                    c.q(che.i(this.a));
                    c.r(cn.M(5.0f));
                    c.s(cn.M(16.0f));
                    this.m1 = c;
                }
                Rect rect = cn.Q;
                rectF2.round(rect);
                rect.inset(-cn.M(5.0f), -cn.M(5.0f));
                this.m1.setBounds(rect);
                this.m1.draw(canvas);
            }
            Drawable drawable = this.j1;
            drawable.setBounds((int) (rectF2.left + cn.M(9.0f)), (int) (rectF2.centerY() - cn.M(10.0f)), (int) (rectF2.left + cn.M(29.0f)), (int) (rectF2.centerY() + cn.M(10.0f)));
            drawable.draw(canvas);
            jpVar.o(rectF2.left + cn.M(37.0f), rectF2.top, rectF2.right, rectF2.bottom);
            jpVar.C = (int) (e * 255.0f);
            jpVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        boolean z;
        int action = motionEvent.getAction();
        RectF rectF = this.i1;
        io ioVar = this.o1;
        t71 t71Var = this.l1;
        if (action == 0) {
            if (ioVar.c > 0.0f && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                z = true;
            } else {
                z = false;
            }
            t71Var.c(z);
        } else if (motionEvent.getAction() == 2) {
            if (t71Var.i && (ioVar.c <= 0.0f || !rectF.contains(motionEvent.getX(), motionEvent.getY()))) {
                t71Var.c(false);
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && t71Var.i) {
            if (motionEvent.getAction() == 1) {
                A();
                if (this instanceof nr8) {
                    i = 2131747959;
                } else {
                    i = 2131747958;
                }
                this.k1.t(uo6.M0(i, null), true, true);
            }
            t71Var.c(false);
            return true;
        }
        if (!t71Var.i && !super.dispatchTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean f(View view) {
        if (view != this.g1) {
            return true;
        }
        return false;
    }

    @Override
    public int getCaptionDefaultLimit() {
        return cq7.w1(this.b0).r4.v1.f();
    }

    @Override
    public int getCaptionLimit() {
        if (yuc.h(this.b0).p()) {
            return getCaptionPremiumLimit();
        }
        return getCaptionDefaultLimit();
    }

    @Override
    public int getCaptionPremiumLimit() {
        return cq7.w1(this.b0).r4.w1.f();
    }

    @Override
    public int getEditTextHeight() {
        return super.getEditTextHeight();
    }

    @Override
    public int getEditTextLeft() {
        if (this.V0) {
            return cn.M(31.0f);
        }
        return 0;
    }

    @Override
    public int getEditTextStyle() {
        return 3;
    }

    @Override
    public final void r(int i) {
        float f;
        float M = (-Math.min(cn.M(34.0f), i)) - cn.M(10.0f);
        if (this instanceof nr8) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        this.g1.setTranslationY(M * f);
    }

    @Override
    public final void s(int i, int i2) {
        boolean z;
        boolean z2;
        CharSequence text = getText();
        boolean z3 = false;
        if (i2 > 2 && text != null && !TextUtils.isEmpty(text.toString().trim())) {
            z = true;
        } else {
            z = false;
        }
        F(z);
        if (this.v1) {
            if (i < 3) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i2 < 3) {
                z3 = true;
            }
            if (z2 != z3) {
                invalidate();
            }
        }
    }

    public void setIsVideo(boolean z) {
        this.t1 = z;
    }

    public void setOnAddPhotoClick(View.OnClickListener onClickListener) {
        this.W0.setOnClickListener(onClickListener);
    }

    public void setOnTimerChange(cxc cxcVar) {
        this.u1 = cxcVar;
    }

    @Override
    public void setText(CharSequence charSequence) {
        super.setText(charSequence);
    }

    public void setTimer(int i) {
        int max;
        boolean z;
        this.e1 = i;
        if (i == Integer.MAX_VALUE) {
            max = 1;
        } else {
            max = Math.max(1, i);
        }
        if (this.e1 > 0) {
            z = true;
        } else {
            z = false;
        }
        this.Z0.f(max, z, true);
        ss5 ss5Var = this.g1;
        if (ss5Var != null) {
            ss5Var.f(true);
        }
    }

    @Override
    public final void t() {
        Runnable runnable = this.h1;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public void u(float f) {
        float f2 = 1.0f - f;
        this.Y0.setAlpha(f2);
        this.W0.setAlpha(f2);
    }

    @Override
    public void x(int i) {
        boolean z = this.p0;
        super.x(i);
        if (!z && this.P.c()) {
            B();
        }
    }

    public final void z() {
        boolean z;
        se1 se1Var = this.s1;
        cn.r(se1Var);
        if (cq7.w1(this.b0).d4.getInt("movecaptionhint", 0) >= 24) {
            boolean z2 = e41.a;
            z = false;
        } else {
            z = true;
        }
        this.r1 = z;
        if (z) {
            SharedPreferences sharedPreferences = cq7.w1(this.b0).d4;
            sharedPreferences.edit().putInt("movecaptionhint", sharedPreferences.getInt("movecaptionhint", 0) + 1).apply();
            invalidate();
            cn.h3(se1Var, 5000L);
        }
    }
}
