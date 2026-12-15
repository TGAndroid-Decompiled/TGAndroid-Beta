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
public final class gr8 extends Dialog {
    public float E;
    public float F;
    public final k55 G;
    public final tm0 H;
    public db7 I;
    public boolean J;
    public er8 K;
    public fr8 L;
    public yd2 M;
    public float N;
    public float O;
    public boolean P;
    public byte[] Q;
    public md9 R;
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
    public final cyb b;
    public float b0;
    public final dr8 c;
    public boolean c0;
    public final dr8 d;
    public boolean d0;
    public final dr8 e;
    public boolean e0;
    public final rs1 f;
    public zu1 f0;
    public ValueAnimator g0;
    public final TextView h;
    public ValueAnimator h0;
    public final dc7 n;
    public xw5 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public gr8(Activity activity, cyb cybVar) {
        super(activity, 2131755352);
        this.r = xw5.e;
        this.N = 0.0f;
        this.O = 0.0f;
        this.T = -1.0f;
        this.V = -1.0f;
        this.d0 = false;
        this.a = activity;
        this.b = cybVar;
        dr8 dr8Var = new dr8(this, activity, (byte) 0);
        this.c = dr8Var;
        dr8Var.setOnClickListener(new gc7(this, (byte) 25));
        k55 k55Var = new k55();
        this.G = k55Var;
        tm0 tm0Var = new tm0(k55Var, k55Var, k55Var);
        this.H = tm0Var;
        tm0Var.h = new ktc(dr8Var);
        tm0Var.i = dr8Var;
        dr8 dr8Var2 = new dr8(this, activity, (byte) 1);
        this.d = dr8Var2;
        dr8Var2.setClipToPadding(false);
        dr8Var.addView(dr8Var2, l3f.e(-1, -1, 119));
        rs1 rs1Var = new rs1((byte) 6, activity, this);
        this.f = rs1Var;
        rs1Var.setAdapter(new ko0((byte) 4, activity, this));
        dr8Var2.addView(rs1Var, l3f.e(-1, -1, 119));
        dr8 dr8Var3 = new dr8(this, activity, (byte) 2);
        this.e = dr8Var3;
        dr8Var2.addView(dr8Var3, l3f.e(-1, -1, 119));
        dc7 dc7Var = new dc7(activity, cybVar);
        this.n = dc7Var;
        dc7Var.a(0, ki6.M0(2131746810, null));
        dc7Var.a(1, ki6.M0(2131746809, null));
        dr8Var2.addView(dc7Var, l3f.e(-1, 66, 80));
        dc7Var.setOnTabClick(new ob7(rs1Var, (byte) 17));
        rm0 c = tm0Var.c(dc7Var, null, false);
        c.q(u4e.k(cybVar));
        c.T.e = true;
        c.r(bm.M(8.0f));
        c.s(bm.M(16.0f));
        dc7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(dc7Var.getColor());
        textView.setText(ki6.M0(2131746811, null));
        textView.setGravity(17);
        dr8Var2.addView(textView, l3f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        pd3 pd3Var = new pd3(this, (byte) 29);
        WeakHashMap weakHashMap = vrc.a;
        nrc.i(dr8Var, pd3Var);
    }

    public final void a(boolean z, yq8 yq8Var) {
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
            public final gr8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                gr8 gr8Var = this.b;
                switch (b) {
                    case 0:
                        gr8Var.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        gr8Var.c.invalidate();
                        gr8Var.d.invalidate();
                        er8 er8Var = gr8Var.K;
                        if (er8Var != null) {
                            er8Var.invalidate();
                        }
                        gr8Var.e();
                        return;
                    default:
                        gr8Var.F = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.g0.addListener(new nx(this, z, yq8Var, (byte) 7));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.g0;
        f73 f73Var = f73.h;
        valueAnimator3.setInterpolator(f73Var);
        this.g0.setDuration(j);
        this.g0.start();
        float f4 = this.F;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.h0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final gr8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                gr8 gr8Var = this.b;
                switch (b) {
                    case 0:
                        gr8Var.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        gr8Var.c.invalidate();
                        gr8Var.d.invalidate();
                        er8 er8Var = gr8Var.K;
                        if (er8Var != null) {
                            er8Var.invalidate();
                        }
                        gr8Var.e();
                        return;
                    default:
                        gr8Var.F = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.h0.addListener(new gj4((byte) 23, this, z));
        this.h0.setDuration(((float) j) * 1.5f);
        this.h0.setInterpolator(f73Var);
        this.h0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        yd2 yd2Var;
        md9 md9Var;
        if (z && (md9Var = this.R) != null && md9Var.getReactionsWindow() != null && !this.R.getReactionsWindow().r) {
            this.R.b();
        } else if (this.d0) {
        } else {
            this.d0 = true;
            this.Z = false;
            rs1 rs1Var = this.f;
            rs1Var.j();
            if (rs1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (yd2Var = this.M) != null) {
                    yd2Var.setVisibility(4);
                    this.M.invalidate();
                }
            } else {
                yd2 yd2Var2 = this.M;
                if (yd2Var2 != null) {
                    yd2Var2.setVisibility(0);
                    yd2 yd2Var3 = this.M;
                    yd2Var3.g6 = null;
                    yd2Var3.invalidate();
                }
            }
            this.e0 = !z;
            d();
            a(false, new yq8(this, z2));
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
            dr8 dr8Var = this.c;
            if (dr8Var.getWidth() > 0) {
                yd2 yd2Var = this.M;
                if (yd2Var != null) {
                    int[] iArr = new int[2];
                    yd2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    xw5 xw5Var = this.r;
                    this.X = i2 - xw5Var.a;
                    float f = iArr[1] - xw5Var.b;
                    this.Y = f;
                    if (!this.c0) {
                        this.c0 = true;
                        this.a0 = f;
                        if (this.U != null) {
                            float height = f + this.M.getHeight() + this.U.getHeight();
                            int height2 = dr8Var.getHeight();
                            xw5 xw5Var2 = this.r;
                            if (height > ((height2 - xw5Var2.b) - xw5Var2.d) - bm.M(66.0f)) {
                                int height3 = dr8Var.getHeight();
                                xw5 xw5Var3 = this.r;
                                this.a0 = ((((height3 - xw5Var3.b) - xw5Var3.d) - bm.M(66.0f)) - this.M.getHeight()) - this.U.getHeight();
                            }
                        }
                        int X1 = this.K.X1(this.Q);
                        this.K.W1(X1);
                        float V1 = this.K.V1(X1);
                        float f2 = this.Y;
                        this.b0 = f2;
                        float f3 = (int) V1;
                        int height4 = dr8Var.getHeight();
                        xw5 xw5Var4 = this.r;
                        int M = ((height4 - xw5Var4.b) - xw5Var4.d) - bm.M(78.0f);
                        TextView textView = this.h;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = dr8Var.getHeight();
                            xw5 xw5Var5 = this.r;
                            this.b0 = ((((height5 - xw5Var5.b) - xw5Var5.d) - bm.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.S != null) {
                            float height6 = this.b0 + f3 + viewGroup.getHeight();
                            int height7 = dr8Var.getHeight();
                            xw5 xw5Var6 = this.r;
                            if (height6 > (((height7 - xw5Var6.b) - xw5Var6.d) - bm.M(78.0f)) - textView.getHeight()) {
                                int height8 = dr8Var.getHeight();
                                xw5 xw5Var7 = this.r;
                                this.b0 = (((((height8 - xw5Var7.b) - xw5Var7.d) - bm.M(78.0f)) - textView.getHeight()) - i) - this.S.getHeight();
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
        rs1 rs1Var = this.f;
        float positionAnimated = rs1Var.getPositionAnimated();
        int i2 = 0;
        float X1 = bm.X1(positionAnimated, 0, -rs1Var.getWidth());
        float X12 = bm.X1(positionAnimated, rs1Var.getWidth(), 0);
        if (this.Z) {
            ViewGroup viewGroup = this.U;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.Y;
                this.a0 = f5;
                float height = f5 + this.M.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                dr8 dr8Var = this.c;
                int height2 = dr8Var.getHeight();
                xw5 xw5Var = this.r;
                if (height > ((height2 - xw5Var.b) - xw5Var.d) - bm.M(66.0f)) {
                    int height3 = dr8Var.getHeight();
                    xw5 xw5Var2 = this.r;
                    this.a0 = ((((height3 - xw5Var2.b) - xw5Var2.d) - bm.M(66.0f)) - this.M.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        fr8 fr8Var = this.L;
        float f6 = this.X;
        if (this.e0) {
            f = 1.0f;
        } else {
            f = this.E;
        }
        fr8Var.setTranslationX(bm.U1(f6, 0.0f, f) + X12);
        fr8 fr8Var2 = this.L;
        float f7 = this.Y;
        float f8 = this.a0;
        if (this.e0) {
            f2 = 1.0f;
        } else {
            f2 = this.E;
        }
        fr8Var2.setTranslationY(bm.U1(f7, f8, f2));
        ViewGroup viewGroup2 = this.U;
        dr8 dr8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.J;
            fr8 fr8Var3 = this.L;
            if (z) {
                viewGroup2.setTranslationX(((this.L.getPollButtonsLeft() + ((X12 + 0.0f) + fr8Var3.getLeft())) - bm.M(8.0f)) - this.U.getLeft());
            } else {
                float f9 = X12 + 0.0f;
                if (fr8Var3.d3()) {
                    i = bm.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.L.getLeft()) - this.U.getLeft());
            }
            this.V = dr8Var2.getMeasuredWidth() - (this.U.getX() - X12);
            this.U.setTranslationY(((this.L.getY() + this.L.getHeight()) - this.U.getTop()) - dr8Var2.getTop());
            this.U.setAlpha(this.E);
            float U1 = bm.U1(0.75f, 1.0f, this.E);
            this.U.setScaleX(U1);
            this.U.setScaleY(U1);
        }
        er8 er8Var = this.K;
        float f10 = this.X;
        if (this.e0) {
            f3 = 1.0f;
        } else {
            f3 = this.E;
        }
        er8Var.setTranslationX(bm.U1(f10, 0.0f, f3) + X1);
        er8 er8Var2 = this.K;
        float f11 = this.Y;
        float f12 = this.b0;
        if (this.e0) {
            f4 = 1.0f;
        } else {
            f4 = this.E;
        }
        er8Var2.setTranslationY(bm.U1(f11, f12, f4));
        if (this.S != null) {
            int X13 = this.K.X1(this.Q);
            this.K.W1(X13);
            float V1 = this.K.V1(X13);
            boolean z2 = this.J;
            ViewGroup viewGroup3 = this.S;
            er8 er8Var3 = this.K;
            if (z2) {
                viewGroup3.setTranslationX(((this.K.getPollButtonsLeft() + ((X1 + 0.0f) + er8Var3.getLeft())) - bm.M(8.0f)) - this.S.getLeft());
            } else {
                float f13 = X1 + 0.0f;
                if (er8Var3.d3()) {
                    i2 = bm.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.K.getLeft()) - this.S.getLeft());
            }
            this.T = dr8Var2.getMeasuredWidth() - (this.S.getX() - X12);
            this.S.setTranslationY(((this.K.getY() + ((int) V1)) - this.S.getTop()) - dr8Var2.getTop());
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
            this.R.setTranslationY(Math.max(0.0f, ((this.L.getY() - this.R.getHeight()) + bm.M(22.0f)) - dr8Var2.getTop()));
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
        dc7 dc7Var = this.n;
        dc7Var.setSelectedTab(positionAnimated);
        dc7Var.setAlpha(this.E);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        dr8 dr8Var = this.c;
        setContentView(dr8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        bm.m(attributes);
        window.setAttributes(attributes);
        dr8Var.setSystemUiVisibility(1284);
        bm.m3(dr8Var, !gyb.I.o());
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        super.show();
        m3a.d(new jy4(this, (byte) 29));
        this.P = true;
        a(true, null);
    }
}
