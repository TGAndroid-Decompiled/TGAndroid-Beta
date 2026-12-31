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
public final class sn8 extends Dialog {
    public float H;
    public float I;
    public final f45 J;
    public final en0 K;
    public z77 L;
    public boolean M;
    public qn8 N;
    public rn8 O;
    public hc2 P;
    public float Q;
    public float R;
    public boolean S;
    public byte[] T;
    public c99 U;
    public ViewGroup V;
    public float W;
    public ViewGroup X;
    public float Y;
    public boolean Z;
    public final Activity a;
    public float a0;
    public final wue b;
    public float b0;
    public final pn8 c;
    public boolean c0;
    public final pn8 d;
    public float d0;
    public final pn8 e;
    public float e0;
    public final tr1 f;
    public boolean f0;
    public boolean g0;
    public final TextView h;
    public boolean h0;
    public xt1 i0;
    public ValueAnimator j0;
    public ValueAnimator k0;
    public final w87 n;
    public ut5 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public sn8(Activity activity, wue wueVar) {
        super(activity, 2131755352);
        this.r = ut5.e;
        this.Q = 0.0f;
        this.R = 0.0f;
        this.W = -1.0f;
        this.Y = -1.0f;
        this.g0 = false;
        this.a = activity;
        this.b = wueVar;
        pn8 pn8Var = new pn8(this, activity, (byte) 0);
        this.c = pn8Var;
        pn8Var.setOnClickListener(new ln6(this, (byte) 28));
        f45 f45Var = new f45();
        this.J = f45Var;
        en0 en0Var = new en0(f45Var, f45Var, f45Var);
        this.K = en0Var;
        en0Var.h = new xrf(pn8Var);
        en0Var.i = pn8Var;
        pn8 pn8Var2 = new pn8(this, activity, (byte) 1);
        this.d = pn8Var2;
        pn8Var2.setClipToPadding(false);
        pn8Var.addView(pn8Var2, g2i.e(-1, -1, 119));
        tr1 tr1Var = new tr1((byte) 7, activity, this);
        this.f = tr1Var;
        tr1Var.setAdapter(new to0((byte) 5, activity, this));
        pn8Var2.addView(tr1Var, g2i.e(-1, -1, 119));
        pn8 pn8Var3 = new pn8(this, activity, (byte) 2);
        this.e = pn8Var3;
        pn8Var2.addView(pn8Var3, g2i.e(-1, -1, 119));
        w87 w87Var = new w87(activity, wueVar);
        this.n = w87Var;
        w87Var.a(0, rf6.M0(2131746699, null));
        w87Var.a(1, rf6.M0(2131746698, null));
        pn8Var2.addView(w87Var, g2i.e(-1, 66, 80));
        w87Var.setOnTabClick(new i87(tr1Var, (byte) 17));
        cn0 c = en0Var.c(w87Var, null, false);
        c.q(u3h.k(wueVar));
        c.V.e = true;
        c.r(pm.M(8.0f));
        c.s(pm.M(16.0f));
        w87Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(w87Var.getColor());
        textView.setText(rf6.M0(2131746700, null));
        textView.setGravity(17);
        pn8Var2.addView(textView, g2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        g88 g88Var = new g88(this, (byte) 7);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(pn8Var, g88Var);
    }

    public final void a(boolean z, kn8 kn8Var) {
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
            public final sn8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                sn8 sn8Var = this.b;
                switch (b) {
                    case 0:
                        sn8Var.H = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        sn8Var.c.invalidate();
                        sn8Var.d.invalidate();
                        qn8 qn8Var = sn8Var.N;
                        if (qn8Var != null) {
                            qn8Var.invalidate();
                        }
                        sn8Var.e();
                        return;
                    default:
                        sn8Var.I = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.j0.addListener(new ux(this, z, kn8Var, (byte) 7));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.j0;
        t43 t43Var = t43.h;
        valueAnimator3.setInterpolator(t43Var);
        this.j0.setDuration(j);
        this.j0.start();
        float f4 = this.I;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.k0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final sn8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                sn8 sn8Var = this.b;
                switch (b) {
                    case 0:
                        sn8Var.H = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        sn8Var.c.invalidate();
                        sn8Var.d.invalidate();
                        qn8 qn8Var = sn8Var.N;
                        if (qn8Var != null) {
                            qn8Var.invalidate();
                        }
                        sn8Var.e();
                        return;
                    default:
                        sn8Var.I = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.k0.addListener(new ij4(this, z, (byte) 22));
        this.k0.setDuration(((float) j) * 1.5f);
        this.k0.setInterpolator(t43Var);
        this.k0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        hc2 hc2Var;
        c99 c99Var;
        if (z && (c99Var = this.U) != null && c99Var.getReactionsWindow() != null && !this.U.getReactionsWindow().r) {
            this.U.b();
        } else if (this.g0) {
        } else {
            this.g0 = true;
            this.c0 = false;
            tr1 tr1Var = this.f;
            tr1Var.h();
            if (tr1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (hc2Var = this.P) != null) {
                    hc2Var.setVisibility(4);
                    this.P.invalidate();
                }
            } else {
                hc2 hc2Var2 = this.P;
                if (hc2Var2 != null) {
                    hc2Var2.setVisibility(0);
                    hc2 hc2Var3 = this.P;
                    hc2Var3.j6 = null;
                    hc2Var3.invalidate();
                }
            }
            this.h0 = !z;
            d();
            a(false, new kn8(this, z2));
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
            pn8 pn8Var = this.c;
            if (pn8Var.getWidth() > 0) {
                hc2 hc2Var = this.P;
                if (hc2Var != null) {
                    int[] iArr = new int[2];
                    hc2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    ut5 ut5Var = this.r;
                    this.a0 = i2 - ut5Var.a;
                    float f = iArr[1] - ut5Var.b;
                    this.b0 = f;
                    if (!this.f0) {
                        this.f0 = true;
                        this.d0 = f;
                        if (this.X != null) {
                            float height = f + this.P.getHeight() + this.X.getHeight();
                            int height2 = pn8Var.getHeight();
                            ut5 ut5Var2 = this.r;
                            if (height > ((height2 - ut5Var2.b) - ut5Var2.d) - pm.M(66.0f)) {
                                int height3 = pn8Var.getHeight();
                                ut5 ut5Var3 = this.r;
                                this.d0 = ((((height3 - ut5Var3.b) - ut5Var3.d) - pm.M(66.0f)) - this.P.getHeight()) - this.X.getHeight();
                            }
                        }
                        int e2 = this.N.e2(this.T);
                        this.N.d2(e2);
                        float c2 = this.N.c2(e2);
                        float f2 = this.b0;
                        this.e0 = f2;
                        float f3 = (int) c2;
                        int height4 = pn8Var.getHeight();
                        ut5 ut5Var4 = this.r;
                        int M = ((height4 - ut5Var4.b) - ut5Var4.d) - pm.M(78.0f);
                        TextView textView = this.h;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = pn8Var.getHeight();
                            ut5 ut5Var5 = this.r;
                            this.e0 = ((((height5 - ut5Var5.b) - ut5Var5.d) - pm.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.V != null) {
                            float height6 = this.e0 + f3 + viewGroup.getHeight();
                            int height7 = pn8Var.getHeight();
                            ut5 ut5Var6 = this.r;
                            if (height6 > (((height7 - ut5Var6.b) - ut5Var6.d) - pm.M(78.0f)) - textView.getHeight()) {
                                int height8 = pn8Var.getHeight();
                                ut5 ut5Var7 = this.r;
                                this.e0 = (((((height8 - ut5Var7.b) - ut5Var7.d) - pm.M(78.0f)) - textView.getHeight()) - i) - this.V.getHeight();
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
        tr1 tr1Var = this.f;
        float positionAnimated = tr1Var.getPositionAnimated();
        int i2 = 0;
        float Y1 = pm.Y1(positionAnimated, 0, -tr1Var.getWidth());
        float Y12 = pm.Y1(positionAnimated, tr1Var.getWidth(), 0);
        if (this.c0) {
            ViewGroup viewGroup = this.X;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.b0;
                this.d0 = f5;
                float height = f5 + this.P.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                pn8 pn8Var = this.c;
                int height2 = pn8Var.getHeight();
                ut5 ut5Var = this.r;
                if (height > ((height2 - ut5Var.b) - ut5Var.d) - pm.M(66.0f)) {
                    int height3 = pn8Var.getHeight();
                    ut5 ut5Var2 = this.r;
                    this.d0 = ((((height3 - ut5Var2.b) - ut5Var2.d) - pm.M(66.0f)) - this.P.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        rn8 rn8Var = this.O;
        float f6 = this.a0;
        if (this.h0) {
            f = 1.0f;
        } else {
            f = this.H;
        }
        rn8Var.setTranslationX(pm.V1(f6, 0.0f, f) + Y12);
        rn8 rn8Var2 = this.O;
        float f7 = this.b0;
        float f8 = this.d0;
        if (this.h0) {
            f2 = 1.0f;
        } else {
            f2 = this.H;
        }
        rn8Var2.setTranslationY(pm.V1(f7, f8, f2));
        ViewGroup viewGroup2 = this.X;
        pn8 pn8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.M;
            rn8 rn8Var3 = this.O;
            if (z) {
                viewGroup2.setTranslationX(((this.O.getPollButtonsLeft() + ((Y12 + 0.0f) + rn8Var3.getLeft())) - pm.M(8.0f)) - this.X.getLeft());
            } else {
                float f9 = Y12 + 0.0f;
                if (rn8Var3.q3()) {
                    i = pm.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.O.getLeft()) - this.X.getLeft());
            }
            this.Y = pn8Var2.getMeasuredWidth() - (this.X.getX() - Y12);
            this.X.setTranslationY(((this.O.getY() + this.O.getHeight()) - this.X.getTop()) - pn8Var2.getTop());
            this.X.setAlpha(this.H);
            float V1 = pm.V1(0.75f, 1.0f, this.H);
            this.X.setScaleX(V1);
            this.X.setScaleY(V1);
        }
        qn8 qn8Var = this.N;
        float f10 = this.a0;
        if (this.h0) {
            f3 = 1.0f;
        } else {
            f3 = this.H;
        }
        qn8Var.setTranslationX(pm.V1(f10, 0.0f, f3) + Y1);
        qn8 qn8Var2 = this.N;
        float f11 = this.b0;
        float f12 = this.e0;
        if (this.h0) {
            f4 = 1.0f;
        } else {
            f4 = this.H;
        }
        qn8Var2.setTranslationY(pm.V1(f11, f12, f4));
        if (this.V != null) {
            int e2 = this.N.e2(this.T);
            this.N.d2(e2);
            float c2 = this.N.c2(e2);
            boolean z2 = this.M;
            ViewGroup viewGroup3 = this.V;
            qn8 qn8Var3 = this.N;
            if (z2) {
                viewGroup3.setTranslationX(((this.N.getPollButtonsLeft() + ((Y1 + 0.0f) + qn8Var3.getLeft())) - pm.M(8.0f)) - this.V.getLeft());
            } else {
                float f13 = Y1 + 0.0f;
                if (qn8Var3.q3()) {
                    i2 = pm.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.N.getLeft()) - this.V.getLeft());
            }
            this.W = pn8Var2.getMeasuredWidth() - (this.V.getX() - Y12);
            this.V.setTranslationY(((this.N.getY() + ((int) c2)) - this.V.getTop()) - pn8Var2.getTop());
            this.V.setAlpha(this.H);
            float V12 = pm.V1(0.75f, 1.0f, this.H);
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
            this.U.setTranslationY(Math.max(0.0f, ((this.O.getY() - this.U.getHeight()) + pm.M(22.0f)) - pn8Var2.getTop()));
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
        w87 w87Var = this.n;
        w87Var.setSelectedTab(positionAnimated);
        w87Var.setAlpha(this.H);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        pn8 pn8Var = this.c;
        setContentView(pn8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        pm.m(attributes);
        window.setAttributes(attributes);
        pn8Var.setSystemUiVisibility(1284);
        pm.o3(pn8Var, !ave.I.o());
    }

    @Override
    public final void show() {
        if (!pm.O1(getContext())) {
            return;
        }
        super.show();
        ny9.d(new tw4(this, (byte) 29));
        this.S = true;
        a(true, null);
    }
}
