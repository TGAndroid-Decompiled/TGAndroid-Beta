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
public final class adc extends Dialog {
    public float H;
    public final eb5 I;
    public final jo0 J;
    public qh7 K;
    public boolean L;
    public ycc M;
    public jy8 N;
    public dg2 O;
    public float P;
    public float Q;
    public boolean R;
    public int S;
    public bl9 T;
    public ViewGroup U;
    public float V;
    public ViewGroup W;
    public float X;
    public float Y;
    public float Z;
    public final z6c a;
    public boolean a0;
    public final xcc b;
    public float b0;
    public final xcc c;
    public float c0;
    public final xcc d;
    public boolean d0;
    public final eu1 e;
    public boolean e0;
    public final TextView f;
    public boolean f0;
    public ow1 g0;
    public final qi7 h;
    public ValueAnimator h0;
    public ValueAnimator i0;
    public x26 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public adc(Activity activity, z6c z6cVar) {
        super(activity, 2131755352);
        this.n = x26.e;
        this.P = 0.0f;
        this.Q = 0.0f;
        this.V = -1.0f;
        this.X = -1.0f;
        this.e0 = false;
        this.a = z6cVar;
        xcc xccVar = new xcc(this, activity, (byte) 0);
        this.b = xccVar;
        xccVar.setOnClickListener(new usa(this, (byte) 26));
        eb5 eb5Var = new eb5();
        this.I = eb5Var;
        jo0 jo0Var = new jo0(eb5Var, eb5Var, eb5Var);
        this.J = jo0Var;
        jo0Var.h = new r4d(xccVar);
        jo0Var.i = xccVar;
        xcc xccVar2 = new xcc(this, activity, (byte) 1);
        this.c = xccVar2;
        xccVar2.setClipToPadding(false);
        xccVar.addView(xccVar2, eff.e(-1, -1, 119));
        eu1 eu1Var = new eu1((byte) 9, activity, this);
        this.e = eu1Var;
        eu1Var.setAdapter(new zp0((byte) 8, activity, this));
        xccVar2.addView(eu1Var, eff.e(-1, -1, 119));
        xcc xccVar3 = new xcc(this, activity, (byte) 2);
        this.d = xccVar3;
        xccVar2.addView(xccVar3, eff.e(-1, -1, 119));
        qi7 qi7Var = new qi7(activity, z6cVar);
        this.h = qi7Var;
        qi7Var.a(0, uo6.M0(2131743516, null));
        qi7Var.a(1, uo6.M0(2131743517, null));
        xccVar2.addView(qi7Var, eff.e(-1, 66, 80));
        qi7Var.setOnTabClick(new yw9(eu1Var, (byte) 25));
        ho0 c = jo0Var.c(qi7Var, null, false);
        c.q(che.k(z6cVar));
        c.V.e = true;
        c.r(cn.M(8.0f));
        c.s(cn.M(16.0f));
        qi7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(qi7Var.getColor());
        textView.setText(uo6.M0(2131743518, null));
        textView.setGravity(17);
        xccVar2.addView(textView, eff.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        r29 r29Var = new r29(this, (byte) 21);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(xccVar, r29Var);
    }

    public final void a(boolean z, mj8 mj8Var) {
        float f;
        long j;
        ValueAnimator valueAnimator = this.h0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.i0;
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
        this.h0 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final adc b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                adc adcVar = this.b;
                switch (b) {
                    case 0:
                        adcVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        adcVar.b.invalidate();
                        adcVar.c.invalidate();
                        adcVar.e();
                        return;
                    default:
                        adcVar.H = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.h0.addListener(new qy(this, z, mj8Var, (byte) 15));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.h0;
        k93 k93Var = k93.h;
        valueAnimator3.setInterpolator(k93Var);
        this.h0.setDuration(j);
        this.h0.start();
        float f4 = this.H;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.i0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final adc b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                adc adcVar = this.b;
                switch (b) {
                    case 0:
                        adcVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        adcVar.b.invalidate();
                        adcVar.c.invalidate();
                        adcVar.e();
                        return;
                    default:
                        adcVar.H = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.i0.addListener(new kta((byte) 7, this, z));
        this.i0.setDuration(((float) j) * 1.5f);
        this.i0.setInterpolator(k93Var);
        this.i0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        dg2 dg2Var;
        bl9 bl9Var;
        if (z && (bl9Var = this.T) != null && bl9Var.getReactionsWindow() != null && !this.T.getReactionsWindow().r) {
            this.T.b();
        } else if (this.e0) {
        } else {
            this.e0 = true;
            this.a0 = false;
            eu1 eu1Var = this.e;
            eu1Var.j();
            if (eu1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (dg2Var = this.O) != null) {
                    dg2Var.setVisibility(4);
                    this.O.invalidate();
                }
            } else {
                dg2 dg2Var2 = this.O;
                if (dg2Var2 != null) {
                    dg2Var2.setVisibility(0);
                    dg2 dg2Var3 = this.O;
                    dg2Var3.i6 = -1;
                    dg2Var3.invalidate();
                }
            }
            this.f0 = !z;
            d();
            a(false, new mj8((byte) 18, this, z2));
            this.b.invalidate();
        }
    }

    public final void c() {
        super.dismiss();
    }

    public final void d() {
        int i;
        ViewGroup viewGroup;
        if (!this.a0) {
            xcc xccVar = this.b;
            if (xccVar.getWidth() > 0) {
                dg2 dg2Var = this.O;
                if (dg2Var != null) {
                    int[] iArr = new int[2];
                    dg2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    x26 x26Var = this.n;
                    this.Y = i2 - x26Var.a;
                    float f = iArr[1] - x26Var.b;
                    this.Z = f;
                    if (!this.d0) {
                        this.d0 = true;
                        this.b0 = f;
                        if (this.W != null) {
                            float height = f + this.O.getHeight() + this.W.getHeight();
                            int height2 = xccVar.getHeight();
                            x26 x26Var2 = this.n;
                            if (height > ((height2 - x26Var2.b) - x26Var2.d) - cn.M(66.0f)) {
                                int height3 = xccVar.getHeight();
                                x26 x26Var3 = this.n;
                                this.b0 = ((((height3 - x26Var3.b) - x26Var3.d) - cn.M(66.0f)) - this.O.getHeight()) - this.W.getHeight();
                            }
                        }
                        int i22 = this.M.i2(this.S);
                        this.M.a2(i22);
                        float Z1 = this.M.Z1(i22);
                        float f2 = this.Z;
                        this.c0 = f2;
                        float f3 = (int) Z1;
                        int height4 = xccVar.getHeight();
                        x26 x26Var4 = this.n;
                        int M = ((height4 - x26Var4.b) - x26Var4.d) - cn.M(78.0f);
                        TextView textView = this.f;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = xccVar.getHeight();
                            x26 x26Var5 = this.n;
                            this.c0 = ((((height5 - x26Var5.b) - x26Var5.d) - cn.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.U != null) {
                            float height6 = this.c0 + f3 + viewGroup.getHeight();
                            int height7 = xccVar.getHeight();
                            x26 x26Var6 = this.n;
                            if (height6 > (((height7 - x26Var6.b) - x26Var6.d) - cn.M(78.0f)) - textView.getHeight()) {
                                int height8 = xccVar.getHeight();
                                x26 x26Var7 = this.n;
                                this.c0 = (((((height8 - x26Var7.b) - x26Var7.d) - cn.M(78.0f)) - textView.getHeight()) - i) - this.U.getHeight();
                            }
                        }
                    }
                    e();
                } else {
                    this.Z = 0.0f;
                    this.Y = 0.0f;
                }
                this.a0 = true;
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
        eu1 eu1Var = this.e;
        float positionAnimated = eu1Var.getPositionAnimated();
        int i2 = 0;
        float Y1 = cn.Y1(positionAnimated, 0, -eu1Var.getWidth());
        float Y12 = cn.Y1(positionAnimated, eu1Var.getWidth(), 0);
        if (this.a0) {
            ViewGroup viewGroup = this.W;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.Z;
                this.b0 = f5;
                float height = f5 + this.O.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                xcc xccVar = this.b;
                int height2 = xccVar.getHeight();
                x26 x26Var = this.n;
                if (height > ((height2 - x26Var.b) - x26Var.d) - cn.M(66.0f)) {
                    int height3 = xccVar.getHeight();
                    x26 x26Var2 = this.n;
                    this.b0 = ((((height3 - x26Var2.b) - x26Var2.d) - cn.M(66.0f)) - this.O.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        jy8 jy8Var = this.N;
        float f6 = this.Y;
        if (this.f0) {
            f = 1.0f;
        } else {
            f = this.y;
        }
        jy8Var.setTranslationX(cn.V1(f6, 0.0f, f) + Y12);
        jy8 jy8Var2 = this.N;
        float f7 = this.Z;
        float f8 = this.b0;
        if (this.f0) {
            f2 = 1.0f;
        } else {
            f2 = this.y;
        }
        jy8Var2.setTranslationY(cn.V1(f7, f8, f2));
        ViewGroup viewGroup2 = this.W;
        xcc xccVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.L;
            jy8 jy8Var3 = this.N;
            if (z) {
                viewGroup2.setTranslationX(((this.N.getPollButtonsLeft() + ((Y12 + 0.0f) + jy8Var3.getLeft())) - cn.M(8.0f)) - this.W.getLeft());
            } else {
                float f9 = Y12 + 0.0f;
                if (jy8Var3.n3()) {
                    i = cn.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.N.getLeft()) - this.W.getLeft());
            }
            this.X = xccVar2.getMeasuredWidth() - (this.W.getX() - Y12);
            this.W.setTranslationY(((this.N.getY() + this.N.getHeight()) - this.W.getTop()) - xccVar2.getTop());
            this.W.setAlpha(this.y);
            float V1 = cn.V1(0.75f, 1.0f, this.y);
            this.W.setScaleX(V1);
            this.W.setScaleY(V1);
        }
        ycc yccVar = this.M;
        float f10 = this.Y;
        if (this.f0) {
            f3 = 1.0f;
        } else {
            f3 = this.y;
        }
        yccVar.setTranslationX(cn.V1(f10, 0.0f, f3) + Y1);
        ycc yccVar2 = this.M;
        float f11 = this.Z;
        float f12 = this.c0;
        if (this.f0) {
            f4 = 1.0f;
        } else {
            f4 = this.y;
        }
        yccVar2.setTranslationY(cn.V1(f11, f12, f4));
        if (this.U != null) {
            int i22 = this.M.i2(this.S);
            this.M.a2(i22);
            float Z1 = this.M.Z1(i22);
            boolean z2 = this.L;
            ViewGroup viewGroup3 = this.U;
            ycc yccVar3 = this.M;
            if (z2) {
                viewGroup3.setTranslationX(((this.M.getPollButtonsLeft() + ((Y1 + 0.0f) + yccVar3.getLeft())) - cn.M(8.0f)) - this.U.getLeft());
            } else {
                float f13 = Y1 + 0.0f;
                if (yccVar3.n3()) {
                    i2 = cn.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.M.getLeft()) - this.U.getLeft());
            }
            this.V = xccVar2.getMeasuredWidth() - (this.U.getX() - Y12);
            this.U.setTranslationY(((this.M.getY() + ((int) Z1)) - this.U.getTop()) - xccVar2.getTop());
            this.U.setAlpha(this.y);
            float V12 = cn.V1(0.75f, 1.0f, this.y);
            this.U.setScaleX(V12);
            this.U.setScaleY(V12);
        }
        if (this.f0) {
            this.N.setAlpha(this.y);
            this.M.setAlpha(this.y);
        }
        if (this.T != null) {
            float max = Y12 + Math.max(0.0f, ((this.N.getBoundsLeft() + this.N.getBoundsRight()) / 2.0f) - (this.T.getWidth() * 0.8f));
            this.T.setTranslationX(max);
            this.T.setTranslationY(Math.max(0.0f, ((this.N.getY() - this.T.getHeight()) + cn.M(22.0f)) - xccVar2.getTop()));
            this.T.setAlpha(this.y);
            View windowView = this.T.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.y);
            }
        }
        TextView textView = this.f;
        textView.setTranslationX(Y1);
        textView.setAlpha(this.y);
        qi7 qi7Var = this.h;
        qi7Var.setSelectedTab(positionAnimated);
        qi7Var.setAlpha(this.y);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        xcc xccVar = this.b;
        setContentView(xccVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        cn.m(attributes);
        window.setAttributes(attributes);
        xccVar.setSystemUiVisibility(1284);
        cn.n3(xccVar, !d7c.I.o());
    }

    @Override
    public final void show() {
        if (!cn.O1(getContext())) {
            return;
        }
        super.show();
        qba.d(new aib(this, (byte) 9));
        this.R = true;
        a(true, null);
    }
}
