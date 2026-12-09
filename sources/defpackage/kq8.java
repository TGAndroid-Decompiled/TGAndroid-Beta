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
public final class kq8 extends Dialog {
    public float E;
    public float F;
    public final r45 G;
    public final sm0 H;
    public pa7 I;
    public boolean J;
    public iq8 K;
    public jq8 L;
    public vd2 M;
    public float N;
    public float O;
    public boolean P;
    public byte[] Q;
    public nc9 R;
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
    public final iwb b;
    public float b0;
    public final hq8 c;
    public boolean c0;
    public final hq8 d;
    public boolean d0;
    public final hq8 e;
    public boolean e0;
    public final ts1 f;
    public dv1 f0;
    public ValueAnimator g0;
    public final TextView h;
    public ValueAnimator h0;
    public final pb7 n;
    public yv5 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public kq8(Activity activity, iwb iwbVar) {
        super(activity, 2131755352);
        this.r = yv5.e;
        this.N = 0.0f;
        this.O = 0.0f;
        this.T = -1.0f;
        this.V = -1.0f;
        this.d0 = false;
        this.a = activity;
        this.b = iwbVar;
        hq8 hq8Var = new hq8(this, activity, (byte) 0);
        this.c = hq8Var;
        hq8Var.setOnClickListener(new sc7(this, (byte) 24));
        r45 r45Var = new r45();
        this.G = r45Var;
        sm0 sm0Var = new sm0(r45Var, r45Var, r45Var);
        this.H = sm0Var;
        sm0Var.h = new prc(hq8Var);
        sm0Var.i = hq8Var;
        hq8 hq8Var2 = new hq8(this, activity, (byte) 1);
        this.d = hq8Var2;
        hq8Var2.setClipToPadding(false);
        hq8Var.addView(hq8Var2, k1f.e(-1, -1, 119));
        ts1 ts1Var = new ts1((byte) 6, activity, this);
        this.f = ts1Var;
        ts1Var.setAdapter(new jo0((byte) 4, activity, this));
        hq8Var2.addView(ts1Var, k1f.e(-1, -1, 119));
        hq8 hq8Var3 = new hq8(this, activity, (byte) 2);
        this.e = hq8Var3;
        hq8Var2.addView(hq8Var3, k1f.e(-1, -1, 119));
        pb7 pb7Var = new pb7(activity, iwbVar);
        this.n = pb7Var;
        pb7Var.a(0, kh6.M0(2131746834, null));
        pb7Var.a(1, kh6.M0(2131746833, null));
        hq8Var2.addView(pb7Var, k1f.e(-1, 66, 80));
        pb7Var.setOnTabClick(new io7(ts1Var, (byte) 15));
        qm0 c = sm0Var.c(pb7Var, null, false);
        c.q(v2e.k(iwbVar));
        c.T.e = true;
        c.r(bm.M(8.0f));
        c.s(bm.M(16.0f));
        pb7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(pb7Var.getColor());
        textView.setText(kh6.M0(2131746835, null));
        textView.setGravity(17);
        hq8Var2.addView(textView, k1f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        tm4 tm4Var = new tm4(this, (byte) 23);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(hq8Var, tm4Var);
    }

    public final void a(boolean z, cq8 cq8Var) {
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
            public final kq8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                kq8 kq8Var = this.b;
                switch (b) {
                    case 0:
                        kq8Var.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        kq8Var.c.invalidate();
                        kq8Var.d.invalidate();
                        iq8 iq8Var = kq8Var.K;
                        if (iq8Var != null) {
                            iq8Var.invalidate();
                        }
                        kq8Var.e();
                        return;
                    default:
                        kq8Var.F = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.g0.addListener(new nx(this, z, cq8Var, (byte) 7));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.g0;
        t63 t63Var = t63.h;
        valueAnimator3.setInterpolator(t63Var);
        this.g0.setDuration(j);
        this.g0.start();
        float f4 = this.F;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.h0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final kq8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                kq8 kq8Var = this.b;
                switch (b) {
                    case 0:
                        kq8Var.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        kq8Var.c.invalidate();
                        kq8Var.d.invalidate();
                        iq8 iq8Var = kq8Var.K;
                        if (iq8Var != null) {
                            iq8Var.invalidate();
                        }
                        kq8Var.e();
                        return;
                    default:
                        kq8Var.F = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.h0.addListener(new si4((byte) 23, this, z));
        this.h0.setDuration(((float) j) * 1.5f);
        this.h0.setInterpolator(t63Var);
        this.h0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        vd2 vd2Var;
        nc9 nc9Var;
        if (z && (nc9Var = this.R) != null && nc9Var.getReactionsWindow() != null && !this.R.getReactionsWindow().r) {
            this.R.b();
        } else if (this.d0) {
        } else {
            this.d0 = true;
            this.Z = false;
            ts1 ts1Var = this.f;
            ts1Var.h();
            if (ts1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (vd2Var = this.M) != null) {
                    vd2Var.setVisibility(4);
                    this.M.invalidate();
                }
            } else {
                vd2 vd2Var2 = this.M;
                if (vd2Var2 != null) {
                    vd2Var2.setVisibility(0);
                    vd2 vd2Var3 = this.M;
                    vd2Var3.f6 = null;
                    vd2Var3.invalidate();
                }
            }
            this.e0 = !z;
            d();
            a(false, new cq8(this, z2));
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
            hq8 hq8Var = this.c;
            if (hq8Var.getWidth() > 0) {
                vd2 vd2Var = this.M;
                if (vd2Var != null) {
                    int[] iArr = new int[2];
                    vd2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    yv5 yv5Var = this.r;
                    this.X = i2 - yv5Var.a;
                    float f = iArr[1] - yv5Var.b;
                    this.Y = f;
                    if (!this.c0) {
                        this.c0 = true;
                        this.a0 = f;
                        if (this.U != null) {
                            float height = f + this.M.getHeight() + this.U.getHeight();
                            int height2 = hq8Var.getHeight();
                            yv5 yv5Var2 = this.r;
                            if (height > ((height2 - yv5Var2.b) - yv5Var2.d) - bm.M(66.0f)) {
                                int height3 = hq8Var.getHeight();
                                yv5 yv5Var3 = this.r;
                                this.a0 = ((((height3 - yv5Var3.b) - yv5Var3.d) - bm.M(66.0f)) - this.M.getHeight()) - this.U.getHeight();
                            }
                        }
                        int X1 = this.K.X1(this.Q);
                        this.K.W1(X1);
                        float V1 = this.K.V1(X1);
                        float f2 = this.Y;
                        this.b0 = f2;
                        float f3 = (int) V1;
                        int height4 = hq8Var.getHeight();
                        yv5 yv5Var4 = this.r;
                        int M = ((height4 - yv5Var4.b) - yv5Var4.d) - bm.M(78.0f);
                        TextView textView = this.h;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = hq8Var.getHeight();
                            yv5 yv5Var5 = this.r;
                            this.b0 = ((((height5 - yv5Var5.b) - yv5Var5.d) - bm.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.S != null) {
                            float height6 = this.b0 + f3 + viewGroup.getHeight();
                            int height7 = hq8Var.getHeight();
                            yv5 yv5Var6 = this.r;
                            if (height6 > (((height7 - yv5Var6.b) - yv5Var6.d) - bm.M(78.0f)) - textView.getHeight()) {
                                int height8 = hq8Var.getHeight();
                                yv5 yv5Var7 = this.r;
                                this.b0 = (((((height8 - yv5Var7.b) - yv5Var7.d) - bm.M(78.0f)) - textView.getHeight()) - i) - this.S.getHeight();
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
        ts1 ts1Var = this.f;
        float positionAnimated = ts1Var.getPositionAnimated();
        int i2 = 0;
        float X1 = bm.X1(positionAnimated, 0, -ts1Var.getWidth());
        float X12 = bm.X1(positionAnimated, ts1Var.getWidth(), 0);
        if (this.Z) {
            ViewGroup viewGroup = this.U;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.Y;
                this.a0 = f5;
                float height = f5 + this.M.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                hq8 hq8Var = this.c;
                int height2 = hq8Var.getHeight();
                yv5 yv5Var = this.r;
                if (height > ((height2 - yv5Var.b) - yv5Var.d) - bm.M(66.0f)) {
                    int height3 = hq8Var.getHeight();
                    yv5 yv5Var2 = this.r;
                    this.a0 = ((((height3 - yv5Var2.b) - yv5Var2.d) - bm.M(66.0f)) - this.M.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        jq8 jq8Var = this.L;
        float f6 = this.X;
        if (this.e0) {
            f = 1.0f;
        } else {
            f = this.E;
        }
        jq8Var.setTranslationX(bm.U1(f6, 0.0f, f) + X12);
        jq8 jq8Var2 = this.L;
        float f7 = this.Y;
        float f8 = this.a0;
        if (this.e0) {
            f2 = 1.0f;
        } else {
            f2 = this.E;
        }
        jq8Var2.setTranslationY(bm.U1(f7, f8, f2));
        ViewGroup viewGroup2 = this.U;
        hq8 hq8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.J;
            jq8 jq8Var3 = this.L;
            if (z) {
                viewGroup2.setTranslationX(((this.L.getPollButtonsLeft() + ((X12 + 0.0f) + jq8Var3.getLeft())) - bm.M(8.0f)) - this.U.getLeft());
            } else {
                float f9 = X12 + 0.0f;
                if (jq8Var3.Z2()) {
                    i = bm.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.L.getLeft()) - this.U.getLeft());
            }
            this.V = hq8Var2.getMeasuredWidth() - (this.U.getX() - X12);
            this.U.setTranslationY(((this.L.getY() + this.L.getHeight()) - this.U.getTop()) - hq8Var2.getTop());
            this.U.setAlpha(this.E);
            float U1 = bm.U1(0.75f, 1.0f, this.E);
            this.U.setScaleX(U1);
            this.U.setScaleY(U1);
        }
        iq8 iq8Var = this.K;
        float f10 = this.X;
        if (this.e0) {
            f3 = 1.0f;
        } else {
            f3 = this.E;
        }
        iq8Var.setTranslationX(bm.U1(f10, 0.0f, f3) + X1);
        iq8 iq8Var2 = this.K;
        float f11 = this.Y;
        float f12 = this.b0;
        if (this.e0) {
            f4 = 1.0f;
        } else {
            f4 = this.E;
        }
        iq8Var2.setTranslationY(bm.U1(f11, f12, f4));
        if (this.S != null) {
            int X13 = this.K.X1(this.Q);
            this.K.W1(X13);
            float V1 = this.K.V1(X13);
            boolean z2 = this.J;
            ViewGroup viewGroup3 = this.S;
            iq8 iq8Var3 = this.K;
            if (z2) {
                viewGroup3.setTranslationX(((this.K.getPollButtonsLeft() + ((X1 + 0.0f) + iq8Var3.getLeft())) - bm.M(8.0f)) - this.S.getLeft());
            } else {
                float f13 = X1 + 0.0f;
                if (iq8Var3.Z2()) {
                    i2 = bm.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.K.getLeft()) - this.S.getLeft());
            }
            this.T = hq8Var2.getMeasuredWidth() - (this.S.getX() - X12);
            this.S.setTranslationY(((this.K.getY() + ((int) V1)) - this.S.getTop()) - hq8Var2.getTop());
            this.S.setAlpha(this.E);
            float U12 = bm.U1(0.75f, 1.0f, this.E);
            this.S.setScaleX(U12);
            this.S.setScaleY(U12);
        }
        if (this.e0) {
            this.L.setAlpha(this.E);
            this.K.setAlpha(this.E);
        }
        if (this.R != null) {
            float max = X12 + Math.max(0.0f, ((this.L.getBoundsLeft() + this.L.getBoundsRight()) / 2.0f) - (this.R.getWidth() * 0.8f));
            this.R.setTranslationX(max);
            this.R.setTranslationY(Math.max(0.0f, ((this.L.getY() - this.R.getHeight()) + bm.M(22.0f)) - hq8Var2.getTop()));
            this.R.setAlpha(this.E);
            View windowView = this.R.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.E);
            }
        }
        TextView textView = this.h;
        textView.setTranslationX(X1);
        textView.setAlpha(this.E);
        pb7 pb7Var = this.n;
        pb7Var.setSelectedTab(positionAnimated);
        pb7Var.setAlpha(this.E);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        hq8 hq8Var = this.c;
        setContentView(hq8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        bm.m(attributes);
        window.setAttributes(attributes);
        hq8Var.setSystemUiVisibility(1284);
        bm.m3(hq8Var, !nwb.I.o());
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        super.show();
        j2a.d(new sx4(this, (byte) 29));
        this.P = true;
        a(true, null);
    }
}
