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
public final class ul8 extends Dialog {
    public float E;
    public float F;
    public final f15 G;
    public final ll0 H;
    public a77 I;
    public boolean J;
    public sl8 K;
    public tl8 L;
    public fc2 M;
    public float N;
    public float O;
    public boolean P;
    public byte[] Q;
    public w79 R;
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
    public final trb b;
    public float b0;
    public final rl8 c;
    public boolean c0;
    public final rl8 d;
    public boolean d0;
    public final rl8 e;
    public boolean e0;
    public final kr1 f;
    public vt1 f0;
    public ValueAnimator g0;
    public final TextView h;
    public ValueAnimator h0;
    public final z77 n;
    public os5 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public ul8(Activity activity, trb trbVar) {
        super(activity, 2131755352);
        this.r = os5.e;
        this.N = 0.0f;
        this.O = 0.0f;
        this.T = -1.0f;
        this.V = -1.0f;
        this.d0 = false;
        this.a = activity;
        this.b = trbVar;
        rl8 rl8Var = new rl8(this, activity, (byte) 0);
        this.c = rl8Var;
        rl8Var.setOnClickListener(new tt7(this, (byte) 21));
        f15 f15Var = new f15();
        this.G = f15Var;
        ll0 ll0Var = new ll0(f15Var, f15Var, f15Var);
        this.H = ll0Var;
        ll0Var.h = new xmc(rl8Var);
        ll0Var.i = rl8Var;
        rl8 rl8Var2 = new rl8(this, activity, (byte) 1);
        this.d = rl8Var2;
        rl8Var2.setClipToPadding(false);
        rl8Var.addView(rl8Var2, rwe.e(-1, -1, 119));
        kr1 kr1Var = new kr1((byte) 6, activity, this);
        this.f = kr1Var;
        kr1Var.setAdapter(new bn0((byte) 4, activity, this));
        rl8Var2.addView(kr1Var, rwe.e(-1, -1, 119));
        rl8 rl8Var3 = new rl8(this, activity, (byte) 2);
        this.e = rl8Var3;
        rl8Var2.addView(rl8Var3, rwe.e(-1, -1, 119));
        z77 z77Var = new z77(activity, trbVar);
        this.n = z77Var;
        z77Var.a(0, xd6.M0(2131746887, null));
        z77Var.a(1, xd6.M0(2131746886, null));
        rl8Var2.addView(z77Var, rwe.e(-1, 66, 80));
        z77Var.setOnTabClick(new uk7(kr1Var, (byte) 16));
        jl0 c = ll0Var.c(z77Var, null, false);
        c.q(cyd.k(trbVar));
        c.S.e = true;
        c.r(hl.M(8.0f));
        c.s(hl.M(16.0f));
        z77Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(z77Var.getColor());
        textView.setText(xd6.M0(2131746888, null));
        textView.setGravity(17);
        rl8Var2.addView(textView, rwe.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        bj4 bj4Var = new bj4(this, (byte) 28);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(rl8Var, bj4Var);
    }

    public final void a(boolean z, ml8 ml8Var) {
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
            public final ul8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                ul8 ul8Var = this.b;
                switch (b) {
                    case 0:
                        ul8Var.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ul8Var.c.invalidate();
                        ul8Var.d.invalidate();
                        sl8 sl8Var = ul8Var.K;
                        if (sl8Var != null) {
                            sl8Var.invalidate();
                        }
                        ul8Var.e();
                        return;
                    default:
                        ul8Var.F = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.g0.addListener(new qw(this, z, ml8Var, (byte) 7));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.g0;
        v43 v43Var = v43.h;
        valueAnimator3.setInterpolator(v43Var);
        this.g0.setDuration(j);
        this.g0.start();
        float f4 = this.F;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.h0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final ul8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                ul8 ul8Var = this.b;
                switch (b) {
                    case 0:
                        ul8Var.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        ul8Var.c.invalidate();
                        ul8Var.d.invalidate();
                        sl8 sl8Var = ul8Var.K;
                        if (sl8Var != null) {
                            sl8Var.invalidate();
                        }
                        ul8Var.e();
                        return;
                    default:
                        ul8Var.F = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.h0.addListener(new jg4((byte) 23, this, z));
        this.h0.setDuration(((float) j) * 1.5f);
        this.h0.setInterpolator(v43Var);
        this.h0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        fc2 fc2Var;
        w79 w79Var;
        if (z && (w79Var = this.R) != null && w79Var.getReactionsWindow() != null && !this.R.getReactionsWindow().r) {
            this.R.b();
        } else if (this.d0) {
        } else {
            this.d0 = true;
            this.Z = false;
            kr1 kr1Var = this.f;
            kr1Var.j();
            if (kr1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (fc2Var = this.M) != null) {
                    fc2Var.setVisibility(4);
                    this.M.invalidate();
                }
            } else {
                fc2 fc2Var2 = this.M;
                if (fc2Var2 != null) {
                    fc2Var2.setVisibility(0);
                    fc2 fc2Var3 = this.M;
                    fc2Var3.d6 = null;
                    fc2Var3.invalidate();
                }
            }
            this.e0 = !z;
            d();
            a(false, new ml8(this, z2));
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
            rl8 rl8Var = this.c;
            if (rl8Var.getWidth() > 0) {
                fc2 fc2Var = this.M;
                if (fc2Var != null) {
                    int[] iArr = new int[2];
                    fc2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    os5 os5Var = this.r;
                    this.X = i2 - os5Var.a;
                    float f = iArr[1] - os5Var.b;
                    this.Y = f;
                    if (!this.c0) {
                        this.c0 = true;
                        this.a0 = f;
                        if (this.U != null) {
                            float height = f + this.M.getHeight() + this.U.getHeight();
                            int height2 = rl8Var.getHeight();
                            os5 os5Var2 = this.r;
                            if (height > ((height2 - os5Var2.b) - os5Var2.d) - hl.M(66.0f)) {
                                int height3 = rl8Var.getHeight();
                                os5 os5Var3 = this.r;
                                this.a0 = ((((height3 - os5Var3.b) - os5Var3.d) - hl.M(66.0f)) - this.M.getHeight()) - this.U.getHeight();
                            }
                        }
                        int Y1 = this.K.Y1(this.Q);
                        this.K.X1(Y1);
                        float W1 = this.K.W1(Y1);
                        float f2 = this.Y;
                        this.b0 = f2;
                        float f3 = (int) W1;
                        int height4 = rl8Var.getHeight();
                        os5 os5Var4 = this.r;
                        int M = ((height4 - os5Var4.b) - os5Var4.d) - hl.M(78.0f);
                        TextView textView = this.h;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = rl8Var.getHeight();
                            os5 os5Var5 = this.r;
                            this.b0 = ((((height5 - os5Var5.b) - os5Var5.d) - hl.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.S != null) {
                            float height6 = this.b0 + f3 + viewGroup.getHeight();
                            int height7 = rl8Var.getHeight();
                            os5 os5Var6 = this.r;
                            if (height6 > (((height7 - os5Var6.b) - os5Var6.d) - hl.M(78.0f)) - textView.getHeight()) {
                                int height8 = rl8Var.getHeight();
                                os5 os5Var7 = this.r;
                                this.b0 = (((((height8 - os5Var7.b) - os5Var7.d) - hl.M(78.0f)) - textView.getHeight()) - i) - this.S.getHeight();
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
        kr1 kr1Var = this.f;
        float positionAnimated = kr1Var.getPositionAnimated();
        int i2 = 0;
        float V1 = hl.V1(positionAnimated, 0, -kr1Var.getWidth());
        float V12 = hl.V1(positionAnimated, kr1Var.getWidth(), 0);
        if (this.Z) {
            ViewGroup viewGroup = this.U;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.Y;
                this.a0 = f5;
                float height = f5 + this.M.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                rl8 rl8Var = this.c;
                int height2 = rl8Var.getHeight();
                os5 os5Var = this.r;
                if (height > ((height2 - os5Var.b) - os5Var.d) - hl.M(66.0f)) {
                    int height3 = rl8Var.getHeight();
                    os5 os5Var2 = this.r;
                    this.a0 = ((((height3 - os5Var2.b) - os5Var2.d) - hl.M(66.0f)) - this.M.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        tl8 tl8Var = this.L;
        float f6 = this.X;
        if (this.e0) {
            f = 1.0f;
        } else {
            f = this.E;
        }
        tl8Var.setTranslationX(hl.S1(f6, 0.0f, f) + V12);
        tl8 tl8Var2 = this.L;
        float f7 = this.Y;
        float f8 = this.a0;
        if (this.e0) {
            f2 = 1.0f;
        } else {
            f2 = this.E;
        }
        tl8Var2.setTranslationY(hl.S1(f7, f8, f2));
        ViewGroup viewGroup2 = this.U;
        rl8 rl8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.J;
            tl8 tl8Var3 = this.L;
            if (z) {
                viewGroup2.setTranslationX(((this.L.getPollButtonsLeft() + ((V12 + 0.0f) + tl8Var3.getLeft())) - hl.M(8.0f)) - this.U.getLeft());
            } else {
                float f9 = V12 + 0.0f;
                if (tl8Var3.b3()) {
                    i = hl.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.L.getLeft()) - this.U.getLeft());
            }
            this.V = rl8Var2.getMeasuredWidth() - (this.U.getX() - V12);
            this.U.setTranslationY(((this.L.getY() + this.L.getHeight()) - this.U.getTop()) - rl8Var2.getTop());
            this.U.setAlpha(this.E);
            float S1 = hl.S1(0.75f, 1.0f, this.E);
            this.U.setScaleX(S1);
            this.U.setScaleY(S1);
        }
        sl8 sl8Var = this.K;
        float f10 = this.X;
        if (this.e0) {
            f3 = 1.0f;
        } else {
            f3 = this.E;
        }
        sl8Var.setTranslationX(hl.S1(f10, 0.0f, f3) + V1);
        sl8 sl8Var2 = this.K;
        float f11 = this.Y;
        float f12 = this.b0;
        if (this.e0) {
            f4 = 1.0f;
        } else {
            f4 = this.E;
        }
        sl8Var2.setTranslationY(hl.S1(f11, f12, f4));
        if (this.S != null) {
            int Y1 = this.K.Y1(this.Q);
            this.K.X1(Y1);
            float W1 = this.K.W1(Y1);
            boolean z2 = this.J;
            ViewGroup viewGroup3 = this.S;
            sl8 sl8Var3 = this.K;
            if (z2) {
                viewGroup3.setTranslationX(((this.K.getPollButtonsLeft() + ((V1 + 0.0f) + sl8Var3.getLeft())) - hl.M(8.0f)) - this.S.getLeft());
            } else {
                float f13 = V1 + 0.0f;
                if (sl8Var3.b3()) {
                    i2 = hl.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.K.getLeft()) - this.S.getLeft());
            }
            this.T = rl8Var2.getMeasuredWidth() - (this.S.getX() - V12);
            this.S.setTranslationY(((this.K.getY() + ((int) W1)) - this.S.getTop()) - rl8Var2.getTop());
            this.S.setAlpha(this.E);
            float S12 = hl.S1(0.75f, 1.0f, this.E);
            this.S.setScaleX(S12);
            this.S.setScaleY(S12);
        }
        if (this.e0) {
            this.L.setAlpha(this.E);
            this.K.setAlpha(this.E);
        }
        if (this.R != null) {
            float max = V12 + Math.max(0.0f, ((this.L.getBoundsLeft() + this.L.getBoundsRight()) / 2.0f) - (this.R.getWidth() * 0.8f));
            this.R.setTranslationX(max);
            this.R.setTranslationY(Math.max(0.0f, ((this.L.getY() - this.R.getHeight()) + hl.M(22.0f)) - rl8Var2.getTop()));
            this.R.setAlpha(this.E);
            View windowView = this.R.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.E);
            }
        }
        TextView textView = this.h;
        textView.setTranslationX(V1);
        textView.setAlpha(this.E);
        z77 z77Var = this.n;
        z77Var.setSelectedTab(positionAnimated);
        z77Var.setAlpha(this.E);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        rl8 rl8Var = this.c;
        setContentView(rl8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        hl.m(attributes);
        window.setAttributes(attributes);
        rl8Var.setSystemUiVisibility(1284);
        hl.k3(rl8Var, !xrb.I.o());
    }

    @Override
    public final void show() {
        if (!hl.L1(getContext())) {
            return;
        }
        super.show();
        dy9.d(new iv4(this, (byte) 28));
        this.P = true;
        a(true, null);
    }
}
