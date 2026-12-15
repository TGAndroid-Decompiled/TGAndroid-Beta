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
public final class ar8 extends Dialog {
    public float E;
    public float F;
    public final f55 G;
    public final tm0 H;
    public xa7 I;
    public boolean J;
    public yq8 K;
    public zq8 L;
    public yd2 M;
    public float N;
    public float O;
    public boolean P;
    public byte[] Q;
    public gd9 R;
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
    public final rxb b;
    public float b0;
    public final xq8 c;
    public boolean c0;
    public final xq8 d;
    public boolean d0;
    public final xq8 e;
    public boolean e0;
    public final rs1 f;
    public zu1 f0;
    public ValueAnimator g0;
    public final TextView h;
    public ValueAnimator h0;
    public final wb7 n;
    public sw5 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public ar8(Activity activity, rxb rxbVar) {
        super(activity, 2131755352);
        this.r = sw5.e;
        this.N = 0.0f;
        this.O = 0.0f;
        this.T = -1.0f;
        this.V = -1.0f;
        this.d0 = false;
        this.a = activity;
        this.b = rxbVar;
        xq8 xq8Var = new xq8(this, activity, (byte) 0);
        this.c = xq8Var;
        xq8Var.setOnClickListener(new zb7(this, (byte) 25));
        f55 f55Var = new f55();
        this.G = f55Var;
        tm0 tm0Var = new tm0(f55Var, f55Var, f55Var);
        this.H = tm0Var;
        tm0Var.h = new ysc(xq8Var);
        tm0Var.i = xq8Var;
        xq8 xq8Var2 = new xq8(this, activity, (byte) 1);
        this.d = xq8Var2;
        xq8Var2.setClipToPadding(false);
        xq8Var.addView(xq8Var2, x2f.e(-1, -1, 119));
        rs1 rs1Var = new rs1((byte) 6, activity, this);
        this.f = rs1Var;
        rs1Var.setAdapter(new ko0((byte) 4, activity, this));
        xq8Var2.addView(rs1Var, x2f.e(-1, -1, 119));
        xq8 xq8Var3 = new xq8(this, activity, (byte) 2);
        this.e = xq8Var3;
        xq8Var2.addView(xq8Var3, x2f.e(-1, -1, 119));
        wb7 wb7Var = new wb7(activity, rxbVar);
        this.n = wb7Var;
        wb7Var.a(0, fi6.M0(2131746810, null));
        wb7Var.a(1, fi6.M0(2131746809, null));
        xq8Var2.addView(wb7Var, x2f.e(-1, 66, 80));
        wb7Var.setOnTabClick(new lc7(rs1Var, (byte) 16));
        rm0 c = tm0Var.c(wb7Var, null, false);
        c.q(g4e.k(rxbVar));
        c.T.e = true;
        c.r(bm.M(8.0f));
        c.s(bm.M(16.0f));
        wb7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(wb7Var.getColor());
        textView.setText(fi6.M0(2131746811, null));
        textView.setGravity(17);
        xq8Var2.addView(textView, x2f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        pd3 pd3Var = new pd3(this, (byte) 29);
        WeakHashMap weakHashMap = jrc.a;
        brc.i(xq8Var, pd3Var);
    }

    public final void a(boolean z, sq8 sq8Var) {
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
            public final ar8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                ar8 ar8Var = this.b;
                switch (b) {
                    case 0:
                        ar8Var.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ar8Var.c.invalidate();
                        ar8Var.d.invalidate();
                        yq8 yq8Var = ar8Var.K;
                        if (yq8Var != null) {
                            yq8Var.invalidate();
                        }
                        ar8Var.e();
                        return;
                    default:
                        ar8Var.F = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.g0.addListener(new nx(this, z, sq8Var, (byte) 7));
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
            public final ar8 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                ar8 ar8Var = this.b;
                switch (b) {
                    case 0:
                        ar8Var.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        ar8Var.c.invalidate();
                        ar8Var.d.invalidate();
                        yq8 yq8Var = ar8Var.K;
                        if (yq8Var != null) {
                            yq8Var.invalidate();
                        }
                        ar8Var.e();
                        return;
                    default:
                        ar8Var.F = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.h0.addListener(new dj4((byte) 23, this, z));
        this.h0.setDuration(((float) j) * 1.5f);
        this.h0.setInterpolator(f73Var);
        this.h0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        yd2 yd2Var;
        gd9 gd9Var;
        if (z && (gd9Var = this.R) != null && gd9Var.getReactionsWindow() != null && !this.R.getReactionsWindow().r) {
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
            a(false, new sq8(this, z2));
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
            xq8 xq8Var = this.c;
            if (xq8Var.getWidth() > 0) {
                yd2 yd2Var = this.M;
                if (yd2Var != null) {
                    int[] iArr = new int[2];
                    yd2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    sw5 sw5Var = this.r;
                    this.X = i2 - sw5Var.a;
                    float f = iArr[1] - sw5Var.b;
                    this.Y = f;
                    if (!this.c0) {
                        this.c0 = true;
                        this.a0 = f;
                        if (this.U != null) {
                            float height = f + this.M.getHeight() + this.U.getHeight();
                            int height2 = xq8Var.getHeight();
                            sw5 sw5Var2 = this.r;
                            if (height > ((height2 - sw5Var2.b) - sw5Var2.d) - bm.M(66.0f)) {
                                int height3 = xq8Var.getHeight();
                                sw5 sw5Var3 = this.r;
                                this.a0 = ((((height3 - sw5Var3.b) - sw5Var3.d) - bm.M(66.0f)) - this.M.getHeight()) - this.U.getHeight();
                            }
                        }
                        int X1 = this.K.X1(this.Q);
                        this.K.W1(X1);
                        float V1 = this.K.V1(X1);
                        float f2 = this.Y;
                        this.b0 = f2;
                        float f3 = (int) V1;
                        int height4 = xq8Var.getHeight();
                        sw5 sw5Var4 = this.r;
                        int M = ((height4 - sw5Var4.b) - sw5Var4.d) - bm.M(78.0f);
                        TextView textView = this.h;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = xq8Var.getHeight();
                            sw5 sw5Var5 = this.r;
                            this.b0 = ((((height5 - sw5Var5.b) - sw5Var5.d) - bm.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.S != null) {
                            float height6 = this.b0 + f3 + viewGroup.getHeight();
                            int height7 = xq8Var.getHeight();
                            sw5 sw5Var6 = this.r;
                            if (height6 > (((height7 - sw5Var6.b) - sw5Var6.d) - bm.M(78.0f)) - textView.getHeight()) {
                                int height8 = xq8Var.getHeight();
                                sw5 sw5Var7 = this.r;
                                this.b0 = (((((height8 - sw5Var7.b) - sw5Var7.d) - bm.M(78.0f)) - textView.getHeight()) - i) - this.S.getHeight();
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
                xq8 xq8Var = this.c;
                int height2 = xq8Var.getHeight();
                sw5 sw5Var = this.r;
                if (height > ((height2 - sw5Var.b) - sw5Var.d) - bm.M(66.0f)) {
                    int height3 = xq8Var.getHeight();
                    sw5 sw5Var2 = this.r;
                    this.a0 = ((((height3 - sw5Var2.b) - sw5Var2.d) - bm.M(66.0f)) - this.M.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        zq8 zq8Var = this.L;
        float f6 = this.X;
        if (this.e0) {
            f = 1.0f;
        } else {
            f = this.E;
        }
        zq8Var.setTranslationX(bm.U1(f6, 0.0f, f) + X12);
        zq8 zq8Var2 = this.L;
        float f7 = this.Y;
        float f8 = this.a0;
        if (this.e0) {
            f2 = 1.0f;
        } else {
            f2 = this.E;
        }
        zq8Var2.setTranslationY(bm.U1(f7, f8, f2));
        ViewGroup viewGroup2 = this.U;
        xq8 xq8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.J;
            zq8 zq8Var3 = this.L;
            if (z) {
                viewGroup2.setTranslationX(((this.L.getPollButtonsLeft() + ((X12 + 0.0f) + zq8Var3.getLeft())) - bm.M(8.0f)) - this.U.getLeft());
            } else {
                float f9 = X12 + 0.0f;
                if (zq8Var3.c3()) {
                    i = bm.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.L.getLeft()) - this.U.getLeft());
            }
            this.V = xq8Var2.getMeasuredWidth() - (this.U.getX() - X12);
            this.U.setTranslationY(((this.L.getY() + this.L.getHeight()) - this.U.getTop()) - xq8Var2.getTop());
            this.U.setAlpha(this.E);
            float U1 = bm.U1(0.75f, 1.0f, this.E);
            this.U.setScaleX(U1);
            this.U.setScaleY(U1);
        }
        yq8 yq8Var = this.K;
        float f10 = this.X;
        if (this.e0) {
            f3 = 1.0f;
        } else {
            f3 = this.E;
        }
        yq8Var.setTranslationX(bm.U1(f10, 0.0f, f3) + X1);
        yq8 yq8Var2 = this.K;
        float f11 = this.Y;
        float f12 = this.b0;
        if (this.e0) {
            f4 = 1.0f;
        } else {
            f4 = this.E;
        }
        yq8Var2.setTranslationY(bm.U1(f11, f12, f4));
        if (this.S != null) {
            int X13 = this.K.X1(this.Q);
            this.K.W1(X13);
            float V1 = this.K.V1(X13);
            boolean z2 = this.J;
            ViewGroup viewGroup3 = this.S;
            yq8 yq8Var3 = this.K;
            if (z2) {
                viewGroup3.setTranslationX(((this.K.getPollButtonsLeft() + ((X1 + 0.0f) + yq8Var3.getLeft())) - bm.M(8.0f)) - this.S.getLeft());
            } else {
                float f13 = X1 + 0.0f;
                if (yq8Var3.c3()) {
                    i2 = bm.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.K.getLeft()) - this.S.getLeft());
            }
            this.T = xq8Var2.getMeasuredWidth() - (this.S.getX() - X12);
            this.S.setTranslationY(((this.K.getY() + ((int) V1)) - this.S.getTop()) - xq8Var2.getTop());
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
            this.R.setTranslationY(Math.max(0.0f, ((this.L.getY() - this.R.getHeight()) + bm.M(22.0f)) - xq8Var2.getTop()));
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
        wb7 wb7Var = this.n;
        wb7Var.setSelectedTab(positionAnimated);
        wb7Var.setAlpha(this.E);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        xq8 xq8Var = this.c;
        setContentView(xq8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        bm.m(attributes);
        window.setAttributes(attributes);
        xq8Var.setSystemUiVisibility(1284);
        bm.m3(xq8Var, !vxb.I.o());
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        super.show();
        g3a.d(new ey4(this, (byte) 29));
        this.P = true;
        a(true, null);
    }
}
