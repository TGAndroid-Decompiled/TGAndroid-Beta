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
public final class kz8 extends Dialog {
    public float H;
    public float I;
    public final gb5 J;
    public final ko0 K;
    public fi7 L;
    public boolean M;
    public iz8 N;
    public jz8 O;
    public eg2 P;
    public float Q;
    public float R;
    public boolean S;
    public byte[] T;
    public bm9 U;
    public ViewGroup V;
    public float W;
    public ViewGroup X;
    public float Y;
    public boolean Z;
    public final Activity a;
    public float a0;
    public final h8c b;
    public float b0;
    public final hz8 c;
    public boolean c0;
    public final hz8 d;
    public float d0;
    public final hz8 e;
    public float e0;
    public final gu1 f;
    public boolean f0;
    public boolean g0;
    public final TextView h;
    public boolean h0;
    public qw1 i0;
    public ValueAnimator j0;
    public ValueAnimator k0;
    public final ej7 n;
    public b36 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public kz8(Activity activity, h8c h8cVar) {
        super(activity, 2131755352);
        this.r = b36.e;
        this.Q = 0.0f;
        this.R = 0.0f;
        this.W = -1.0f;
        this.Y = -1.0f;
        this.g0 = false;
        this.a = activity;
        this.b = h8cVar;
        hz8 hz8Var = new hz8(this, activity, (byte) 0);
        this.c = hz8Var;
        hz8Var.setOnClickListener(new jx6(this, (byte) 27));
        gb5 gb5Var = new gb5();
        this.J = gb5Var;
        ko0 ko0Var = new ko0(gb5Var, gb5Var, gb5Var);
        this.K = ko0Var;
        ko0Var.h = new c6d(hz8Var);
        ko0Var.i = hz8Var;
        hz8 hz8Var2 = new hz8(this, activity, (byte) 1);
        this.d = hz8Var2;
        hz8Var2.setClipToPadding(false);
        hz8Var.addView(hz8Var2, mgf.e(-1, -1, 119));
        gu1 gu1Var = new gu1((byte) 6, activity, this);
        this.f = gu1Var;
        gu1Var.setAdapter(new aq0((byte) 4, activity, this));
        hz8Var2.addView(gu1Var, mgf.e(-1, -1, 119));
        hz8 hz8Var3 = new hz8(this, activity, (byte) 2);
        this.e = hz8Var3;
        hz8Var2.addView(hz8Var3, mgf.e(-1, -1, 119));
        ej7 ej7Var = new ej7(activity, h8cVar);
        this.n = ej7Var;
        ej7Var.a(0, xo6.M0(2131746729, null));
        ej7Var.a(1, xo6.M0(2131746728, null));
        hz8Var2.addView(ej7Var, mgf.e(-1, 66, 80));
        ej7Var.setOnTabClick(new sj7(gu1Var, (byte) 16));
        io0 c = ko0Var.c(ej7Var, null, false);
        c.q(fie.k(h8cVar));
        c.V.e = true;
        c.r(cn.M(8.0f));
        c.s(cn.M(16.0f));
        ej7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(ej7Var.getColor());
        textView.setText(xo6.M0(2131746730, null));
        textView.setGravity(17);
        hz8Var2.addView(textView, mgf.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        oo4 oo4Var = new oo4(this, (byte) 29);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(hz8Var, oo4Var);
    }

    public final void a(boolean z, cz8 cz8Var) {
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
            public final kz8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                kz8 kz8Var = this.b;
                switch (b) {
                    case 0:
                        kz8Var.H = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        kz8Var.c.invalidate();
                        kz8Var.d.invalidate();
                        iz8 iz8Var = kz8Var.N;
                        if (iz8Var != null) {
                            iz8Var.invalidate();
                        }
                        kz8Var.e();
                        return;
                    default:
                        kz8Var.I = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.j0.addListener(new qy(this, z, cz8Var, (byte) 7));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.j0;
        m93 m93Var = m93.h;
        valueAnimator3.setInterpolator(m93Var);
        this.j0.setDuration(j);
        this.j0.start();
        float f4 = this.I;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.k0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final kz8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                kz8 kz8Var = this.b;
                switch (b) {
                    case 0:
                        kz8Var.H = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        kz8Var.c.invalidate();
                        kz8Var.d.invalidate();
                        iz8 iz8Var = kz8Var.N;
                        if (iz8Var != null) {
                            iz8Var.invalidate();
                        }
                        kz8Var.e();
                        return;
                    default:
                        kz8Var.I = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.k0.addListener(new yp4((byte) 22, this, z));
        this.k0.setDuration(((float) j) * 1.5f);
        this.k0.setInterpolator(m93Var);
        this.k0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        eg2 eg2Var;
        bm9 bm9Var;
        if (z && (bm9Var = this.U) != null && bm9Var.getReactionsWindow() != null && !this.U.getReactionsWindow().r) {
            this.U.b();
        } else if (this.g0) {
        } else {
            this.g0 = true;
            this.c0 = false;
            gu1 gu1Var = this.f;
            gu1Var.j();
            if (gu1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (eg2Var = this.P) != null) {
                    eg2Var.setVisibility(4);
                    this.P.invalidate();
                }
            } else {
                eg2 eg2Var2 = this.P;
                if (eg2Var2 != null) {
                    eg2Var2.setVisibility(0);
                    eg2 eg2Var3 = this.P;
                    eg2Var3.j6 = null;
                    eg2Var3.invalidate();
                }
            }
            this.h0 = !z;
            d();
            a(false, new cz8(this, z2));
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
            hz8 hz8Var = this.c;
            if (hz8Var.getWidth() > 0) {
                eg2 eg2Var = this.P;
                if (eg2Var != null) {
                    int[] iArr = new int[2];
                    eg2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    b36 b36Var = this.r;
                    this.a0 = i2 - b36Var.a;
                    float f = iArr[1] - b36Var.b;
                    this.b0 = f;
                    if (!this.f0) {
                        this.f0 = true;
                        this.d0 = f;
                        if (this.X != null) {
                            float height = f + this.P.getHeight() + this.X.getHeight();
                            int height2 = hz8Var.getHeight();
                            b36 b36Var2 = this.r;
                            if (height > ((height2 - b36Var2.b) - b36Var2.d) - cn.M(66.0f)) {
                                int height3 = hz8Var.getHeight();
                                b36 b36Var3 = this.r;
                                this.d0 = ((((height3 - b36Var3.b) - b36Var3.d) - cn.M(66.0f)) - this.P.getHeight()) - this.X.getHeight();
                            }
                        }
                        int b2 = this.N.b2(this.T);
                        this.N.a2(b2);
                        float Z1 = this.N.Z1(b2);
                        float f2 = this.b0;
                        this.e0 = f2;
                        float f3 = (int) Z1;
                        int height4 = hz8Var.getHeight();
                        b36 b36Var4 = this.r;
                        int M = ((height4 - b36Var4.b) - b36Var4.d) - cn.M(78.0f);
                        TextView textView = this.h;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = hz8Var.getHeight();
                            b36 b36Var5 = this.r;
                            this.e0 = ((((height5 - b36Var5.b) - b36Var5.d) - cn.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.V != null) {
                            float height6 = this.e0 + f3 + viewGroup.getHeight();
                            int height7 = hz8Var.getHeight();
                            b36 b36Var6 = this.r;
                            if (height6 > (((height7 - b36Var6.b) - b36Var6.d) - cn.M(78.0f)) - textView.getHeight()) {
                                int height8 = hz8Var.getHeight();
                                b36 b36Var7 = this.r;
                                this.e0 = (((((height8 - b36Var7.b) - b36Var7.d) - cn.M(78.0f)) - textView.getHeight()) - i) - this.V.getHeight();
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
        gu1 gu1Var = this.f;
        float positionAnimated = gu1Var.getPositionAnimated();
        int i2 = 0;
        float Y1 = cn.Y1(positionAnimated, 0, -gu1Var.getWidth());
        float Y12 = cn.Y1(positionAnimated, gu1Var.getWidth(), 0);
        if (this.c0) {
            ViewGroup viewGroup = this.X;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.b0;
                this.d0 = f5;
                float height = f5 + this.P.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                hz8 hz8Var = this.c;
                int height2 = hz8Var.getHeight();
                b36 b36Var = this.r;
                if (height > ((height2 - b36Var.b) - b36Var.d) - cn.M(66.0f)) {
                    int height3 = hz8Var.getHeight();
                    b36 b36Var2 = this.r;
                    this.d0 = ((((height3 - b36Var2.b) - b36Var2.d) - cn.M(66.0f)) - this.P.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        jz8 jz8Var = this.O;
        float f6 = this.a0;
        if (this.h0) {
            f = 1.0f;
        } else {
            f = this.H;
        }
        jz8Var.setTranslationX(cn.V1(f6, 0.0f, f) + Y12);
        jz8 jz8Var2 = this.O;
        float f7 = this.b0;
        float f8 = this.d0;
        if (this.h0) {
            f2 = 1.0f;
        } else {
            f2 = this.H;
        }
        jz8Var2.setTranslationY(cn.V1(f7, f8, f2));
        ViewGroup viewGroup2 = this.X;
        hz8 hz8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.M;
            jz8 jz8Var3 = this.O;
            if (z) {
                viewGroup2.setTranslationX(((this.O.getPollButtonsLeft() + ((Y12 + 0.0f) + jz8Var3.getLeft())) - cn.M(8.0f)) - this.X.getLeft());
            } else {
                float f9 = Y12 + 0.0f;
                if (jz8Var3.n3()) {
                    i = cn.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.O.getLeft()) - this.X.getLeft());
            }
            this.Y = hz8Var2.getMeasuredWidth() - (this.X.getX() - Y12);
            this.X.setTranslationY(((this.O.getY() + this.O.getHeight()) - this.X.getTop()) - hz8Var2.getTop());
            this.X.setAlpha(this.H);
            float V1 = cn.V1(0.75f, 1.0f, this.H);
            this.X.setScaleX(V1);
            this.X.setScaleY(V1);
        }
        iz8 iz8Var = this.N;
        float f10 = this.a0;
        if (this.h0) {
            f3 = 1.0f;
        } else {
            f3 = this.H;
        }
        iz8Var.setTranslationX(cn.V1(f10, 0.0f, f3) + Y1);
        iz8 iz8Var2 = this.N;
        float f11 = this.b0;
        float f12 = this.e0;
        if (this.h0) {
            f4 = 1.0f;
        } else {
            f4 = this.H;
        }
        iz8Var2.setTranslationY(cn.V1(f11, f12, f4));
        if (this.V != null) {
            int b2 = this.N.b2(this.T);
            this.N.a2(b2);
            float Z1 = this.N.Z1(b2);
            boolean z2 = this.M;
            ViewGroup viewGroup3 = this.V;
            iz8 iz8Var3 = this.N;
            if (z2) {
                viewGroup3.setTranslationX(((this.N.getPollButtonsLeft() + ((Y1 + 0.0f) + iz8Var3.getLeft())) - cn.M(8.0f)) - this.V.getLeft());
            } else {
                float f13 = Y1 + 0.0f;
                if (iz8Var3.n3()) {
                    i2 = cn.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.N.getLeft()) - this.V.getLeft());
            }
            this.W = hz8Var2.getMeasuredWidth() - (this.V.getX() - Y12);
            this.V.setTranslationY(((this.N.getY() + ((int) Z1)) - this.V.getTop()) - hz8Var2.getTop());
            this.V.setAlpha(this.H);
            float V12 = cn.V1(0.75f, 1.0f, this.H);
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
            this.U.setTranslationY(Math.max(0.0f, ((this.O.getY() - this.U.getHeight()) + cn.M(22.0f)) - hz8Var2.getTop()));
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
        ej7 ej7Var = this.n;
        ej7Var.setSelectedTab(positionAnimated);
        ej7Var.setAlpha(this.H);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        hz8 hz8Var = this.c;
        setContentView(hz8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        cn.m(attributes);
        window.setAttributes(attributes);
        hz8Var.setSystemUiVisibility(1284);
        cn.n3(hz8Var, !l8c.I.o());
    }

    @Override
    public final void show() {
        if (!cn.O1(getContext())) {
            return;
        }
        super.show();
        qca.d(new o35(this, (byte) 29));
        this.S = true;
        a(true, null);
    }
}
