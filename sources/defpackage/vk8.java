package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class vk8 extends Dialog {
    public float E;
    public float F;
    public final g15 G;
    public final lm0 H;
    public s67 I;
    public boolean J;
    public tk8 K;
    public uk8 L;
    public bd2 M;
    public float N;
    public float O;
    public boolean P;
    public byte[] Q;
    public x69 R;
    public ViewGroup S;
    public float T;
    public ViewGroup U;
    public float V;
    public boolean W;
    public float X;
    public float Y;
    public boolean Z;
    public final Activity a;
    public float a0;
    public final wqb b;
    public float b0;
    public final sk8 c;
    public boolean c0;
    public final sk8 d;
    public boolean d0;
    public final sk8 e;
    public boolean e0;
    public final is1 f;
    public su1 f0;
    public ValueAnimator g0;
    public final TextView h;
    public ValueAnimator h0;
    public final r77 n;
    public gs5 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public vk8(Activity activity, wqb wqbVar) {
        super(activity, 2131755352);
        this.r = gs5.e;
        this.N = 0.0f;
        this.O = 0.0f;
        this.T = -1.0f;
        this.V = -1.0f;
        this.d0 = false;
        this.a = activity;
        this.b = wqbVar;
        sk8 sk8Var = new sk8(this, activity, (byte) 0);
        this.c = sk8Var;
        sk8Var.setOnClickListener(new b97(this, (byte) 23));
        g15 g15Var = new g15();
        this.G = g15Var;
        lm0 lm0Var = new lm0(g15Var, g15Var, g15Var);
        this.H = lm0Var;
        lm0Var.h = new amc(sk8Var);
        lm0Var.i = sk8Var;
        sk8 sk8Var2 = new sk8(this, activity, (byte) 1);
        this.d = sk8Var2;
        sk8Var2.setClipToPadding(false);
        sk8Var.addView(sk8Var2, dve.e(-1, -1, 119));
        is1 is1Var = new is1((byte) 6, activity, this);
        this.f = is1Var;
        is1Var.setAdapter(new bo0((byte) 4, activity, this));
        sk8Var2.addView(is1Var, dve.e(-1, -1, 119));
        sk8 sk8Var3 = new sk8(this, activity, (byte) 2);
        this.e = sk8Var3;
        sk8Var2.addView(sk8Var3, dve.e(-1, -1, 119));
        r77 r77Var = new r77(activity, wqbVar);
        this.n = r77Var;
        r77Var.a(0, nd6.M0(2131746863, null));
        r77Var.a(1, nd6.M0(2131746862, null));
        sk8Var2.addView(r77Var, dve.e(-1, 66, 80));
        r77Var.setOnTabClick(new nk7(is1Var, (byte) 16));
        jm0 c = lm0Var.c(r77Var, null, false);
        c.q(swd.k(wqbVar));
        c.S.e = true;
        c.r(hm.L(8.0f));
        c.s(hm.L(16.0f));
        r77Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(r77Var.getColor());
        textView.setText(nd6.M0(2131746864, null));
        textView.setGravity(17);
        sk8Var2.addView(textView, dve.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        dj4 dj4Var = new dj4(this, (byte) 28);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(sk8Var, dj4Var);
    }

    public final void a(boolean z, nk8 nk8Var) {
        float f;
        long j;
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.h0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        d();
        float f2 = this.E;
        float f3 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.g0 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final vk8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                vk8 vk8Var = this.b;
                switch (b) {
                    case 0:
                        vk8Var.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        vk8Var.c.invalidate();
                        vk8Var.d.invalidate();
                        tk8 tk8Var = vk8Var.K;
                        if (tk8Var != null) {
                            tk8Var.invalidate();
                        }
                        vk8Var.e();
                        return;
                    default:
                        vk8Var.F = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.g0.addListener(new qx(this, z, nk8Var, (byte) 7));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.g0;
        r53 r53Var = r53.h;
        valueAnimator3.setInterpolator(r53Var);
        this.g0.setDuration(j);
        this.g0.start();
        float f4 = this.F;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.h0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final vk8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                vk8 vk8Var = this.b;
                switch (b) {
                    case 0:
                        vk8Var.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        vk8Var.c.invalidate();
                        vk8Var.d.invalidate();
                        tk8 tk8Var = vk8Var.K;
                        if (tk8Var != null) {
                            tk8Var.invalidate();
                        }
                        vk8Var.e();
                        return;
                    default:
                        vk8Var.F = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.h0.addListener(new kg4((byte) 23, this, z));
        this.h0.setDuration(((float) j) * 1.5f);
        this.h0.setInterpolator(r53Var);
        this.h0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        bd2 bd2Var;
        x69 x69Var;
        if (z && (x69Var = this.R) != null && x69Var.getReactionsWindow() != null && !this.R.getReactionsWindow().r) {
            this.R.b();
        } else if (this.d0) {
        } else {
            this.d0 = true;
            this.Z = false;
            is1 is1Var = this.f;
            is1Var.j();
            if (is1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (bd2Var = this.M) != null) {
                    bd2Var.setVisibility(4);
                    this.M.invalidate();
                }
            } else {
                bd2 bd2Var2 = this.M;
                if (bd2Var2 != null) {
                    bd2Var2.setVisibility(0);
                    bd2 bd2Var3 = this.M;
                    bd2Var3.d6 = null;
                    bd2Var3.invalidate();
                }
            }
            this.e0 = !z;
            d();
            a(false, new nk8(this, z2));
            this.c.invalidate();
        }
    }

    public final void c() {
        super.dismiss();
    }

    public final void d() {
        int i;
        ViewGroup viewGroup;
        if (!this.Z) {
            sk8 sk8Var = this.c;
            if (sk8Var.getWidth() > 0) {
                bd2 bd2Var = this.M;
                if (bd2Var != null) {
                    int[] iArr = new int[2];
                    bd2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    gs5 gs5Var = this.r;
                    this.X = i2 - gs5Var.a;
                    float f = iArr[1] - gs5Var.b;
                    this.Y = f;
                    if (!this.c0) {
                        this.c0 = true;
                        this.a0 = f;
                        if (this.U != null) {
                            float height = f + this.M.getHeight() + this.U.getHeight();
                            int height2 = sk8Var.getHeight();
                            gs5 gs5Var2 = this.r;
                            if (height > ((height2 - gs5Var2.b) - gs5Var2.d) - hm.L(66.0f)) {
                                int height3 = sk8Var.getHeight();
                                gs5 gs5Var3 = this.r;
                                this.a0 = ((((height3 - gs5Var3.b) - gs5Var3.d) - hm.L(66.0f)) - this.M.getHeight()) - this.U.getHeight();
                            }
                        }
                        int Y1 = this.K.Y1(this.Q);
                        this.K.X1(Y1);
                        float W1 = this.K.W1(Y1);
                        float f2 = this.Y;
                        this.b0 = f2;
                        float f3 = (int) W1;
                        int height4 = sk8Var.getHeight();
                        gs5 gs5Var4 = this.r;
                        int L = ((height4 - gs5Var4.b) - gs5Var4.d) - hm.L(78.0f);
                        TextView textView = this.h;
                        if (f2 + f3 > L - textView.getHeight()) {
                            int height5 = sk8Var.getHeight();
                            gs5 gs5Var5 = this.r;
                            this.b0 = ((((height5 - gs5Var5.b) - gs5Var5.d) - hm.L(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.S != null) {
                            float height6 = this.b0 + f3 + viewGroup.getHeight();
                            int height7 = sk8Var.getHeight();
                            gs5 gs5Var6 = this.r;
                            if (height6 > (((height7 - gs5Var6.b) - gs5Var6.d) - hm.L(78.0f)) - textView.getHeight()) {
                                int height8 = sk8Var.getHeight();
                                gs5 gs5Var7 = this.r;
                                this.b0 = (((((height8 - gs5Var7.b) - gs5Var7.d) - hm.L(78.0f)) - textView.getHeight()) - i) - this.S.getHeight();
                            }
                        }
                    }
                    e();
                } else {
                    this.Y = 0.0f;
                    this.X = 0.0f;
                }
                this.Z = true;
            }
        }
    }

    @Override
    public final void dismiss() {
        b(true);
    }

    public final void e() {
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        is1 is1Var = this.f;
        float positionAnimated = is1Var.getPositionAnimated();
        int i2 = 0;
        float U1 = hm.U1(positionAnimated, 0, -is1Var.getWidth());
        float U12 = hm.U1(positionAnimated, is1Var.getWidth(), 0);
        if (this.Z) {
            ViewGroup viewGroup = this.U;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.Y;
                this.a0 = f5;
                float height = f5 + this.M.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                sk8 sk8Var = this.c;
                int height2 = sk8Var.getHeight();
                gs5 gs5Var = this.r;
                if (height > ((height2 - gs5Var.b) - gs5Var.d) - hm.L(66.0f)) {
                    int height3 = sk8Var.getHeight();
                    gs5 gs5Var2 = this.r;
                    this.a0 = ((((height3 - gs5Var2.b) - gs5Var2.d) - hm.L(66.0f)) - this.M.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        uk8 uk8Var = this.L;
        float f6 = this.X;
        if (this.e0) {
            f = 1.0f;
        } else {
            f = this.E;
        }
        uk8Var.setTranslationX(hm.R1(f6, 0.0f, f) + U12);
        uk8 uk8Var2 = this.L;
        float f7 = this.Y;
        float f8 = this.a0;
        if (this.e0) {
            f2 = 1.0f;
        } else {
            f2 = this.E;
        }
        uk8Var2.setTranslationY(hm.R1(f7, f8, f2));
        ViewGroup viewGroup2 = this.U;
        sk8 sk8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.J;
            uk8 uk8Var3 = this.L;
            if (z) {
                viewGroup2.setTranslationX(((this.L.getPollButtonsLeft() + ((U12 + 0.0f) + uk8Var3.getLeft())) - hm.L(8.0f)) - this.U.getLeft());
            } else {
                float f9 = U12 + 0.0f;
                if (uk8Var3.b3()) {
                    i = hm.L(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.L.getLeft()) - this.U.getLeft());
            }
            this.V = sk8Var2.getMeasuredWidth() - (this.U.getX() - U12);
            this.U.setTranslationY(((this.L.getY() + this.L.getHeight()) - this.U.getTop()) - sk8Var2.getTop());
            this.U.setAlpha(this.E);
            float R1 = hm.R1(0.75f, 1.0f, this.E);
            this.U.setScaleX(R1);
            this.U.setScaleY(R1);
        }
        tk8 tk8Var = this.K;
        float f10 = this.X;
        if (this.e0) {
            f3 = 1.0f;
        } else {
            f3 = this.E;
        }
        tk8Var.setTranslationX(hm.R1(f10, 0.0f, f3) + U1);
        tk8 tk8Var2 = this.K;
        float f11 = this.Y;
        float f12 = this.b0;
        if (this.e0) {
            f4 = 1.0f;
        } else {
            f4 = this.E;
        }
        tk8Var2.setTranslationY(hm.R1(f11, f12, f4));
        if (this.S != null) {
            int Y1 = this.K.Y1(this.Q);
            this.K.X1(Y1);
            float W1 = this.K.W1(Y1);
            boolean z2 = this.J;
            ViewGroup viewGroup3 = this.S;
            tk8 tk8Var3 = this.K;
            if (z2) {
                viewGroup3.setTranslationX(((this.K.getPollButtonsLeft() + ((U1 + 0.0f) + tk8Var3.getLeft())) - hm.L(8.0f)) - this.S.getLeft());
            } else {
                float f13 = U1 + 0.0f;
                if (tk8Var3.b3()) {
                    i2 = hm.L(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.K.getLeft()) - this.S.getLeft());
            }
            this.T = sk8Var2.getMeasuredWidth() - (this.S.getX() - U12);
            this.S.setTranslationY(((this.K.getY() + ((int) W1)) - this.S.getTop()) - sk8Var2.getTop());
            this.S.setAlpha(this.E);
            float R12 = hm.R1(0.75f, 1.0f, this.E);
            this.S.setScaleX(R12);
            this.S.setScaleY(R12);
        }
        if (this.e0) {
            this.L.setAlpha(this.E);
            this.K.setAlpha(this.E);
        }
        if (this.R != null) {
            float max = U12 + Math.max(0.0f, ((this.L.getBoundsLeft() + this.L.getBoundsRight()) / 2.0f) - (this.R.getWidth() * 0.8f));
            this.R.setTranslationX(max);
            this.R.setTranslationY(Math.max(0.0f, ((this.L.getY() - this.R.getHeight()) + hm.L(22.0f)) - sk8Var2.getTop()));
            this.R.setAlpha(this.E);
            View windowView = this.R.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.E);
            }
        }
        TextView textView = this.h;
        textView.setTranslationX(U1);
        textView.setAlpha(this.E);
        r77 r77Var = this.n;
        r77Var.setSelectedTab(positionAnimated);
        r77Var.setAlpha(this.E);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        sk8 sk8Var = this.c;
        setContentView(sk8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        hm.m(attributes);
        window.setAttributes(attributes);
        sk8Var.setSystemUiVisibility(1284);
        hm.j3(sk8Var, !brb.I.o());
    }

    @Override
    public final void show() {
        if (!hm.K1(getContext())) {
            return;
        }
        super.show();
        ex9.d(new iv4(this, (byte) 27));
        this.P = true;
        a(true, null);
    }
}
