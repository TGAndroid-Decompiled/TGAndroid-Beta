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
public final class ns8 extends Dialog {
    public float H;
    public float I;
    public final z65 J;
    public final kn0 K;
    public dc7 L;
    public boolean M;
    public ls8 N;
    public ms8 O;
    public pd2 P;
    public float Q;
    public float R;
    public boolean S;
    public byte[] T;
    public ne9 U;
    public ViewGroup V;
    public float W;
    public ViewGroup X;
    public float Y;
    public boolean Z;
    public final Activity a;
    public float a0;
    public final ule b;
    public float b0;
    public final ks8 c;
    public boolean c0;
    public final ks8 d;
    public float d0;
    public final ks8 e;
    public float e0;
    public final os1 f;
    public boolean f0;
    public boolean g0;
    public final TextView h;
    public boolean h0;
    public vu1 i0;
    public ValueAnimator j0;
    public ValueAnimator k0;
    public final ad7 n;
    public ex5 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public ns8(Activity activity, ule uleVar) {
        super(activity, 2131755352);
        this.r = ex5.e;
        this.Q = 0.0f;
        this.R = 0.0f;
        this.W = -1.0f;
        this.Y = -1.0f;
        this.g0 = false;
        this.a = activity;
        this.b = uleVar;
        ks8 ks8Var = new ks8(this, activity, (byte) 0);
        this.c = ks8Var;
        ks8Var.setOnClickListener(new cr6(this, (byte) 28));
        z65 z65Var = new z65();
        this.J = z65Var;
        kn0 kn0Var = new kn0(z65Var, z65Var, z65Var);
        this.K = kn0Var;
        kn0Var.h = new tjf(ks8Var);
        kn0Var.i = ks8Var;
        ks8 ks8Var2 = new ks8(this, activity, (byte) 1);
        this.d = ks8Var2;
        ks8Var2.setClipToPadding(false);
        ks8Var.addView(ks8Var2, euh.e(-1, -1, 119));
        os1 os1Var = new os1((byte) 7, activity, this);
        this.f = os1Var;
        os1Var.setAdapter(new ap0((byte) 5, activity, this));
        ks8Var2.addView(os1Var, euh.e(-1, -1, 119));
        ks8 ks8Var3 = new ks8(this, activity, (byte) 2);
        this.e = ks8Var3;
        ks8Var2.addView(ks8Var3, euh.e(-1, -1, 119));
        ad7 ad7Var = new ad7(activity, uleVar);
        this.n = ad7Var;
        ad7Var.a(0, fj6.M0(2131746699, null));
        ad7Var.a(1, fj6.M0(2131746698, null));
        ks8Var2.addView(ad7Var, euh.e(-1, 66, 80));
        ad7Var.setOnTabClick(new mc7(os1Var, (byte) 17));
        in0 c = kn0Var.c(ad7Var, null, false);
        c.q(awg.k(uleVar));
        c.V.e = true;
        c.r(nm.M(8.0f));
        c.s(nm.M(16.0f));
        ad7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(ad7Var.getColor());
        textView.setText(fj6.M0(2131746700, null));
        textView.setGravity(17);
        ks8Var2.addView(textView, euh.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        xa8 xa8Var = new xa8(this, (byte) 7);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(ks8Var, xa8Var);
    }

    public final void a(boolean z, fs8 fs8Var) {
        float f;
        long j;
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.k0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        d();
        float f2 = this.H;
        float f3 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.j0 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final ns8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                ns8 ns8Var = this.b;
                switch (b) {
                    case 0:
                        ns8Var.H = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ns8Var.c.invalidate();
                        ns8Var.d.invalidate();
                        ls8 ls8Var = ns8Var.N;
                        if (ls8Var != null) {
                            ls8Var.invalidate();
                        }
                        ns8Var.e();
                        return;
                    default:
                        ns8Var.I = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.j0.addListener(new yx(this, z, fs8Var, (byte) 7));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.j0;
        i63 i63Var = i63.h;
        valueAnimator3.setInterpolator(i63Var);
        this.j0.setDuration(j);
        this.j0.start();
        float f4 = this.I;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.k0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final ns8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                ns8 ns8Var = this.b;
                switch (b) {
                    case 0:
                        ns8Var.H = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        ns8Var.c.invalidate();
                        ns8Var.d.invalidate();
                        ls8 ls8Var = ns8Var.N;
                        if (ls8Var != null) {
                            ls8Var.invalidate();
                        }
                        ns8Var.e();
                        return;
                    default:
                        ns8Var.I = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.k0.addListener(new wl4(this, z, (byte) 22));
        this.k0.setDuration(((float) j) * 1.5f);
        this.k0.setInterpolator(i63Var);
        this.k0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        pd2 pd2Var;
        ne9 ne9Var;
        if (z && (ne9Var = this.U) != null && ne9Var.getReactionsWindow() != null && !this.U.getReactionsWindow().r) {
            this.U.b();
        } else if (this.g0) {
        } else {
            this.g0 = true;
            this.c0 = false;
            os1 os1Var = this.f;
            os1Var.j();
            if (os1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (pd2Var = this.P) != null) {
                    pd2Var.setVisibility(4);
                    this.P.invalidate();
                }
            } else {
                pd2 pd2Var2 = this.P;
                if (pd2Var2 != null) {
                    pd2Var2.setVisibility(0);
                    pd2 pd2Var3 = this.P;
                    pd2Var3.j6 = null;
                    pd2Var3.invalidate();
                }
            }
            this.h0 = !z;
            d();
            a(false, new fs8(this, z2));
            this.c.invalidate();
        }
    }

    public final void c() {
        super.dismiss();
    }

    public final void d() {
        int i;
        ViewGroup viewGroup;
        if (!this.c0) {
            ks8 ks8Var = this.c;
            if (ks8Var.getWidth() > 0) {
                pd2 pd2Var = this.P;
                if (pd2Var != null) {
                    int[] iArr = new int[2];
                    pd2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    ex5 ex5Var = this.r;
                    this.a0 = i2 - ex5Var.a;
                    float f = iArr[1] - ex5Var.b;
                    this.b0 = f;
                    if (!this.f0) {
                        this.f0 = true;
                        this.d0 = f;
                        if (this.X != null) {
                            float height = f + this.P.getHeight() + this.X.getHeight();
                            int height2 = ks8Var.getHeight();
                            ex5 ex5Var2 = this.r;
                            if (height > ((height2 - ex5Var2.b) - ex5Var2.d) - nm.M(66.0f)) {
                                int height3 = ks8Var.getHeight();
                                ex5 ex5Var3 = this.r;
                                this.d0 = ((((height3 - ex5Var3.b) - ex5Var3.d) - nm.M(66.0f)) - this.P.getHeight()) - this.X.getHeight();
                            }
                        }
                        int e2 = this.N.e2(this.T);
                        this.N.d2(e2);
                        float c2 = this.N.c2(e2);
                        float f2 = this.b0;
                        this.e0 = f2;
                        float f3 = (int) c2;
                        int height4 = ks8Var.getHeight();
                        ex5 ex5Var4 = this.r;
                        int M = ((height4 - ex5Var4.b) - ex5Var4.d) - nm.M(78.0f);
                        TextView textView = this.h;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = ks8Var.getHeight();
                            ex5 ex5Var5 = this.r;
                            this.e0 = ((((height5 - ex5Var5.b) - ex5Var5.d) - nm.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.V != null) {
                            float height6 = this.e0 + f3 + viewGroup.getHeight();
                            int height7 = ks8Var.getHeight();
                            ex5 ex5Var6 = this.r;
                            if (height6 > (((height7 - ex5Var6.b) - ex5Var6.d) - nm.M(78.0f)) - textView.getHeight()) {
                                int height8 = ks8Var.getHeight();
                                ex5 ex5Var7 = this.r;
                                this.e0 = (((((height8 - ex5Var7.b) - ex5Var7.d) - nm.M(78.0f)) - textView.getHeight()) - i) - this.V.getHeight();
                            }
                        }
                    }
                    e();
                } else {
                    this.b0 = 0.0f;
                    this.a0 = 0.0f;
                }
                this.c0 = true;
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
        os1 os1Var = this.f;
        float positionAnimated = os1Var.getPositionAnimated();
        int i2 = 0;
        float Y1 = nm.Y1(positionAnimated, 0, -os1Var.getWidth());
        float Y12 = nm.Y1(positionAnimated, os1Var.getWidth(), 0);
        if (this.c0) {
            ViewGroup viewGroup = this.X;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.b0;
                this.d0 = f5;
                float height = f5 + this.P.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                ks8 ks8Var = this.c;
                int height2 = ks8Var.getHeight();
                ex5 ex5Var = this.r;
                if (height > ((height2 - ex5Var.b) - ex5Var.d) - nm.M(66.0f)) {
                    int height3 = ks8Var.getHeight();
                    ex5 ex5Var2 = this.r;
                    this.d0 = ((((height3 - ex5Var2.b) - ex5Var2.d) - nm.M(66.0f)) - this.P.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        ms8 ms8Var = this.O;
        float f6 = this.a0;
        if (this.h0) {
            f = 1.0f;
        } else {
            f = this.H;
        }
        ms8Var.setTranslationX(nm.V1(f6, 0.0f, f) + Y12);
        ms8 ms8Var2 = this.O;
        float f7 = this.b0;
        float f8 = this.d0;
        if (this.h0) {
            f2 = 1.0f;
        } else {
            f2 = this.H;
        }
        ms8Var2.setTranslationY(nm.V1(f7, f8, f2));
        ViewGroup viewGroup2 = this.X;
        ks8 ks8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.M;
            ms8 ms8Var3 = this.O;
            if (z) {
                viewGroup2.setTranslationX(((this.O.getPollButtonsLeft() + ((Y12 + 0.0f) + ms8Var3.getLeft())) - nm.M(8.0f)) - this.X.getLeft());
            } else {
                float f9 = Y12 + 0.0f;
                if (ms8Var3.q3()) {
                    i = nm.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.O.getLeft()) - this.X.getLeft());
            }
            this.Y = ks8Var2.getMeasuredWidth() - (this.X.getX() - Y12);
            this.X.setTranslationY(((this.O.getY() + this.O.getHeight()) - this.X.getTop()) - ks8Var2.getTop());
            this.X.setAlpha(this.H);
            float V1 = nm.V1(0.75f, 1.0f, this.H);
            this.X.setScaleX(V1);
            this.X.setScaleY(V1);
        }
        ls8 ls8Var = this.N;
        float f10 = this.a0;
        if (this.h0) {
            f3 = 1.0f;
        } else {
            f3 = this.H;
        }
        ls8Var.setTranslationX(nm.V1(f10, 0.0f, f3) + Y1);
        ls8 ls8Var2 = this.N;
        float f11 = this.b0;
        float f12 = this.e0;
        if (this.h0) {
            f4 = 1.0f;
        } else {
            f4 = this.H;
        }
        ls8Var2.setTranslationY(nm.V1(f11, f12, f4));
        if (this.V != null) {
            int e2 = this.N.e2(this.T);
            this.N.d2(e2);
            float c2 = this.N.c2(e2);
            boolean z2 = this.M;
            ViewGroup viewGroup3 = this.V;
            ls8 ls8Var3 = this.N;
            if (z2) {
                viewGroup3.setTranslationX(((this.N.getPollButtonsLeft() + ((Y1 + 0.0f) + ls8Var3.getLeft())) - nm.M(8.0f)) - this.V.getLeft());
            } else {
                float f13 = Y1 + 0.0f;
                if (ls8Var3.q3()) {
                    i2 = nm.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.N.getLeft()) - this.V.getLeft());
            }
            this.W = ks8Var2.getMeasuredWidth() - (this.V.getX() - Y12);
            this.V.setTranslationY(((this.N.getY() + ((int) c2)) - this.V.getTop()) - ks8Var2.getTop());
            this.V.setAlpha(this.H);
            float V12 = nm.V1(0.75f, 1.0f, this.H);
            this.V.setScaleX(V12);
            this.V.setScaleY(V12);
        }
        if (this.h0) {
            this.O.setAlpha(this.H);
            this.N.setAlpha(this.H);
        }
        if (this.U != null) {
            float max = Y12 + Math.max(0.0f, ((this.O.getBoundsLeft() + this.O.getBoundsRight()) / 2.0f) - (this.U.getWidth() * 0.8f));
            this.U.setTranslationX(max);
            this.U.setTranslationY(Math.max(0.0f, ((this.O.getY() - this.U.getHeight()) + nm.M(22.0f)) - ks8Var2.getTop()));
            this.U.setAlpha(this.H);
            View windowView = this.U.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.H);
            }
        }
        TextView textView = this.h;
        textView.setTranslationX(Y1);
        textView.setAlpha(this.H);
        ad7 ad7Var = this.n;
        ad7Var.setSelectedTab(positionAnimated);
        ad7Var.setAlpha(this.H);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ks8 ks8Var = this.c;
        setContentView(ks8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        nm.m(attributes);
        window.setAttributes(attributes);
        ks8Var.setSystemUiVisibility(1284);
        nm.o3(ks8Var, !yle.I.o());
    }

    @Override
    public final void show() {
        if (!nm.O1(getContext())) {
            return;
        }
        super.show();
        l4a.d(new jz4(this, (byte) 29));
        this.S = true;
        a(true, null);
    }
}
