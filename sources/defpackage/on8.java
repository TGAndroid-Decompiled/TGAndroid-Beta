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
public final class on8 extends Dialog {
    public float E;
    public float F;
    public final w25 G;
    public final im0 H;
    public s87 I;
    public boolean J;
    public mn8 K;
    public nn8 L;
    public ld2 M;
    public float N;
    public float O;
    public boolean P;
    public byte[] Q;
    public q99 R;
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
    public final rtb b;
    public float b0;
    public final ln8 c;
    public boolean c0;
    public final ln8 d;
    public boolean d0;
    public final ln8 e;
    public boolean e0;
    public final is1 f;
    public uu1 f0;
    public ValueAnimator g0;
    public final TextView h;
    public ValueAnimator h0;
    public final s97 n;
    public eu5 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public on8(Activity activity, rtb rtbVar) {
        super(activity, 2131755352);
        this.r = eu5.e;
        this.N = 0.0f;
        this.O = 0.0f;
        this.T = -1.0f;
        this.V = -1.0f;
        this.d0 = false;
        this.a = activity;
        this.b = rtbVar;
        ln8 ln8Var = new ln8(this, activity, (byte) 0);
        this.c = ln8Var;
        ln8Var.setOnClickListener(new nv7(this, (byte) 21));
        w25 w25Var = new w25();
        this.G = w25Var;
        im0 im0Var = new im0(w25Var, w25Var, w25Var);
        this.H = im0Var;
        im0Var.h = new yoc(ln8Var);
        im0Var.i = ln8Var;
        ln8 ln8Var2 = new ln8(this, activity, (byte) 1);
        this.d = ln8Var2;
        ln8Var2.setClipToPadding(false);
        ln8Var.addView(ln8Var2, sye.e(-1, -1, 119));
        is1 is1Var = new is1((byte) 6, activity, this);
        this.f = is1Var;
        is1Var.setAdapter(new yn0((byte) 4, activity, this));
        ln8Var2.addView(is1Var, sye.e(-1, -1, 119));
        ln8 ln8Var3 = new ln8(this, activity, (byte) 2);
        this.e = ln8Var3;
        ln8Var2.addView(ln8Var3, sye.e(-1, -1, 119));
        s97 s97Var = new s97(activity, rtbVar);
        this.n = s97Var;
        s97Var.a(0, of6.M0(2131746882, null));
        s97Var.a(1, of6.M0(2131746881, null));
        ln8Var2.addView(s97Var, sye.e(-1, 66, 80));
        s97Var.setOnTabClick(new km7(is1Var, (byte) 16));
        gm0 c = im0Var.c(s97Var, null, false);
        c.q(h0e.k(rtbVar));
        c.S.e = true;
        c.r(ol.M(8.0f));
        c.s(ol.M(16.0f));
        s97Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(s97Var.getColor());
        textView.setText(of6.M0(2131746883, null));
        textView.setGravity(17);
        ln8Var2.addView(textView, sye.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        zo3 zo3Var = new zo3(this, (byte) 24);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(ln8Var, zo3Var);
    }

    public final void a(boolean z, gn8 gn8Var) {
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
            public final on8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                on8 on8Var = this.b;
                switch (b) {
                    case 0:
                        on8Var.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        on8Var.c.invalidate();
                        on8Var.d.invalidate();
                        mn8 mn8Var = on8Var.K;
                        if (mn8Var != null) {
                            mn8Var.invalidate();
                        }
                        on8Var.e();
                        return;
                    default:
                        on8Var.F = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.g0.addListener(new cx(this, z, gn8Var, (byte) 7));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.g0;
        j63 j63Var = j63.h;
        valueAnimator3.setInterpolator(j63Var);
        this.g0.setDuration(j);
        this.g0.start();
        float f4 = this.F;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.h0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final on8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                on8 on8Var = this.b;
                switch (b) {
                    case 0:
                        on8Var.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        on8Var.c.invalidate();
                        on8Var.d.invalidate();
                        mn8 mn8Var = on8Var.K;
                        if (mn8Var != null) {
                            mn8Var.invalidate();
                        }
                        on8Var.e();
                        return;
                    default:
                        on8Var.F = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.h0.addListener(new zh4((byte) 23, this, z));
        this.h0.setDuration(((float) j) * 1.5f);
        this.h0.setInterpolator(j63Var);
        this.h0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        ld2 ld2Var;
        q99 q99Var;
        if (z && (q99Var = this.R) != null && q99Var.getReactionsWindow() != null && !this.R.getReactionsWindow().r) {
            this.R.b();
        } else if (this.d0) {
        } else {
            this.d0 = true;
            this.Z = false;
            is1 is1Var = this.f;
            is1Var.h();
            if (is1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (ld2Var = this.M) != null) {
                    ld2Var.setVisibility(4);
                    this.M.invalidate();
                }
            } else {
                ld2 ld2Var2 = this.M;
                if (ld2Var2 != null) {
                    ld2Var2.setVisibility(0);
                    ld2 ld2Var3 = this.M;
                    ld2Var3.g6 = null;
                    ld2Var3.invalidate();
                }
            }
            this.e0 = !z;
            d();
            a(false, new gn8(this, z2));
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
            ln8 ln8Var = this.c;
            if (ln8Var.getWidth() > 0) {
                ld2 ld2Var = this.M;
                if (ld2Var != null) {
                    int[] iArr = new int[2];
                    ld2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    eu5 eu5Var = this.r;
                    this.X = i2 - eu5Var.a;
                    float f = iArr[1] - eu5Var.b;
                    this.Y = f;
                    if (!this.c0) {
                        this.c0 = true;
                        this.a0 = f;
                        if (this.U != null) {
                            float height = f + this.M.getHeight() + this.U.getHeight();
                            int height2 = ln8Var.getHeight();
                            eu5 eu5Var2 = this.r;
                            if (height > ((height2 - eu5Var2.b) - eu5Var2.d) - ol.M(66.0f)) {
                                int height3 = ln8Var.getHeight();
                                eu5 eu5Var3 = this.r;
                                this.a0 = ((((height3 - eu5Var3.b) - eu5Var3.d) - ol.M(66.0f)) - this.M.getHeight()) - this.U.getHeight();
                            }
                        }
                        int Y1 = this.K.Y1(this.Q);
                        this.K.X1(Y1);
                        float W1 = this.K.W1(Y1);
                        float f2 = this.Y;
                        this.b0 = f2;
                        float f3 = (int) W1;
                        int height4 = ln8Var.getHeight();
                        eu5 eu5Var4 = this.r;
                        int M = ((height4 - eu5Var4.b) - eu5Var4.d) - ol.M(78.0f);
                        TextView textView = this.h;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = ln8Var.getHeight();
                            eu5 eu5Var5 = this.r;
                            this.b0 = ((((height5 - eu5Var5.b) - eu5Var5.d) - ol.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.S != null) {
                            float height6 = this.b0 + f3 + viewGroup.getHeight();
                            int height7 = ln8Var.getHeight();
                            eu5 eu5Var6 = this.r;
                            if (height6 > (((height7 - eu5Var6.b) - eu5Var6.d) - ol.M(78.0f)) - textView.getHeight()) {
                                int height8 = ln8Var.getHeight();
                                eu5 eu5Var7 = this.r;
                                this.b0 = (((((height8 - eu5Var7.b) - eu5Var7.d) - ol.M(78.0f)) - textView.getHeight()) - i) - this.S.getHeight();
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
        float V1 = ol.V1(positionAnimated, 0, -is1Var.getWidth());
        float V12 = ol.V1(positionAnimated, is1Var.getWidth(), 0);
        if (this.Z) {
            ViewGroup viewGroup = this.U;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.Y;
                this.a0 = f5;
                float height = f5 + this.M.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                ln8 ln8Var = this.c;
                int height2 = ln8Var.getHeight();
                eu5 eu5Var = this.r;
                if (height > ((height2 - eu5Var.b) - eu5Var.d) - ol.M(66.0f)) {
                    int height3 = ln8Var.getHeight();
                    eu5 eu5Var2 = this.r;
                    this.a0 = ((((height3 - eu5Var2.b) - eu5Var2.d) - ol.M(66.0f)) - this.M.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        nn8 nn8Var = this.L;
        float f6 = this.X;
        if (this.e0) {
            f = 1.0f;
        } else {
            f = this.E;
        }
        nn8Var.setTranslationX(ol.S1(f6, 0.0f, f) + V12);
        nn8 nn8Var2 = this.L;
        float f7 = this.Y;
        float f8 = this.a0;
        if (this.e0) {
            f2 = 1.0f;
        } else {
            f2 = this.E;
        }
        nn8Var2.setTranslationY(ol.S1(f7, f8, f2));
        ViewGroup viewGroup2 = this.U;
        ln8 ln8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.J;
            nn8 nn8Var3 = this.L;
            if (z) {
                viewGroup2.setTranslationX(((this.L.getPollButtonsLeft() + ((V12 + 0.0f) + nn8Var3.getLeft())) - ol.M(8.0f)) - this.U.getLeft());
            } else {
                float f9 = V12 + 0.0f;
                if (nn8Var3.b3()) {
                    i = ol.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.L.getLeft()) - this.U.getLeft());
            }
            this.V = ln8Var2.getMeasuredWidth() - (this.U.getX() - V12);
            this.U.setTranslationY(((this.L.getY() + this.L.getHeight()) - this.U.getTop()) - ln8Var2.getTop());
            this.U.setAlpha(this.E);
            float S1 = ol.S1(0.75f, 1.0f, this.E);
            this.U.setScaleX(S1);
            this.U.setScaleY(S1);
        }
        mn8 mn8Var = this.K;
        float f10 = this.X;
        if (this.e0) {
            f3 = 1.0f;
        } else {
            f3 = this.E;
        }
        mn8Var.setTranslationX(ol.S1(f10, 0.0f, f3) + V1);
        mn8 mn8Var2 = this.K;
        float f11 = this.Y;
        float f12 = this.b0;
        if (this.e0) {
            f4 = 1.0f;
        } else {
            f4 = this.E;
        }
        mn8Var2.setTranslationY(ol.S1(f11, f12, f4));
        if (this.S != null) {
            int Y1 = this.K.Y1(this.Q);
            this.K.X1(Y1);
            float W1 = this.K.W1(Y1);
            boolean z2 = this.J;
            ViewGroup viewGroup3 = this.S;
            mn8 mn8Var3 = this.K;
            if (z2) {
                viewGroup3.setTranslationX(((this.K.getPollButtonsLeft() + ((V1 + 0.0f) + mn8Var3.getLeft())) - ol.M(8.0f)) - this.S.getLeft());
            } else {
                float f13 = V1 + 0.0f;
                if (mn8Var3.b3()) {
                    i2 = ol.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.K.getLeft()) - this.S.getLeft());
            }
            this.T = ln8Var2.getMeasuredWidth() - (this.S.getX() - V12);
            this.S.setTranslationY(((this.K.getY() + ((int) W1)) - this.S.getTop()) - ln8Var2.getTop());
            this.S.setAlpha(this.E);
            float S12 = ol.S1(0.75f, 1.0f, this.E);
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
            this.R.setTranslationY(Math.max(0.0f, ((this.L.getY() - this.R.getHeight()) + ol.M(22.0f)) - ln8Var2.getTop()));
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
        s97 s97Var = this.n;
        s97Var.setSelectedTab(positionAnimated);
        s97Var.setAlpha(this.E);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ln8 ln8Var = this.c;
        setContentView(ln8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        ol.m(attributes);
        window.setAttributes(attributes);
        ln8Var.setSystemUiVisibility(1284);
        ol.k3(ln8Var, !wtb.I.o());
    }

    @Override
    public final void show() {
        if (!ol.L1(getContext())) {
            return;
        }
        super.show();
        vz9.d(new yw4(this, (byte) 28));
        this.P = true;
        a(true, null);
    }
}
