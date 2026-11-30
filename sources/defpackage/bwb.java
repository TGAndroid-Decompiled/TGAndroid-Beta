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
public final class bwb extends Dialog {
    public float E;
    public final k05 F;
    public final ll0 G;
    public y57 H;
    public boolean I;
    public zvb J;
    public kk8 K;
    public ec2 L;
    public float M;
    public float N;
    public boolean O;
    public int P;
    public q69 Q;
    public ViewGroup R;
    public float S;
    public ViewGroup T;
    public float U;
    public float V;
    public float W;
    public boolean X;
    public float Y;
    public float Z;
    public final kqb a;
    public boolean a0;
    public final yvb b;
    public boolean b0;
    public final yvb c;
    public boolean c0;
    public final yvb d;
    public vt1 d0;
    public final kr1 e;
    public ValueAnimator e0;
    public final TextView f;
    public ValueAnimator f0;
    public final x67 h;
    public lr5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public bwb(Activity activity, kqb kqbVar) {
        super(activity, 2131755352);
        this.n = lr5.e;
        this.M = 0.0f;
        this.N = 0.0f;
        this.S = -1.0f;
        this.U = -1.0f;
        this.b0 = false;
        this.a = kqbVar;
        yvb yvbVar = new yvb(this, activity, (byte) 0);
        this.b = yvbVar;
        yvbVar.setOnClickListener(new ava(this, (byte) 18));
        k05 k05Var = new k05();
        this.F = k05Var;
        ll0 ll0Var = new ll0(k05Var, k05Var, k05Var);
        this.G = ll0Var;
        ll0Var.h = new plc(yvbVar);
        ll0Var.i = yvbVar;
        yvb yvbVar2 = new yvb(this, activity, (byte) 1);
        this.c = yvbVar2;
        yvbVar2.setClipToPadding(false);
        yvbVar.addView(yvbVar2, que.e(-1, -1, 119));
        kr1 kr1Var = new kr1((byte) 9, activity, this);
        this.e = kr1Var;
        kr1Var.setAdapter(new bn0((byte) 8, activity, this));
        yvbVar2.addView(kr1Var, que.e(-1, -1, 119));
        yvb yvbVar3 = new yvb(this, activity, (byte) 2);
        this.d = yvbVar3;
        yvbVar2.addView(yvbVar3, que.e(-1, -1, 119));
        x67 x67Var = new x67(activity, kqbVar);
        this.h = x67Var;
        x67Var.a(0, sc6.M0(2131743714, null));
        x67Var.a(1, sc6.M0(2131743715, null));
        yvbVar2.addView(x67Var, que.e(-1, 66, 80));
        x67Var.setOnTabClick(new ak9(kr1Var, (byte) 21));
        jl0 c = ll0Var.c(x67Var, null, false);
        c.q(awd.k(kqbVar));
        c.S.e = true;
        c.r(gl.M(8.0f));
        c.s(gl.M(16.0f));
        x67Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(x67Var.getColor());
        textView.setText(sc6.M0(2131743716, null));
        textView.setGravity(17);
        yvbVar2.addView(textView, que.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        gh9 gh9Var = new gh9(this, (byte) 17);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(yvbVar, gh9Var);
    }

    public final void a(boolean z, q58 q58Var) {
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
            public final bwb b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                bwb bwbVar = this.b;
                switch (b) {
                    case 0:
                        bwbVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        bwbVar.b.invalidate();
                        bwbVar.c.invalidate();
                        bwbVar.e();
                        return;
                    default:
                        bwbVar.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.e0.addListener(new qw(this, z, q58Var, (byte) 15));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.e0;
        t43 t43Var = t43.h;
        valueAnimator3.setInterpolator(t43Var);
        this.e0.setDuration(j);
        this.e0.start();
        float f4 = this.E;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final bwb b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                bwb bwbVar = this.b;
                switch (b) {
                    case 0:
                        bwbVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        bwbVar.b.invalidate();
                        bwbVar.c.invalidate();
                        bwbVar.e();
                        return;
                    default:
                        bwbVar.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.f0.addListener(new t3a((byte) 8, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(t43Var);
        this.f0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        ec2 ec2Var;
        q69 q69Var;
        if (z && (q69Var = this.Q) != null && q69Var.getReactionsWindow() != null && !this.Q.getReactionsWindow().r) {
            this.Q.b();
        } else if (this.b0) {
        } else {
            this.b0 = true;
            this.X = false;
            kr1 kr1Var = this.e;
            kr1Var.j();
            if (kr1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (ec2Var = this.L) != null) {
                    ec2Var.setVisibility(4);
                    this.L.invalidate();
                }
            } else {
                ec2 ec2Var2 = this.L;
                if (ec2Var2 != null) {
                    ec2Var2.setVisibility(0);
                    ec2 ec2Var3 = this.L;
                    ec2Var3.c6 = -1;
                    ec2Var3.invalidate();
                }
            }
            this.c0 = !z;
            d();
            a(false, new q58((byte) 22, this, z2));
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
            yvb yvbVar = this.b;
            if (yvbVar.getWidth() > 0) {
                ec2 ec2Var = this.L;
                if (ec2Var != null) {
                    int[] iArr = new int[2];
                    ec2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    lr5 lr5Var = this.n;
                    this.V = i2 - lr5Var.a;
                    float f = iArr[1] - lr5Var.b;
                    this.W = f;
                    if (!this.a0) {
                        this.a0 = true;
                        this.Y = f;
                        if (this.T != null) {
                            float height = f + this.L.getHeight() + this.T.getHeight();
                            int height2 = yvbVar.getHeight();
                            lr5 lr5Var2 = this.n;
                            if (height > ((height2 - lr5Var2.b) - lr5Var2.d) - gl.M(66.0f)) {
                                int height3 = yvbVar.getHeight();
                                lr5 lr5Var3 = this.n;
                                this.Y = ((((height3 - lr5Var3.b) - lr5Var3.d) - gl.M(66.0f)) - this.L.getHeight()) - this.T.getHeight();
                            }
                        }
                        int e2 = this.J.e2(this.P);
                        this.J.X1(e2);
                        float W1 = this.J.W1(e2);
                        float f2 = this.W;
                        this.Z = f2;
                        float f3 = (int) W1;
                        int height4 = yvbVar.getHeight();
                        lr5 lr5Var4 = this.n;
                        int M = ((height4 - lr5Var4.b) - lr5Var4.d) - gl.M(78.0f);
                        TextView textView = this.f;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = yvbVar.getHeight();
                            lr5 lr5Var5 = this.n;
                            this.Z = ((((height5 - lr5Var5.b) - lr5Var5.d) - gl.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.R != null) {
                            float height6 = this.Z + f3 + viewGroup.getHeight();
                            int height7 = yvbVar.getHeight();
                            lr5 lr5Var6 = this.n;
                            if (height6 > (((height7 - lr5Var6.b) - lr5Var6.d) - gl.M(78.0f)) - textView.getHeight()) {
                                int height8 = yvbVar.getHeight();
                                lr5 lr5Var7 = this.n;
                                this.Z = (((((height8 - lr5Var7.b) - lr5Var7.d) - gl.M(78.0f)) - textView.getHeight()) - i) - this.R.getHeight();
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
        kr1 kr1Var = this.e;
        float positionAnimated = kr1Var.getPositionAnimated();
        int i2 = 0;
        float V1 = gl.V1(positionAnimated, 0, -kr1Var.getWidth());
        float V12 = gl.V1(positionAnimated, kr1Var.getWidth(), 0);
        if (this.X) {
            ViewGroup viewGroup = this.T;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.W;
                this.Y = f5;
                float height = f5 + this.L.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                yvb yvbVar = this.b;
                int height2 = yvbVar.getHeight();
                lr5 lr5Var = this.n;
                if (height > ((height2 - lr5Var.b) - lr5Var.d) - gl.M(66.0f)) {
                    int height3 = yvbVar.getHeight();
                    lr5 lr5Var2 = this.n;
                    this.Y = ((((height3 - lr5Var2.b) - lr5Var2.d) - gl.M(66.0f)) - this.L.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        kk8 kk8Var = this.K;
        float f6 = this.V;
        if (this.c0) {
            f = 1.0f;
        } else {
            f = this.y;
        }
        kk8Var.setTranslationX(gl.S1(f6, 0.0f, f) + V12);
        kk8 kk8Var2 = this.K;
        float f7 = this.W;
        float f8 = this.Y;
        if (this.c0) {
            f2 = 1.0f;
        } else {
            f2 = this.y;
        }
        kk8Var2.setTranslationY(gl.S1(f7, f8, f2));
        ViewGroup viewGroup2 = this.T;
        yvb yvbVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.I;
            kk8 kk8Var3 = this.K;
            if (z) {
                viewGroup2.setTranslationX(((this.K.getPollButtonsLeft() + ((V12 + 0.0f) + kk8Var3.getLeft())) - gl.M(8.0f)) - this.T.getLeft());
            } else {
                float f9 = V12 + 0.0f;
                if (kk8Var3.b3()) {
                    i = gl.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.K.getLeft()) - this.T.getLeft());
            }
            this.U = yvbVar2.getMeasuredWidth() - (this.T.getX() - V12);
            this.T.setTranslationY(((this.K.getY() + this.K.getHeight()) - this.T.getTop()) - yvbVar2.getTop());
            this.T.setAlpha(this.y);
            float S1 = gl.S1(0.75f, 1.0f, this.y);
            this.T.setScaleX(S1);
            this.T.setScaleY(S1);
        }
        zvb zvbVar = this.J;
        float f10 = this.V;
        if (this.c0) {
            f3 = 1.0f;
        } else {
            f3 = this.y;
        }
        zvbVar.setTranslationX(gl.S1(f10, 0.0f, f3) + V1);
        zvb zvbVar2 = this.J;
        float f11 = this.W;
        float f12 = this.Z;
        if (this.c0) {
            f4 = 1.0f;
        } else {
            f4 = this.y;
        }
        zvbVar2.setTranslationY(gl.S1(f11, f12, f4));
        if (this.R != null) {
            int e2 = this.J.e2(this.P);
            this.J.X1(e2);
            float W1 = this.J.W1(e2);
            boolean z2 = this.I;
            ViewGroup viewGroup3 = this.R;
            zvb zvbVar3 = this.J;
            if (z2) {
                viewGroup3.setTranslationX(((this.J.getPollButtonsLeft() + ((V1 + 0.0f) + zvbVar3.getLeft())) - gl.M(8.0f)) - this.R.getLeft());
            } else {
                float f13 = V1 + 0.0f;
                if (zvbVar3.b3()) {
                    i2 = gl.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.J.getLeft()) - this.R.getLeft());
            }
            this.S = yvbVar2.getMeasuredWidth() - (this.R.getX() - V12);
            this.R.setTranslationY(((this.J.getY() + ((int) W1)) - this.R.getTop()) - yvbVar2.getTop());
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
            this.Q.setTranslationY(Math.max(0.0f, ((this.K.getY() - this.Q.getHeight()) + gl.M(22.0f)) - yvbVar2.getTop()));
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
        x67 x67Var = this.h;
        x67Var.setSelectedTab(positionAnimated);
        x67Var.setAlpha(this.y);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        yvb yvbVar = this.b;
        setContentView(yvbVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        gl.m(attributes);
        window.setAttributes(attributes);
        yvbVar.setSystemUiVisibility(1284);
        gl.k3(yvbVar, !pqb.I.o());
    }

    @Override
    public final void show() {
        if (!gl.L1(getContext())) {
            return;
        }
        super.show();
        ww9.d(new bbb(this, (byte) 7));
        this.O = true;
        a(true, null);
    }
}
