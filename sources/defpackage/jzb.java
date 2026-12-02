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
public final class jzb extends Dialog {
    public float E;
    public final x25 F;
    public final im0 G;
    public t87 H;
    public boolean I;
    public hzb J;
    public on8 K;
    public ld2 L;
    public float M;
    public float N;
    public boolean O;
    public int P;
    public r99 Q;
    public ViewGroup R;
    public float S;
    public ViewGroup T;
    public float U;
    public float V;
    public float W;
    public boolean X;
    public float Y;
    public float Z;
    public final stb a;
    public boolean a0;
    public final gzb b;
    public boolean b0;
    public final gzb c;
    public boolean c0;
    public final gzb d;
    public uu1 d0;
    public final is1 e;
    public ValueAnimator e0;
    public final TextView f;
    public ValueAnimator f0;
    public final t97 h;
    public fu5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public jzb(Activity activity, stb stbVar) {
        super(activity, 2131755352);
        this.n = fu5.e;
        this.M = 0.0f;
        this.N = 0.0f;
        this.S = -1.0f;
        this.U = -1.0f;
        this.b0 = false;
        this.a = stbVar;
        gzb gzbVar = new gzb(this, activity, (byte) 0);
        this.b = gzbVar;
        gzbVar.setOnClickListener(new gya(this, (byte) 18));
        x25 x25Var = new x25();
        this.F = x25Var;
        im0 im0Var = new im0(x25Var, x25Var, x25Var);
        this.G = im0Var;
        im0Var.h = new zoc(gzbVar);
        im0Var.i = gzbVar;
        gzb gzbVar2 = new gzb(this, activity, (byte) 1);
        this.c = gzbVar2;
        gzbVar2.setClipToPadding(false);
        gzbVar.addView(gzbVar2, tye.e(-1, -1, 119));
        is1 is1Var = new is1((byte) 9, activity, this);
        this.e = is1Var;
        is1Var.setAdapter(new yn0((byte) 8, activity, this));
        gzbVar2.addView(is1Var, tye.e(-1, -1, 119));
        gzb gzbVar3 = new gzb(this, activity, (byte) 2);
        this.d = gzbVar3;
        gzbVar2.addView(gzbVar3, tye.e(-1, -1, 119));
        t97 t97Var = new t97(activity, stbVar);
        this.h = t97Var;
        t97Var.a(0, pf6.M0(2131743708, null));
        t97Var.a(1, pf6.M0(2131743709, null));
        gzbVar2.addView(t97Var, tye.e(-1, 66, 80));
        t97Var.setOnTabClick(new bn9(is1Var, (byte) 21));
        gm0 c = im0Var.c(t97Var, null, false);
        c.q(i0e.k(stbVar));
        c.S.e = true;
        c.r(ol.M(8.0f));
        c.s(ol.M(16.0f));
        t97Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(t97Var.getColor());
        textView.setText(pf6.M0(2131743710, null));
        textView.setGravity(17);
        gzbVar2.addView(textView, tye.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        yt8 yt8Var = new yt8(this, (byte) 24);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(gzbVar, yt8Var);
    }

    public final void a(boolean z, r88 r88Var) {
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
            public final jzb b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                jzb jzbVar = this.b;
                switch (b) {
                    case 0:
                        jzbVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        jzbVar.b.invalidate();
                        jzbVar.c.invalidate();
                        jzbVar.e();
                        return;
                    default:
                        jzbVar.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.e0.addListener(new cx(this, z, r88Var, (byte) 15));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.e0;
        j63 j63Var = j63.h;
        valueAnimator3.setInterpolator(j63Var);
        this.e0.setDuration(j);
        this.e0.start();
        float f4 = this.E;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final jzb b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                jzb jzbVar = this.b;
                switch (b) {
                    case 0:
                        jzbVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        jzbVar.b.invalidate();
                        jzbVar.c.invalidate();
                        jzbVar.e();
                        return;
                    default:
                        jzbVar.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.f0.addListener(new t6a((byte) 8, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(j63Var);
        this.f0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        ld2 ld2Var;
        r99 r99Var;
        if (z && (r99Var = this.Q) != null && r99Var.getReactionsWindow() != null && !this.Q.getReactionsWindow().r) {
            this.Q.b();
        } else if (this.b0) {
        } else {
            this.b0 = true;
            this.X = false;
            is1 is1Var = this.e;
            is1Var.h();
            if (is1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (ld2Var = this.L) != null) {
                    ld2Var.setVisibility(4);
                    this.L.invalidate();
                }
            } else {
                ld2 ld2Var2 = this.L;
                if (ld2Var2 != null) {
                    ld2Var2.setVisibility(0);
                    ld2 ld2Var3 = this.L;
                    ld2Var3.f6 = -1;
                    ld2Var3.invalidate();
                }
            }
            this.c0 = !z;
            d();
            a(false, new r88((byte) 22, this, z2));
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
            gzb gzbVar = this.b;
            if (gzbVar.getWidth() > 0) {
                ld2 ld2Var = this.L;
                if (ld2Var != null) {
                    int[] iArr = new int[2];
                    ld2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    fu5 fu5Var = this.n;
                    this.V = i2 - fu5Var.a;
                    float f = iArr[1] - fu5Var.b;
                    this.W = f;
                    if (!this.a0) {
                        this.a0 = true;
                        this.Y = f;
                        if (this.T != null) {
                            float height = f + this.L.getHeight() + this.T.getHeight();
                            int height2 = gzbVar.getHeight();
                            fu5 fu5Var2 = this.n;
                            if (height > ((height2 - fu5Var2.b) - fu5Var2.d) - ol.M(66.0f)) {
                                int height3 = gzbVar.getHeight();
                                fu5 fu5Var3 = this.n;
                                this.Y = ((((height3 - fu5Var3.b) - fu5Var3.d) - ol.M(66.0f)) - this.L.getHeight()) - this.T.getHeight();
                            }
                        }
                        int e2 = this.J.e2(this.P);
                        this.J.X1(e2);
                        float W1 = this.J.W1(e2);
                        float f2 = this.W;
                        this.Z = f2;
                        float f3 = (int) W1;
                        int height4 = gzbVar.getHeight();
                        fu5 fu5Var4 = this.n;
                        int M = ((height4 - fu5Var4.b) - fu5Var4.d) - ol.M(78.0f);
                        TextView textView = this.f;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = gzbVar.getHeight();
                            fu5 fu5Var5 = this.n;
                            this.Z = ((((height5 - fu5Var5.b) - fu5Var5.d) - ol.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.R != null) {
                            float height6 = this.Z + f3 + viewGroup.getHeight();
                            int height7 = gzbVar.getHeight();
                            fu5 fu5Var6 = this.n;
                            if (height6 > (((height7 - fu5Var6.b) - fu5Var6.d) - ol.M(78.0f)) - textView.getHeight()) {
                                int height8 = gzbVar.getHeight();
                                fu5 fu5Var7 = this.n;
                                this.Z = (((((height8 - fu5Var7.b) - fu5Var7.d) - ol.M(78.0f)) - textView.getHeight()) - i) - this.R.getHeight();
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
        float V1 = ol.V1(positionAnimated, 0, -is1Var.getWidth());
        float V12 = ol.V1(positionAnimated, is1Var.getWidth(), 0);
        if (this.X) {
            ViewGroup viewGroup = this.T;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.W;
                this.Y = f5;
                float height = f5 + this.L.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                gzb gzbVar = this.b;
                int height2 = gzbVar.getHeight();
                fu5 fu5Var = this.n;
                if (height > ((height2 - fu5Var.b) - fu5Var.d) - ol.M(66.0f)) {
                    int height3 = gzbVar.getHeight();
                    fu5 fu5Var2 = this.n;
                    this.Y = ((((height3 - fu5Var2.b) - fu5Var2.d) - ol.M(66.0f)) - this.L.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        on8 on8Var = this.K;
        float f6 = this.V;
        if (this.c0) {
            f = 1.0f;
        } else {
            f = this.y;
        }
        on8Var.setTranslationX(ol.S1(f6, 0.0f, f) + V12);
        on8 on8Var2 = this.K;
        float f7 = this.W;
        float f8 = this.Y;
        if (this.c0) {
            f2 = 1.0f;
        } else {
            f2 = this.y;
        }
        on8Var2.setTranslationY(ol.S1(f7, f8, f2));
        ViewGroup viewGroup2 = this.T;
        gzb gzbVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.I;
            on8 on8Var3 = this.K;
            if (z) {
                viewGroup2.setTranslationX(((this.K.getPollButtonsLeft() + ((V12 + 0.0f) + on8Var3.getLeft())) - ol.M(8.0f)) - this.T.getLeft());
            } else {
                float f9 = V12 + 0.0f;
                if (on8Var3.b3()) {
                    i = ol.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.K.getLeft()) - this.T.getLeft());
            }
            this.U = gzbVar2.getMeasuredWidth() - (this.T.getX() - V12);
            this.T.setTranslationY(((this.K.getY() + this.K.getHeight()) - this.T.getTop()) - gzbVar2.getTop());
            this.T.setAlpha(this.y);
            float S1 = ol.S1(0.75f, 1.0f, this.y);
            this.T.setScaleX(S1);
            this.T.setScaleY(S1);
        }
        hzb hzbVar = this.J;
        float f10 = this.V;
        if (this.c0) {
            f3 = 1.0f;
        } else {
            f3 = this.y;
        }
        hzbVar.setTranslationX(ol.S1(f10, 0.0f, f3) + V1);
        hzb hzbVar2 = this.J;
        float f11 = this.W;
        float f12 = this.Z;
        if (this.c0) {
            f4 = 1.0f;
        } else {
            f4 = this.y;
        }
        hzbVar2.setTranslationY(ol.S1(f11, f12, f4));
        if (this.R != null) {
            int e2 = this.J.e2(this.P);
            this.J.X1(e2);
            float W1 = this.J.W1(e2);
            boolean z2 = this.I;
            ViewGroup viewGroup3 = this.R;
            hzb hzbVar3 = this.J;
            if (z2) {
                viewGroup3.setTranslationX(((this.J.getPollButtonsLeft() + ((V1 + 0.0f) + hzbVar3.getLeft())) - ol.M(8.0f)) - this.R.getLeft());
            } else {
                float f13 = V1 + 0.0f;
                if (hzbVar3.b3()) {
                    i2 = ol.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.J.getLeft()) - this.R.getLeft());
            }
            this.S = gzbVar2.getMeasuredWidth() - (this.R.getX() - V12);
            this.R.setTranslationY(((this.J.getY() + ((int) W1)) - this.R.getTop()) - gzbVar2.getTop());
            this.R.setAlpha(this.y);
            float S12 = ol.S1(0.75f, 1.0f, this.y);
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
            this.Q.setTranslationY(Math.max(0.0f, ((this.K.getY() - this.Q.getHeight()) + ol.M(22.0f)) - gzbVar2.getTop()));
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
        t97 t97Var = this.h;
        t97Var.setSelectedTab(positionAnimated);
        t97Var.setAlpha(this.y);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        gzb gzbVar = this.b;
        setContentView(gzbVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        ol.m(attributes);
        window.setAttributes(attributes);
        gzbVar.setSystemUiVisibility(1284);
        ol.k3(gzbVar, !xtb.I.o());
    }

    @Override
    public final void show() {
        if (!ol.L1(getContext())) {
            return;
        }
        super.show();
        wz9.d(new aab(this, (byte) 8));
        this.O = true;
        a(true, null);
    }
}
