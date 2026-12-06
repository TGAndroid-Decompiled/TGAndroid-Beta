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
public final class fp8 extends Dialog {
    public float E;
    public float F;
    public final m35 G;
    public final nm0 H;
    public k97 I;
    public boolean J;
    public dp8 K;
    public ep8 L;
    public qd2 M;
    public float N;
    public float O;
    public boolean P;
    public byte[] Q;
    public ib9 R;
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
    public final nvb b;
    public float b0;
    public final bp8 c;
    public boolean c0;
    public final bp8 d;
    public boolean d0;
    public final bp8 e;
    public boolean e0;
    public final os1 f;
    public zu1 f0;
    public ValueAnimator g0;
    public final TextView h;
    public ValueAnimator h0;
    public final ka7 n;
    public uu5 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public fp8(Activity activity, nvb nvbVar) {
        super(activity, 2131755352);
        this.r = uu5.e;
        this.N = 0.0f;
        this.O = 0.0f;
        this.T = -1.0f;
        this.V = -1.0f;
        this.d0 = false;
        this.a = activity;
        this.b = nvbVar;
        bp8 bp8Var = new bp8(this, activity, (byte) 0);
        this.c = bp8Var;
        bp8Var.setOnClickListener(new os7(this, (byte) 22));
        m35 m35Var = new m35();
        this.G = m35Var;
        nm0 nm0Var = new nm0(m35Var, m35Var, m35Var);
        this.H = nm0Var;
        nm0Var.h = new wqc(bp8Var);
        nm0Var.i = bp8Var;
        bp8 bp8Var2 = new bp8(this, activity, (byte) 1);
        this.d = bp8Var2;
        bp8Var2.setClipToPadding(false);
        bp8Var.addView(bp8Var2, n0f.e(-1, -1, 119));
        os1 os1Var = new os1((byte) 6, activity, this);
        this.f = os1Var;
        os1Var.setAdapter(new eo0((byte) 4, activity, this));
        bp8Var2.addView(os1Var, n0f.e(-1, -1, 119));
        bp8 bp8Var3 = new bp8(this, activity, (byte) 2);
        this.e = bp8Var3;
        bp8Var2.addView(bp8Var3, n0f.e(-1, -1, 119));
        ka7 ka7Var = new ka7(activity, nvbVar);
        this.n = ka7Var;
        ka7Var.a(0, fg6.M0(2131746843, null));
        ka7Var.a(1, fg6.M0(2131746842, null));
        bp8Var2.addView(ka7Var, n0f.e(-1, 66, 80));
        ka7Var.setOnTabClick(new cn7(os1Var, (byte) 15));
        lm0 c = nm0Var.c(ka7Var, null, false);
        c.q(c2e.k(nvbVar));
        c.T.e = true;
        c.r(ul.M(8.0f));
        c.s(ul.M(16.0f));
        ka7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(ka7Var.getColor());
        textView.setText(fg6.M0(2131746844, null));
        textView.setGravity(17);
        bp8Var2.addView(textView, n0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        cp8 cp8Var = new cp8(this, (byte) 0);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(bp8Var, cp8Var);
    }

    public final void a(boolean z, vo8 vo8Var) {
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
            public final fp8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                fp8 fp8Var = this.b;
                switch (b) {
                    case 0:
                        fp8Var.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        fp8Var.c.invalidate();
                        fp8Var.d.invalidate();
                        dp8 dp8Var = fp8Var.K;
                        if (dp8Var != null) {
                            dp8Var.invalidate();
                        }
                        fp8Var.e();
                        return;
                    default:
                        fp8Var.F = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.g0.addListener(new ix(this, z, vo8Var, (byte) 7));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.g0;
        n63 n63Var = n63.h;
        valueAnimator3.setInterpolator(n63Var);
        this.g0.setDuration(j);
        this.g0.start();
        float f4 = this.F;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.h0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final fp8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                fp8 fp8Var = this.b;
                switch (b) {
                    case 0:
                        fp8Var.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        fp8Var.c.invalidate();
                        fp8Var.d.invalidate();
                        dp8 dp8Var = fp8Var.K;
                        if (dp8Var != null) {
                            dp8Var.invalidate();
                        }
                        fp8Var.e();
                        return;
                    default:
                        fp8Var.F = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.h0.addListener(new oi4((byte) 23, this, z));
        this.h0.setDuration(((float) j) * 1.5f);
        this.h0.setInterpolator(n63Var);
        this.h0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        qd2 qd2Var;
        ib9 ib9Var;
        if (z && (ib9Var = this.R) != null && ib9Var.getReactionsWindow() != null && !this.R.getReactionsWindow().r) {
            this.R.b();
        } else if (this.d0) {
        } else {
            this.d0 = true;
            this.Z = false;
            os1 os1Var = this.f;
            os1Var.h();
            if (os1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (qd2Var = this.M) != null) {
                    qd2Var.setVisibility(4);
                    this.M.invalidate();
                }
            } else {
                qd2 qd2Var2 = this.M;
                if (qd2Var2 != null) {
                    qd2Var2.setVisibility(0);
                    qd2 qd2Var3 = this.M;
                    qd2Var3.f6 = null;
                    qd2Var3.invalidate();
                }
            }
            this.e0 = !z;
            d();
            a(false, new vo8(this, z2));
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
            bp8 bp8Var = this.c;
            if (bp8Var.getWidth() > 0) {
                qd2 qd2Var = this.M;
                if (qd2Var != null) {
                    int[] iArr = new int[2];
                    qd2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    uu5 uu5Var = this.r;
                    this.X = i2 - uu5Var.a;
                    float f = iArr[1] - uu5Var.b;
                    this.Y = f;
                    if (!this.c0) {
                        this.c0 = true;
                        this.a0 = f;
                        if (this.U != null) {
                            float height = f + this.M.getHeight() + this.U.getHeight();
                            int height2 = bp8Var.getHeight();
                            uu5 uu5Var2 = this.r;
                            if (height > ((height2 - uu5Var2.b) - uu5Var2.d) - ul.M(66.0f)) {
                                int height3 = bp8Var.getHeight();
                                uu5 uu5Var3 = this.r;
                                this.a0 = ((((height3 - uu5Var3.b) - uu5Var3.d) - ul.M(66.0f)) - this.M.getHeight()) - this.U.getHeight();
                            }
                        }
                        int X1 = this.K.X1(this.Q);
                        this.K.W1(X1);
                        float V1 = this.K.V1(X1);
                        float f2 = this.Y;
                        this.b0 = f2;
                        float f3 = (int) V1;
                        int height4 = bp8Var.getHeight();
                        uu5 uu5Var4 = this.r;
                        int M = ((height4 - uu5Var4.b) - uu5Var4.d) - ul.M(78.0f);
                        TextView textView = this.h;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = bp8Var.getHeight();
                            uu5 uu5Var5 = this.r;
                            this.b0 = ((((height5 - uu5Var5.b) - uu5Var5.d) - ul.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.S != null) {
                            float height6 = this.b0 + f3 + viewGroup.getHeight();
                            int height7 = bp8Var.getHeight();
                            uu5 uu5Var6 = this.r;
                            if (height6 > (((height7 - uu5Var6.b) - uu5Var6.d) - ul.M(78.0f)) - textView.getHeight()) {
                                int height8 = bp8Var.getHeight();
                                uu5 uu5Var7 = this.r;
                                this.b0 = (((((height8 - uu5Var7.b) - uu5Var7.d) - ul.M(78.0f)) - textView.getHeight()) - i) - this.S.getHeight();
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
        os1 os1Var = this.f;
        float positionAnimated = os1Var.getPositionAnimated();
        int i2 = 0;
        float W1 = ul.W1(positionAnimated, 0, -os1Var.getWidth());
        float W12 = ul.W1(positionAnimated, os1Var.getWidth(), 0);
        if (this.Z) {
            ViewGroup viewGroup = this.U;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.Y;
                this.a0 = f5;
                float height = f5 + this.M.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                bp8 bp8Var = this.c;
                int height2 = bp8Var.getHeight();
                uu5 uu5Var = this.r;
                if (height > ((height2 - uu5Var.b) - uu5Var.d) - ul.M(66.0f)) {
                    int height3 = bp8Var.getHeight();
                    uu5 uu5Var2 = this.r;
                    this.a0 = ((((height3 - uu5Var2.b) - uu5Var2.d) - ul.M(66.0f)) - this.M.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        ep8 ep8Var = this.L;
        float f6 = this.X;
        if (this.e0) {
            f = 1.0f;
        } else {
            f = this.E;
        }
        ep8Var.setTranslationX(ul.T1(f6, 0.0f, f) + W12);
        ep8 ep8Var2 = this.L;
        float f7 = this.Y;
        float f8 = this.a0;
        if (this.e0) {
            f2 = 1.0f;
        } else {
            f2 = this.E;
        }
        ep8Var2.setTranslationY(ul.T1(f7, f8, f2));
        ViewGroup viewGroup2 = this.U;
        bp8 bp8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.J;
            ep8 ep8Var3 = this.L;
            if (z) {
                viewGroup2.setTranslationX(((this.L.getPollButtonsLeft() + ((W12 + 0.0f) + ep8Var3.getLeft())) - ul.M(8.0f)) - this.U.getLeft());
            } else {
                float f9 = W12 + 0.0f;
                if (ep8Var3.Z2()) {
                    i = ul.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.L.getLeft()) - this.U.getLeft());
            }
            this.V = bp8Var2.getMeasuredWidth() - (this.U.getX() - W12);
            this.U.setTranslationY(((this.L.getY() + this.L.getHeight()) - this.U.getTop()) - bp8Var2.getTop());
            this.U.setAlpha(this.E);
            float T1 = ul.T1(0.75f, 1.0f, this.E);
            this.U.setScaleX(T1);
            this.U.setScaleY(T1);
        }
        dp8 dp8Var = this.K;
        float f10 = this.X;
        if (this.e0) {
            f3 = 1.0f;
        } else {
            f3 = this.E;
        }
        dp8Var.setTranslationX(ul.T1(f10, 0.0f, f3) + W1);
        dp8 dp8Var2 = this.K;
        float f11 = this.Y;
        float f12 = this.b0;
        if (this.e0) {
            f4 = 1.0f;
        } else {
            f4 = this.E;
        }
        dp8Var2.setTranslationY(ul.T1(f11, f12, f4));
        if (this.S != null) {
            int X1 = this.K.X1(this.Q);
            this.K.W1(X1);
            float V1 = this.K.V1(X1);
            boolean z2 = this.J;
            ViewGroup viewGroup3 = this.S;
            dp8 dp8Var3 = this.K;
            if (z2) {
                viewGroup3.setTranslationX(((this.K.getPollButtonsLeft() + ((W1 + 0.0f) + dp8Var3.getLeft())) - ul.M(8.0f)) - this.S.getLeft());
            } else {
                float f13 = W1 + 0.0f;
                if (dp8Var3.Z2()) {
                    i2 = ul.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.K.getLeft()) - this.S.getLeft());
            }
            this.T = bp8Var2.getMeasuredWidth() - (this.S.getX() - W12);
            this.S.setTranslationY(((this.K.getY() + ((int) V1)) - this.S.getTop()) - bp8Var2.getTop());
            this.S.setAlpha(this.E);
            float T12 = ul.T1(0.75f, 1.0f, this.E);
            this.S.setScaleX(T12);
            this.S.setScaleY(T12);
        }
        if (this.e0) {
            this.L.setAlpha(this.E);
            this.K.setAlpha(this.E);
        }
        if (this.R != null) {
            float max = W12 + Math.max(0.0f, ((this.L.getBoundsLeft() + this.L.getBoundsRight()) / 2.0f) - (this.R.getWidth() * 0.8f));
            this.R.setTranslationX(max);
            this.R.setTranslationY(Math.max(0.0f, ((this.L.getY() - this.R.getHeight()) + ul.M(22.0f)) - bp8Var2.getTop()));
            this.R.setAlpha(this.E);
            View windowView = this.R.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.E);
            }
        }
        TextView textView = this.h;
        textView.setTranslationX(W1);
        textView.setAlpha(this.E);
        ka7 ka7Var = this.n;
        ka7Var.setSelectedTab(positionAnimated);
        ka7Var.setAlpha(this.E);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        bp8 bp8Var = this.c;
        setContentView(bp8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        ul.m(attributes);
        window.setAttributes(attributes);
        bp8Var.setSystemUiVisibility(1284);
        ul.l3(bp8Var, !svb.I.o());
    }

    @Override
    public final void show() {
        if (!ul.M1(getContext())) {
            return;
        }
        super.show();
        o1a.d(new ox4(this, (byte) 29));
        this.P = true;
        a(true, null);
    }
}
