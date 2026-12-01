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
public final class oyb extends Dialog {
    public float E;
    public final d25 F;
    public final wl0 G;
    public a87 H;
    public boolean I;
    public myb J;
    public ym8 K;
    public yc2 L;
    public float M;
    public float N;
    public boolean O;
    public int P;
    public y89 Q;
    public ViewGroup R;
    public float S;
    public ViewGroup T;
    public float U;
    public float V;
    public float W;
    public boolean X;
    public float Y;
    public float Z;
    public final ysb a;
    public boolean a0;
    public final lyb b;
    public boolean b0;
    public final lyb c;
    public boolean c0;
    public final lyb d;
    public hu1 d0;
    public final vr1 e;
    public ValueAnimator e0;
    public final TextView f;
    public ValueAnimator f0;
    public final a97 h;
    public lt5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public oyb(Activity activity, ysb ysbVar) {
        super(activity, 2131755352);
        this.n = lt5.e;
        this.M = 0.0f;
        this.N = 0.0f;
        this.S = -1.0f;
        this.U = -1.0f;
        this.b0 = false;
        this.a = ysbVar;
        lyb lybVar = new lyb(this, activity, (byte) 0);
        this.b = lybVar;
        lybVar.setOnClickListener(new mxa(this, (byte) 18));
        d25 d25Var = new d25();
        this.F = d25Var;
        wl0 wl0Var = new wl0(d25Var, d25Var, d25Var);
        this.G = wl0Var;
        wl0Var.h = new aoc(lybVar);
        wl0Var.i = lybVar;
        lyb lybVar2 = new lyb(this, activity, (byte) 1);
        this.c = lybVar2;
        lybVar2.setClipToPadding(false);
        lybVar.addView(lybVar2, uxe.e(-1, -1, 119));
        vr1 vr1Var = new vr1((byte) 9, activity, this);
        this.e = vr1Var;
        vr1Var.setAdapter(new mn0((byte) 8, activity, this));
        lybVar2.addView(vr1Var, uxe.e(-1, -1, 119));
        lyb lybVar3 = new lyb(this, activity, (byte) 2);
        this.d = lybVar3;
        lybVar2.addView(lybVar3, uxe.e(-1, -1, 119));
        a97 a97Var = new a97(activity, ysbVar);
        this.h = a97Var;
        a97Var.a(0, ve6.M0(2131743714, null));
        a97Var.a(1, ve6.M0(2131743715, null));
        lybVar2.addView(a97Var, uxe.e(-1, 66, 80));
        a97Var.setOnTabClick(new km9(vr1Var, (byte) 21));
        ul0 c = wl0Var.c(a97Var, null, false);
        c.q(hzd.k(ysbVar));
        c.S.e = true;
        c.r(gl.M(8.0f));
        c.s(gl.M(16.0f));
        a97Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(a97Var.getColor());
        textView.setText(ve6.M0(2131743716, null));
        textView.setGravity(17);
        lybVar2.addView(textView, uxe.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        ic9 ic9Var = new ic9(this, (byte) 19);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(lybVar, ic9Var);
    }

    public final void a(boolean z, a88 a88Var) {
        float f;
        long j;
        ValueAnimator valueAnimator = this.e0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        d();
        float f2 = this.y;
        float f3 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.e0 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final oyb b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                oyb oybVar = this.b;
                switch (b) {
                    case 0:
                        oybVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        oybVar.b.invalidate();
                        oybVar.c.invalidate();
                        oybVar.e();
                        return;
                    default:
                        oybVar.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.e0.addListener(new pw(this, z, a88Var, (byte) 15));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.e0;
        q53 q53Var = q53.h;
        valueAnimator3.setInterpolator(q53Var);
        this.e0.setDuration(j);
        this.e0.start();
        float f4 = this.E;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final oyb b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                oyb oybVar = this.b;
                switch (b) {
                    case 0:
                        oybVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        oybVar.b.invalidate();
                        oybVar.c.invalidate();
                        oybVar.e();
                        return;
                    default:
                        oybVar.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.f0.addListener(new c6a((byte) 8, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(q53Var);
        this.f0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        yc2 yc2Var;
        y89 y89Var;
        if (z && (y89Var = this.Q) != null && y89Var.getReactionsWindow() != null && !this.Q.getReactionsWindow().r) {
            this.Q.b();
        } else if (this.b0) {
        } else {
            this.b0 = true;
            this.X = false;
            vr1 vr1Var = this.e;
            vr1Var.h();
            if (vr1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (yc2Var = this.L) != null) {
                    yc2Var.setVisibility(4);
                    this.L.invalidate();
                }
            } else {
                yc2 yc2Var2 = this.L;
                if (yc2Var2 != null) {
                    yc2Var2.setVisibility(0);
                    yc2 yc2Var3 = this.L;
                    yc2Var3.c6 = -1;
                    yc2Var3.invalidate();
                }
            }
            this.c0 = !z;
            d();
            a(false, new a88((byte) 22, this, z2));
            this.b.invalidate();
        }
    }

    public final void c() {
        super.dismiss();
    }

    public final void d() {
        int i;
        ViewGroup viewGroup;
        if (!this.X) {
            lyb lybVar = this.b;
            if (lybVar.getWidth() > 0) {
                yc2 yc2Var = this.L;
                if (yc2Var != null) {
                    int[] iArr = new int[2];
                    yc2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    lt5 lt5Var = this.n;
                    this.V = i2 - lt5Var.a;
                    float f = iArr[1] - lt5Var.b;
                    this.W = f;
                    if (!this.a0) {
                        this.a0 = true;
                        this.Y = f;
                        if (this.T != null) {
                            float height = f + this.L.getHeight() + this.T.getHeight();
                            int height2 = lybVar.getHeight();
                            lt5 lt5Var2 = this.n;
                            if (height > ((height2 - lt5Var2.b) - lt5Var2.d) - gl.M(66.0f)) {
                                int height3 = lybVar.getHeight();
                                lt5 lt5Var3 = this.n;
                                this.Y = ((((height3 - lt5Var3.b) - lt5Var3.d) - gl.M(66.0f)) - this.L.getHeight()) - this.T.getHeight();
                            }
                        }
                        int e2 = this.J.e2(this.P);
                        this.J.X1(e2);
                        float W1 = this.J.W1(e2);
                        float f2 = this.W;
                        this.Z = f2;
                        float f3 = (int) W1;
                        int height4 = lybVar.getHeight();
                        lt5 lt5Var4 = this.n;
                        int M = ((height4 - lt5Var4.b) - lt5Var4.d) - gl.M(78.0f);
                        TextView textView = this.f;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = lybVar.getHeight();
                            lt5 lt5Var5 = this.n;
                            this.Z = ((((height5 - lt5Var5.b) - lt5Var5.d) - gl.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.R != null) {
                            float height6 = this.Z + f3 + viewGroup.getHeight();
                            int height7 = lybVar.getHeight();
                            lt5 lt5Var6 = this.n;
                            if (height6 > (((height7 - lt5Var6.b) - lt5Var6.d) - gl.M(78.0f)) - textView.getHeight()) {
                                int height8 = lybVar.getHeight();
                                lt5 lt5Var7 = this.n;
                                this.Z = (((((height8 - lt5Var7.b) - lt5Var7.d) - gl.M(78.0f)) - textView.getHeight()) - i) - this.R.getHeight();
                            }
                        }
                    }
                    e();
                } else {
                    this.W = 0.0f;
                    this.V = 0.0f;
                }
                this.X = true;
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
        vr1 vr1Var = this.e;
        float positionAnimated = vr1Var.getPositionAnimated();
        int i2 = 0;
        float V1 = gl.V1(positionAnimated, 0, -vr1Var.getWidth());
        float V12 = gl.V1(positionAnimated, vr1Var.getWidth(), 0);
        if (this.X) {
            ViewGroup viewGroup = this.T;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.W;
                this.Y = f5;
                float height = f5 + this.L.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                lyb lybVar = this.b;
                int height2 = lybVar.getHeight();
                lt5 lt5Var = this.n;
                if (height > ((height2 - lt5Var.b) - lt5Var.d) - gl.M(66.0f)) {
                    int height3 = lybVar.getHeight();
                    lt5 lt5Var2 = this.n;
                    this.Y = ((((height3 - lt5Var2.b) - lt5Var2.d) - gl.M(66.0f)) - this.L.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        ym8 ym8Var = this.K;
        float f6 = this.V;
        if (this.c0) {
            f = 1.0f;
        } else {
            f = this.y;
        }
        ym8Var.setTranslationX(gl.S1(f6, 0.0f, f) + V12);
        ym8 ym8Var2 = this.K;
        float f7 = this.W;
        float f8 = this.Y;
        if (this.c0) {
            f2 = 1.0f;
        } else {
            f2 = this.y;
        }
        ym8Var2.setTranslationY(gl.S1(f7, f8, f2));
        ViewGroup viewGroup2 = this.T;
        lyb lybVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.I;
            ym8 ym8Var3 = this.K;
            if (z) {
                viewGroup2.setTranslationX(((this.K.getPollButtonsLeft() + ((V12 + 0.0f) + ym8Var3.getLeft())) - gl.M(8.0f)) - this.T.getLeft());
            } else {
                float f9 = V12 + 0.0f;
                if (ym8Var3.b3()) {
                    i = gl.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.K.getLeft()) - this.T.getLeft());
            }
            this.U = lybVar2.getMeasuredWidth() - (this.T.getX() - V12);
            this.T.setTranslationY(((this.K.getY() + this.K.getHeight()) - this.T.getTop()) - lybVar2.getTop());
            this.T.setAlpha(this.y);
            float S1 = gl.S1(0.75f, 1.0f, this.y);
            this.T.setScaleX(S1);
            this.T.setScaleY(S1);
        }
        myb mybVar = this.J;
        float f10 = this.V;
        if (this.c0) {
            f3 = 1.0f;
        } else {
            f3 = this.y;
        }
        mybVar.setTranslationX(gl.S1(f10, 0.0f, f3) + V1);
        myb mybVar2 = this.J;
        float f11 = this.W;
        float f12 = this.Z;
        if (this.c0) {
            f4 = 1.0f;
        } else {
            f4 = this.y;
        }
        mybVar2.setTranslationY(gl.S1(f11, f12, f4));
        if (this.R != null) {
            int e2 = this.J.e2(this.P);
            this.J.X1(e2);
            float W1 = this.J.W1(e2);
            boolean z2 = this.I;
            ViewGroup viewGroup3 = this.R;
            myb mybVar3 = this.J;
            if (z2) {
                viewGroup3.setTranslationX(((this.J.getPollButtonsLeft() + ((V1 + 0.0f) + mybVar3.getLeft())) - gl.M(8.0f)) - this.R.getLeft());
            } else {
                float f13 = V1 + 0.0f;
                if (mybVar3.b3()) {
                    i2 = gl.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.J.getLeft()) - this.R.getLeft());
            }
            this.S = lybVar2.getMeasuredWidth() - (this.R.getX() - V12);
            this.R.setTranslationY(((this.J.getY() + ((int) W1)) - this.R.getTop()) - lybVar2.getTop());
            this.R.setAlpha(this.y);
            float S12 = gl.S1(0.75f, 1.0f, this.y);
            this.R.setScaleX(S12);
            this.R.setScaleY(S12);
        }
        if (this.c0) {
            this.K.setAlpha(this.y);
            this.J.setAlpha(this.y);
        }
        if (this.Q != null) {
            float max = V12 + Math.max(0.0f, ((this.K.getBoundsLeft() + this.K.getBoundsRight()) / 2.0f) - (this.Q.getWidth() * 0.8f));
            this.Q.setTranslationX(max);
            this.Q.setTranslationY(Math.max(0.0f, ((this.K.getY() - this.Q.getHeight()) + gl.M(22.0f)) - lybVar2.getTop()));
            this.Q.setAlpha(this.y);
            View windowView = this.Q.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.y);
            }
        }
        TextView textView = this.f;
        textView.setTranslationX(V1);
        textView.setAlpha(this.y);
        a97 a97Var = this.h;
        a97Var.setSelectedTab(positionAnimated);
        a97Var.setAlpha(this.y);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        lyb lybVar = this.b;
        setContentView(lybVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        gl.m(attributes);
        window.setAttributes(attributes);
        lybVar.setSystemUiVisibility(1284);
        gl.k3(lybVar, !ctb.I.o());
    }

    @Override
    public final void show() {
        if (!gl.L1(getContext())) {
            return;
        }
        super.show();
        fz9.d(new g9b(this, (byte) 8));
        this.O = true;
        a(true, null);
    }
}
