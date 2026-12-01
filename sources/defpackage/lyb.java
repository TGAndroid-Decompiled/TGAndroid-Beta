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
public final class lyb extends Dialog {
    public float E;
    public final c25 F;
    public final wl0 G;
    public z77 H;
    public boolean I;
    public jyb J;
    public vm8 K;
    public yc2 L;
    public float M;
    public float N;
    public boolean O;
    public int P;
    public w89 Q;
    public ViewGroup R;
    public float S;
    public ViewGroup T;
    public float U;
    public float V;
    public float W;
    public boolean X;
    public float Y;
    public float Z;
    public final vsb a;
    public boolean a0;
    public final iyb b;
    public boolean b0;
    public final iyb c;
    public boolean c0;
    public final iyb d;
    public hu1 d0;
    public final vr1 e;
    public ValueAnimator e0;
    public final TextView f;
    public ValueAnimator f0;
    public final z87 h;
    public kt5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public lyb(Activity activity, vsb vsbVar) {
        super(activity, 2131755352);
        this.n = kt5.e;
        this.M = 0.0f;
        this.N = 0.0f;
        this.S = -1.0f;
        this.U = -1.0f;
        this.b0 = false;
        this.a = vsbVar;
        iyb iybVar = new iyb(this, activity, (byte) 0);
        this.b = iybVar;
        iybVar.setOnClickListener(new jxa(this, (byte) 18));
        c25 c25Var = new c25();
        this.F = c25Var;
        wl0 wl0Var = new wl0(c25Var, c25Var, c25Var);
        this.G = wl0Var;
        wl0Var.h = new xnc(iybVar);
        wl0Var.i = iybVar;
        iyb iybVar2 = new iyb(this, activity, (byte) 1);
        this.c = iybVar2;
        iybVar2.setClipToPadding(false);
        iybVar.addView(iybVar2, rxe.e(-1, -1, 119));
        vr1 vr1Var = new vr1((byte) 9, activity, this);
        this.e = vr1Var;
        vr1Var.setAdapter(new mn0((byte) 8, activity, this));
        iybVar2.addView(vr1Var, rxe.e(-1, -1, 119));
        iyb iybVar3 = new iyb(this, activity, (byte) 2);
        this.d = iybVar3;
        iybVar2.addView(iybVar3, rxe.e(-1, -1, 119));
        z87 z87Var = new z87(activity, vsbVar);
        this.h = z87Var;
        z87Var.a(0, ue6.M0(2131743714, null));
        z87Var.a(1, ue6.M0(2131743715, null));
        iybVar2.addView(z87Var, rxe.e(-1, 66, 80));
        z87Var.setOnTabClick(new hm9(vr1Var, (byte) 21));
        ul0 c = wl0Var.c(z87Var, null, false);
        c.q(ezd.k(vsbVar));
        c.S.e = true;
        c.r(gl.M(8.0f));
        c.s(gl.M(16.0f));
        z87Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(z87Var.getColor());
        textView.setText(ue6.M0(2131743716, null));
        textView.setGravity(17);
        iybVar2.addView(textView, rxe.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        fc9 fc9Var = new fc9(this, (byte) 19);
        WeakHashMap weakHashMap = imc.a;
        amc.i(iybVar, fc9Var);
    }

    public final void a(boolean z, x78 x78Var) {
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
            public final lyb b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                lyb lybVar = this.b;
                switch (b) {
                    case 0:
                        lybVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        lybVar.b.invalidate();
                        lybVar.c.invalidate();
                        lybVar.e();
                        return;
                    default:
                        lybVar.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.e0.addListener(new pw(this, z, x78Var, (byte) 15));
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
            public final lyb b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                lyb lybVar = this.b;
                switch (b) {
                    case 0:
                        lybVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        lybVar.b.invalidate();
                        lybVar.c.invalidate();
                        lybVar.e();
                        return;
                    default:
                        lybVar.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.f0.addListener(new z5a((byte) 8, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(q53Var);
        this.f0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        yc2 yc2Var;
        w89 w89Var;
        if (z && (w89Var = this.Q) != null && w89Var.getReactionsWindow() != null && !this.Q.getReactionsWindow().r) {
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
            a(false, new x78((byte) 22, this, z2));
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
            iyb iybVar = this.b;
            if (iybVar.getWidth() > 0) {
                yc2 yc2Var = this.L;
                if (yc2Var != null) {
                    int[] iArr = new int[2];
                    yc2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    kt5 kt5Var = this.n;
                    this.V = i2 - kt5Var.a;
                    float f = iArr[1] - kt5Var.b;
                    this.W = f;
                    if (!this.a0) {
                        this.a0 = true;
                        this.Y = f;
                        if (this.T != null) {
                            float height = f + this.L.getHeight() + this.T.getHeight();
                            int height2 = iybVar.getHeight();
                            kt5 kt5Var2 = this.n;
                            if (height > ((height2 - kt5Var2.b) - kt5Var2.d) - gl.M(66.0f)) {
                                int height3 = iybVar.getHeight();
                                kt5 kt5Var3 = this.n;
                                this.Y = ((((height3 - kt5Var3.b) - kt5Var3.d) - gl.M(66.0f)) - this.L.getHeight()) - this.T.getHeight();
                            }
                        }
                        int e2 = this.J.e2(this.P);
                        this.J.X1(e2);
                        float W1 = this.J.W1(e2);
                        float f2 = this.W;
                        this.Z = f2;
                        float f3 = (int) W1;
                        int height4 = iybVar.getHeight();
                        kt5 kt5Var4 = this.n;
                        int M = ((height4 - kt5Var4.b) - kt5Var4.d) - gl.M(78.0f);
                        TextView textView = this.f;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = iybVar.getHeight();
                            kt5 kt5Var5 = this.n;
                            this.Z = ((((height5 - kt5Var5.b) - kt5Var5.d) - gl.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.R != null) {
                            float height6 = this.Z + f3 + viewGroup.getHeight();
                            int height7 = iybVar.getHeight();
                            kt5 kt5Var6 = this.n;
                            if (height6 > (((height7 - kt5Var6.b) - kt5Var6.d) - gl.M(78.0f)) - textView.getHeight()) {
                                int height8 = iybVar.getHeight();
                                kt5 kt5Var7 = this.n;
                                this.Z = (((((height8 - kt5Var7.b) - kt5Var7.d) - gl.M(78.0f)) - textView.getHeight()) - i) - this.R.getHeight();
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
                iyb iybVar = this.b;
                int height2 = iybVar.getHeight();
                kt5 kt5Var = this.n;
                if (height > ((height2 - kt5Var.b) - kt5Var.d) - gl.M(66.0f)) {
                    int height3 = iybVar.getHeight();
                    kt5 kt5Var2 = this.n;
                    this.Y = ((((height3 - kt5Var2.b) - kt5Var2.d) - gl.M(66.0f)) - this.L.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        vm8 vm8Var = this.K;
        float f6 = this.V;
        if (this.c0) {
            f = 1.0f;
        } else {
            f = this.y;
        }
        vm8Var.setTranslationX(gl.S1(f6, 0.0f, f) + V12);
        vm8 vm8Var2 = this.K;
        float f7 = this.W;
        float f8 = this.Y;
        if (this.c0) {
            f2 = 1.0f;
        } else {
            f2 = this.y;
        }
        vm8Var2.setTranslationY(gl.S1(f7, f8, f2));
        ViewGroup viewGroup2 = this.T;
        iyb iybVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.I;
            vm8 vm8Var3 = this.K;
            if (z) {
                viewGroup2.setTranslationX(((this.K.getPollButtonsLeft() + ((V12 + 0.0f) + vm8Var3.getLeft())) - gl.M(8.0f)) - this.T.getLeft());
            } else {
                float f9 = V12 + 0.0f;
                if (vm8Var3.b3()) {
                    i = gl.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.K.getLeft()) - this.T.getLeft());
            }
            this.U = iybVar2.getMeasuredWidth() - (this.T.getX() - V12);
            this.T.setTranslationY(((this.K.getY() + this.K.getHeight()) - this.T.getTop()) - iybVar2.getTop());
            this.T.setAlpha(this.y);
            float S1 = gl.S1(0.75f, 1.0f, this.y);
            this.T.setScaleX(S1);
            this.T.setScaleY(S1);
        }
        jyb jybVar = this.J;
        float f10 = this.V;
        if (this.c0) {
            f3 = 1.0f;
        } else {
            f3 = this.y;
        }
        jybVar.setTranslationX(gl.S1(f10, 0.0f, f3) + V1);
        jyb jybVar2 = this.J;
        float f11 = this.W;
        float f12 = this.Z;
        if (this.c0) {
            f4 = 1.0f;
        } else {
            f4 = this.y;
        }
        jybVar2.setTranslationY(gl.S1(f11, f12, f4));
        if (this.R != null) {
            int e2 = this.J.e2(this.P);
            this.J.X1(e2);
            float W1 = this.J.W1(e2);
            boolean z2 = this.I;
            ViewGroup viewGroup3 = this.R;
            jyb jybVar3 = this.J;
            if (z2) {
                viewGroup3.setTranslationX(((this.J.getPollButtonsLeft() + ((V1 + 0.0f) + jybVar3.getLeft())) - gl.M(8.0f)) - this.R.getLeft());
            } else {
                float f13 = V1 + 0.0f;
                if (jybVar3.b3()) {
                    i2 = gl.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.J.getLeft()) - this.R.getLeft());
            }
            this.S = iybVar2.getMeasuredWidth() - (this.R.getX() - V12);
            this.R.setTranslationY(((this.J.getY() + ((int) W1)) - this.R.getTop()) - iybVar2.getTop());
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
            this.Q.setTranslationY(Math.max(0.0f, ((this.K.getY() - this.Q.getHeight()) + gl.M(22.0f)) - iybVar2.getTop()));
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
        z87 z87Var = this.h;
        z87Var.setSelectedTab(positionAnimated);
        z87Var.setAlpha(this.y);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        iyb iybVar = this.b;
        setContentView(iybVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        gl.m(attributes);
        window.setAttributes(attributes);
        iybVar.setSystemUiVisibility(1284);
        gl.k3(iybVar, !zsb.I.o());
    }

    @Override
    public final void show() {
        if (!gl.L1(getContext())) {
            return;
        }
        super.show();
        cz9.d(new d9b(this, (byte) 8));
        this.O = true;
        a(true, null);
    }
}
