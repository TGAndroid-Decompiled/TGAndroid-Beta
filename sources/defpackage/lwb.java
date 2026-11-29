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
public final class lwb extends Dialog {
    public float E;
    public final g15 F;
    public final lm0 G;
    public s67 H;
    public boolean I;
    public jwb J;
    public uk8 K;
    public bd2 L;
    public float M;
    public float N;
    public boolean O;
    public int P;
    public x69 Q;
    public ViewGroup R;
    public float S;
    public ViewGroup T;
    public float U;
    public float V;
    public float W;
    public boolean X;
    public float Y;
    public float Z;
    public final wqb a;
    public boolean a0;
    public final iwb b;
    public boolean b0;
    public final iwb c;
    public boolean c0;
    public final iwb d;
    public su1 d0;
    public final is1 e;
    public ValueAnimator e0;
    public final TextView f;
    public ValueAnimator f0;
    public final r77 h;
    public gs5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public lwb(Activity activity, wqb wqbVar) {
        super(activity, 2131755352);
        this.n = gs5.e;
        this.M = 0.0f;
        this.N = 0.0f;
        this.S = -1.0f;
        this.U = -1.0f;
        this.b0 = false;
        this.a = wqbVar;
        iwb iwbVar = new iwb(this, activity, (byte) 0);
        this.b = iwbVar;
        iwbVar.setOnClickListener(new ama(this, (byte) 21));
        g15 g15Var = new g15();
        this.F = g15Var;
        lm0 lm0Var = new lm0(g15Var, g15Var, g15Var);
        this.G = lm0Var;
        lm0Var.h = new amc(iwbVar);
        lm0Var.i = iwbVar;
        iwb iwbVar2 = new iwb(this, activity, (byte) 1);
        this.c = iwbVar2;
        iwbVar2.setClipToPadding(false);
        iwbVar.addView(iwbVar2, dve.e(-1, -1, 119));
        is1 is1Var = new is1((byte) 9, activity, this);
        this.e = is1Var;
        is1Var.setAdapter(new bo0((byte) 8, activity, this));
        iwbVar2.addView(is1Var, dve.e(-1, -1, 119));
        iwb iwbVar3 = new iwb(this, activity, (byte) 2);
        this.d = iwbVar3;
        iwbVar2.addView(iwbVar3, dve.e(-1, -1, 119));
        r77 r77Var = new r77(activity, wqbVar);
        this.h = r77Var;
        r77Var.a(0, nd6.M0(2131743690, null));
        r77Var.a(1, nd6.M0(2131743691, null));
        iwbVar2.addView(r77Var, dve.e(-1, 66, 80));
        r77Var.setOnTabClick(new kk9(is1Var, (byte) 21));
        jm0 c = lm0Var.c(r77Var, null, false);
        c.q(swd.k(wqbVar));
        c.S.e = true;
        c.r(hm.L(8.0f));
        c.s(hm.L(16.0f));
        r77Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(r77Var.getColor());
        textView.setText(nd6.M0(2131743692, null));
        textView.setGravity(17);
        iwbVar2.addView(textView, dve.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        dr8 dr8Var = new dr8(this, (byte) 24);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(iwbVar, dr8Var);
    }

    public final void a(boolean z, z58 z58Var) {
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
            public final lwb b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                lwb lwbVar = this.b;
                switch (b) {
                    case 0:
                        lwbVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        lwbVar.b.invalidate();
                        lwbVar.c.invalidate();
                        lwbVar.e();
                        return;
                    default:
                        lwbVar.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.e0.addListener(new qx(this, z, z58Var, (byte) 15));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.e0;
        r53 r53Var = r53.h;
        valueAnimator3.setInterpolator(r53Var);
        this.e0.setDuration(j);
        this.e0.start();
        float f4 = this.E;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final lwb b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                lwb lwbVar = this.b;
                switch (b) {
                    case 0:
                        lwbVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        lwbVar.b.invalidate();
                        lwbVar.c.invalidate();
                        lwbVar.e();
                        return;
                    default:
                        lwbVar.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.f0.addListener(new b4a((byte) 8, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(r53Var);
        this.f0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        bd2 bd2Var;
        x69 x69Var;
        if (z && (x69Var = this.Q) != null && x69Var.getReactionsWindow() != null && !this.Q.getReactionsWindow().r) {
            this.Q.b();
        } else if (this.b0) {
        } else {
            this.b0 = true;
            this.X = false;
            is1 is1Var = this.e;
            is1Var.j();
            if (is1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (bd2Var = this.L) != null) {
                    bd2Var.setVisibility(4);
                    this.L.invalidate();
                }
            } else {
                bd2 bd2Var2 = this.L;
                if (bd2Var2 != null) {
                    bd2Var2.setVisibility(0);
                    bd2 bd2Var3 = this.L;
                    bd2Var3.c6 = -1;
                    bd2Var3.invalidate();
                }
            }
            this.c0 = !z;
            d();
            a(false, new z58((byte) 22, this, z2));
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
            iwb iwbVar = this.b;
            if (iwbVar.getWidth() > 0) {
                bd2 bd2Var = this.L;
                if (bd2Var != null) {
                    int[] iArr = new int[2];
                    bd2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    gs5 gs5Var = this.n;
                    this.V = i2 - gs5Var.a;
                    float f = iArr[1] - gs5Var.b;
                    this.W = f;
                    if (!this.a0) {
                        this.a0 = true;
                        this.Y = f;
                        if (this.T != null) {
                            float height = f + this.L.getHeight() + this.T.getHeight();
                            int height2 = iwbVar.getHeight();
                            gs5 gs5Var2 = this.n;
                            if (height > ((height2 - gs5Var2.b) - gs5Var2.d) - hm.L(66.0f)) {
                                int height3 = iwbVar.getHeight();
                                gs5 gs5Var3 = this.n;
                                this.Y = ((((height3 - gs5Var3.b) - gs5Var3.d) - hm.L(66.0f)) - this.L.getHeight()) - this.T.getHeight();
                            }
                        }
                        int e2 = this.J.e2(this.P);
                        this.J.X1(e2);
                        float W1 = this.J.W1(e2);
                        float f2 = this.W;
                        this.Z = f2;
                        float f3 = (int) W1;
                        int height4 = iwbVar.getHeight();
                        gs5 gs5Var4 = this.n;
                        int L = ((height4 - gs5Var4.b) - gs5Var4.d) - hm.L(78.0f);
                        TextView textView = this.f;
                        if (f2 + f3 > L - textView.getHeight()) {
                            int height5 = iwbVar.getHeight();
                            gs5 gs5Var5 = this.n;
                            this.Z = ((((height5 - gs5Var5.b) - gs5Var5.d) - hm.L(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.R != null) {
                            float height6 = this.Z + f3 + viewGroup.getHeight();
                            int height7 = iwbVar.getHeight();
                            gs5 gs5Var6 = this.n;
                            if (height6 > (((height7 - gs5Var6.b) - gs5Var6.d) - hm.L(78.0f)) - textView.getHeight()) {
                                int height8 = iwbVar.getHeight();
                                gs5 gs5Var7 = this.n;
                                this.Z = (((((height8 - gs5Var7.b) - gs5Var7.d) - hm.L(78.0f)) - textView.getHeight()) - i) - this.R.getHeight();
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
        is1 is1Var = this.e;
        float positionAnimated = is1Var.getPositionAnimated();
        int i2 = 0;
        float U1 = hm.U1(positionAnimated, 0, -is1Var.getWidth());
        float U12 = hm.U1(positionAnimated, is1Var.getWidth(), 0);
        if (this.X) {
            ViewGroup viewGroup = this.T;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.W;
                this.Y = f5;
                float height = f5 + this.L.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                iwb iwbVar = this.b;
                int height2 = iwbVar.getHeight();
                gs5 gs5Var = this.n;
                if (height > ((height2 - gs5Var.b) - gs5Var.d) - hm.L(66.0f)) {
                    int height3 = iwbVar.getHeight();
                    gs5 gs5Var2 = this.n;
                    this.Y = ((((height3 - gs5Var2.b) - gs5Var2.d) - hm.L(66.0f)) - this.L.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        uk8 uk8Var = this.K;
        float f6 = this.V;
        if (this.c0) {
            f = 1.0f;
        } else {
            f = this.y;
        }
        uk8Var.setTranslationX(hm.R1(f6, 0.0f, f) + U12);
        uk8 uk8Var2 = this.K;
        float f7 = this.W;
        float f8 = this.Y;
        if (this.c0) {
            f2 = 1.0f;
        } else {
            f2 = this.y;
        }
        uk8Var2.setTranslationY(hm.R1(f7, f8, f2));
        ViewGroup viewGroup2 = this.T;
        iwb iwbVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.I;
            uk8 uk8Var3 = this.K;
            if (z) {
                viewGroup2.setTranslationX(((this.K.getPollButtonsLeft() + ((U12 + 0.0f) + uk8Var3.getLeft())) - hm.L(8.0f)) - this.T.getLeft());
            } else {
                float f9 = U12 + 0.0f;
                if (uk8Var3.b3()) {
                    i = hm.L(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.K.getLeft()) - this.T.getLeft());
            }
            this.U = iwbVar2.getMeasuredWidth() - (this.T.getX() - U12);
            this.T.setTranslationY(((this.K.getY() + this.K.getHeight()) - this.T.getTop()) - iwbVar2.getTop());
            this.T.setAlpha(this.y);
            float R1 = hm.R1(0.75f, 1.0f, this.y);
            this.T.setScaleX(R1);
            this.T.setScaleY(R1);
        }
        jwb jwbVar = this.J;
        float f10 = this.V;
        if (this.c0) {
            f3 = 1.0f;
        } else {
            f3 = this.y;
        }
        jwbVar.setTranslationX(hm.R1(f10, 0.0f, f3) + U1);
        jwb jwbVar2 = this.J;
        float f11 = this.W;
        float f12 = this.Z;
        if (this.c0) {
            f4 = 1.0f;
        } else {
            f4 = this.y;
        }
        jwbVar2.setTranslationY(hm.R1(f11, f12, f4));
        if (this.R != null) {
            int e2 = this.J.e2(this.P);
            this.J.X1(e2);
            float W1 = this.J.W1(e2);
            boolean z2 = this.I;
            ViewGroup viewGroup3 = this.R;
            jwb jwbVar3 = this.J;
            if (z2) {
                viewGroup3.setTranslationX(((this.J.getPollButtonsLeft() + ((U1 + 0.0f) + jwbVar3.getLeft())) - hm.L(8.0f)) - this.R.getLeft());
            } else {
                float f13 = U1 + 0.0f;
                if (jwbVar3.b3()) {
                    i2 = hm.L(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.J.getLeft()) - this.R.getLeft());
            }
            this.S = iwbVar2.getMeasuredWidth() - (this.R.getX() - U12);
            this.R.setTranslationY(((this.J.getY() + ((int) W1)) - this.R.getTop()) - iwbVar2.getTop());
            this.R.setAlpha(this.y);
            float R12 = hm.R1(0.75f, 1.0f, this.y);
            this.R.setScaleX(R12);
            this.R.setScaleY(R12);
        }
        if (this.c0) {
            this.K.setAlpha(this.y);
            this.J.setAlpha(this.y);
        }
        if (this.Q != null) {
            float max = U12 + Math.max(0.0f, ((this.K.getBoundsLeft() + this.K.getBoundsRight()) / 2.0f) - (this.Q.getWidth() * 0.8f));
            this.Q.setTranslationX(max);
            this.Q.setTranslationY(Math.max(0.0f, ((this.K.getY() - this.Q.getHeight()) + hm.L(22.0f)) - iwbVar2.getTop()));
            this.Q.setAlpha(this.y);
            View windowView = this.Q.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.y);
            }
        }
        TextView textView = this.f;
        textView.setTranslationX(U1);
        textView.setAlpha(this.y);
        r77 r77Var = this.h;
        r77Var.setSelectedTab(positionAnimated);
        r77Var.setAlpha(this.y);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        iwb iwbVar = this.b;
        setContentView(iwbVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        hm.m(attributes);
        window.setAttributes(attributes);
        iwbVar.setSystemUiVisibility(1284);
        hm.j3(iwbVar, !brb.I.o());
    }

    @Override
    public final void show() {
        if (!hm.K1(getContext())) {
            return;
        }
        super.show();
        ex9.d(new jbb(this, (byte) 7));
        this.O = true;
        a(true, null);
    }
}
