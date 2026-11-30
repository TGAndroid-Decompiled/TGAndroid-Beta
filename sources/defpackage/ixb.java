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
public final class ixb extends Dialog {
    public float E;
    public final f15 F;
    public final ll0 G;
    public a77 H;
    public boolean I;
    public gxb J;
    public tl8 K;
    public fc2 L;
    public float M;
    public float N;
    public boolean O;
    public int P;
    public w79 Q;
    public ViewGroup R;
    public float S;
    public ViewGroup T;
    public float U;
    public float V;
    public float W;
    public boolean X;
    public float Y;
    public float Z;
    public final trb a;
    public boolean a0;
    public final fxb b;
    public boolean b0;
    public final fxb c;
    public boolean c0;
    public final fxb d;
    public vt1 d0;
    public final kr1 e;
    public ValueAnimator e0;
    public final TextView f;
    public ValueAnimator f0;
    public final z77 h;
    public os5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public ixb(Activity activity, trb trbVar) {
        super(activity, 2131755352);
        this.n = os5.e;
        this.M = 0.0f;
        this.N = 0.0f;
        this.S = -1.0f;
        this.U = -1.0f;
        this.b0 = false;
        this.a = trbVar;
        fxb fxbVar = new fxb(this, activity, (byte) 0);
        this.b = fxbVar;
        fxbVar.setOnClickListener(new iwa(this, (byte) 18));
        f15 f15Var = new f15();
        this.F = f15Var;
        ll0 ll0Var = new ll0(f15Var, f15Var, f15Var);
        this.G = ll0Var;
        ll0Var.h = new xmc(fxbVar);
        ll0Var.i = fxbVar;
        fxb fxbVar2 = new fxb(this, activity, (byte) 1);
        this.c = fxbVar2;
        fxbVar2.setClipToPadding(false);
        fxbVar.addView(fxbVar2, rwe.e(-1, -1, 119));
        kr1 kr1Var = new kr1((byte) 9, activity, this);
        this.e = kr1Var;
        kr1Var.setAdapter(new bn0((byte) 8, activity, this));
        fxbVar2.addView(kr1Var, rwe.e(-1, -1, 119));
        fxb fxbVar3 = new fxb(this, activity, (byte) 2);
        this.d = fxbVar3;
        fxbVar2.addView(fxbVar3, rwe.e(-1, -1, 119));
        z77 z77Var = new z77(activity, trbVar);
        this.h = z77Var;
        z77Var.a(0, xd6.M0(2131743714, null));
        z77Var.a(1, xd6.M0(2131743715, null));
        fxbVar2.addView(z77Var, rwe.e(-1, 66, 80));
        z77Var.setOnTabClick(new hl9(kr1Var, (byte) 21));
        jl0 c = ll0Var.c(z77Var, null, false);
        c.q(cyd.k(trbVar));
        c.S.e = true;
        c.r(hl.M(8.0f));
        c.s(hl.M(16.0f));
        z77Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(z77Var.getColor());
        textView.setText(xd6.M0(2131743716, null));
        textView.setGravity(17);
        fxbVar2.addView(textView, rwe.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        es8 es8Var = new es8(this, (byte) 24);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(fxbVar, es8Var);
    }

    public final void a(boolean z, x68 x68Var) {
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
            public final ixb b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                ixb ixbVar = this.b;
                switch (b) {
                    case 0:
                        ixbVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ixbVar.b.invalidate();
                        ixbVar.c.invalidate();
                        ixbVar.e();
                        return;
                    default:
                        ixbVar.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.e0.addListener(new qw(this, z, x68Var, (byte) 15));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.e0;
        v43 v43Var = v43.h;
        valueAnimator3.setInterpolator(v43Var);
        this.e0.setDuration(j);
        this.e0.start();
        float f4 = this.E;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final ixb b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                ixb ixbVar = this.b;
                switch (b) {
                    case 0:
                        ixbVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        ixbVar.b.invalidate();
                        ixbVar.c.invalidate();
                        ixbVar.e();
                        return;
                    default:
                        ixbVar.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.f0.addListener(new a5a((byte) 8, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(v43Var);
        this.f0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        fc2 fc2Var;
        w79 w79Var;
        if (z && (w79Var = this.Q) != null && w79Var.getReactionsWindow() != null && !this.Q.getReactionsWindow().r) {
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
                if (z2 && (fc2Var = this.L) != null) {
                    fc2Var.setVisibility(4);
                    this.L.invalidate();
                }
            } else {
                fc2 fc2Var2 = this.L;
                if (fc2Var2 != null) {
                    fc2Var2.setVisibility(0);
                    fc2 fc2Var3 = this.L;
                    fc2Var3.c6 = -1;
                    fc2Var3.invalidate();
                }
            }
            this.c0 = !z;
            d();
            a(false, new x68((byte) 22, this, z2));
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
            fxb fxbVar = this.b;
            if (fxbVar.getWidth() > 0) {
                fc2 fc2Var = this.L;
                if (fc2Var != null) {
                    int[] iArr = new int[2];
                    fc2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    os5 os5Var = this.n;
                    this.V = i2 - os5Var.a;
                    float f = iArr[1] - os5Var.b;
                    this.W = f;
                    if (!this.a0) {
                        this.a0 = true;
                        this.Y = f;
                        if (this.T != null) {
                            float height = f + this.L.getHeight() + this.T.getHeight();
                            int height2 = fxbVar.getHeight();
                            os5 os5Var2 = this.n;
                            if (height > ((height2 - os5Var2.b) - os5Var2.d) - hl.M(66.0f)) {
                                int height3 = fxbVar.getHeight();
                                os5 os5Var3 = this.n;
                                this.Y = ((((height3 - os5Var3.b) - os5Var3.d) - hl.M(66.0f)) - this.L.getHeight()) - this.T.getHeight();
                            }
                        }
                        int e2 = this.J.e2(this.P);
                        this.J.X1(e2);
                        float W1 = this.J.W1(e2);
                        float f2 = this.W;
                        this.Z = f2;
                        float f3 = (int) W1;
                        int height4 = fxbVar.getHeight();
                        os5 os5Var4 = this.n;
                        int M = ((height4 - os5Var4.b) - os5Var4.d) - hl.M(78.0f);
                        TextView textView = this.f;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = fxbVar.getHeight();
                            os5 os5Var5 = this.n;
                            this.Z = ((((height5 - os5Var5.b) - os5Var5.d) - hl.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.R != null) {
                            float height6 = this.Z + f3 + viewGroup.getHeight();
                            int height7 = fxbVar.getHeight();
                            os5 os5Var6 = this.n;
                            if (height6 > (((height7 - os5Var6.b) - os5Var6.d) - hl.M(78.0f)) - textView.getHeight()) {
                                int height8 = fxbVar.getHeight();
                                os5 os5Var7 = this.n;
                                this.Z = (((((height8 - os5Var7.b) - os5Var7.d) - hl.M(78.0f)) - textView.getHeight()) - i) - this.R.getHeight();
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
        float V1 = hl.V1(positionAnimated, 0, -kr1Var.getWidth());
        float V12 = hl.V1(positionAnimated, kr1Var.getWidth(), 0);
        if (this.X) {
            ViewGroup viewGroup = this.T;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.W;
                this.Y = f5;
                float height = f5 + this.L.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                fxb fxbVar = this.b;
                int height2 = fxbVar.getHeight();
                os5 os5Var = this.n;
                if (height > ((height2 - os5Var.b) - os5Var.d) - hl.M(66.0f)) {
                    int height3 = fxbVar.getHeight();
                    os5 os5Var2 = this.n;
                    this.Y = ((((height3 - os5Var2.b) - os5Var2.d) - hl.M(66.0f)) - this.L.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        tl8 tl8Var = this.K;
        float f6 = this.V;
        if (this.c0) {
            f = 1.0f;
        } else {
            f = this.y;
        }
        tl8Var.setTranslationX(hl.S1(f6, 0.0f, f) + V12);
        tl8 tl8Var2 = this.K;
        float f7 = this.W;
        float f8 = this.Y;
        if (this.c0) {
            f2 = 1.0f;
        } else {
            f2 = this.y;
        }
        tl8Var2.setTranslationY(hl.S1(f7, f8, f2));
        ViewGroup viewGroup2 = this.T;
        fxb fxbVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.I;
            tl8 tl8Var3 = this.K;
            if (z) {
                viewGroup2.setTranslationX(((this.K.getPollButtonsLeft() + ((V12 + 0.0f) + tl8Var3.getLeft())) - hl.M(8.0f)) - this.T.getLeft());
            } else {
                float f9 = V12 + 0.0f;
                if (tl8Var3.b3()) {
                    i = hl.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.K.getLeft()) - this.T.getLeft());
            }
            this.U = fxbVar2.getMeasuredWidth() - (this.T.getX() - V12);
            this.T.setTranslationY(((this.K.getY() + this.K.getHeight()) - this.T.getTop()) - fxbVar2.getTop());
            this.T.setAlpha(this.y);
            float S1 = hl.S1(0.75f, 1.0f, this.y);
            this.T.setScaleX(S1);
            this.T.setScaleY(S1);
        }
        gxb gxbVar = this.J;
        float f10 = this.V;
        if (this.c0) {
            f3 = 1.0f;
        } else {
            f3 = this.y;
        }
        gxbVar.setTranslationX(hl.S1(f10, 0.0f, f3) + V1);
        gxb gxbVar2 = this.J;
        float f11 = this.W;
        float f12 = this.Z;
        if (this.c0) {
            f4 = 1.0f;
        } else {
            f4 = this.y;
        }
        gxbVar2.setTranslationY(hl.S1(f11, f12, f4));
        if (this.R != null) {
            int e2 = this.J.e2(this.P);
            this.J.X1(e2);
            float W1 = this.J.W1(e2);
            boolean z2 = this.I;
            ViewGroup viewGroup3 = this.R;
            gxb gxbVar3 = this.J;
            if (z2) {
                viewGroup3.setTranslationX(((this.J.getPollButtonsLeft() + ((V1 + 0.0f) + gxbVar3.getLeft())) - hl.M(8.0f)) - this.R.getLeft());
            } else {
                float f13 = V1 + 0.0f;
                if (gxbVar3.b3()) {
                    i2 = hl.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.J.getLeft()) - this.R.getLeft());
            }
            this.S = fxbVar2.getMeasuredWidth() - (this.R.getX() - V12);
            this.R.setTranslationY(((this.J.getY() + ((int) W1)) - this.R.getTop()) - fxbVar2.getTop());
            this.R.setAlpha(this.y);
            float S12 = hl.S1(0.75f, 1.0f, this.y);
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
            this.Q.setTranslationY(Math.max(0.0f, ((this.K.getY() - this.Q.getHeight()) + hl.M(22.0f)) - fxbVar2.getTop()));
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
        z77 z77Var = this.h;
        z77Var.setSelectedTab(positionAnimated);
        z77Var.setAlpha(this.y);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        fxb fxbVar = this.b;
        setContentView(fxbVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        hl.m(attributes);
        window.setAttributes(attributes);
        fxbVar.setSystemUiVisibility(1284);
        hl.k3(fxbVar, !xrb.I.o());
    }

    @Override
    public final void show() {
        if (!hl.L1(getContext())) {
            return;
        }
        super.show();
        dy9.d(new b8b(this, (byte) 8));
        this.O = true;
        a(true, null);
    }
}
