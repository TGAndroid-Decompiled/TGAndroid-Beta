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
public final class nxd extends Dialog {
    public float H;
    public final ab5 I;
    public final go0 J;
    public vh7 K;
    public boolean L;
    public mxd M;
    public ez8 N;
    public wf2 O;
    public float P;
    public float Q;
    public boolean R;
    public int S;
    public vl9 T;
    public ViewGroup U;
    public float V;
    public ViewGroup W;
    public float X;
    public float Y;
    public float Z;
    public final krd a;
    public boolean a0;
    public final lxd b;
    public float b0;
    public final lxd c;
    public float c0;
    public final lxd d;
    public boolean d0;
    public final zt1 e;
    public boolean e0;
    public final TextView f;
    public boolean f0;
    public jw1 g0;
    public final vi7 h;
    public ValueAnimator h0;
    public ValueAnimator i0;
    public t26 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public nxd(Activity activity, krd krdVar) {
        super(activity, 2131755352);
        this.n = t26.e;
        this.P = 0.0f;
        this.Q = 0.0f;
        this.V = -1.0f;
        this.X = -1.0f;
        this.e0 = false;
        this.a = krdVar;
        lxd lxdVar = new lxd(this, activity, (byte) 0);
        this.b = lxdVar;
        lxdVar.setOnClickListener(new nta(this, (byte) 26));
        ab5 ab5Var = new ab5();
        this.I = ab5Var;
        go0 go0Var = new go0(ab5Var, ab5Var, ab5Var);
        this.J = go0Var;
        go0Var.h = new ipe(lxdVar);
        go0Var.i = lxdVar;
        lxd lxdVar2 = new lxd(this, activity, (byte) 1);
        this.c = lxdVar2;
        lxdVar2.setClipToPadding(false);
        lxdVar.addView(lxdVar2, tzg.e(-1, -1, 119));
        zt1 zt1Var = new zt1((byte) 9, activity, this);
        this.e = zt1Var;
        zt1Var.setAdapter(new wp0((byte) 8, activity, this));
        lxdVar2.addView(zt1Var, tzg.e(-1, -1, 119));
        lxd lxdVar3 = new lxd(this, activity, (byte) 2);
        this.d = lxdVar3;
        lxdVar2.addView(lxdVar3, tzg.e(-1, -1, 119));
        vi7 vi7Var = new vi7(activity, krdVar);
        this.h = vi7Var;
        vi7Var.a(0, qo6.M0(2131743516, null));
        vi7Var.a(1, qo6.M0(2131743517, null));
        lxdVar2.addView(vi7Var, tzg.e(-1, 66, 80));
        vi7Var.setOnTabClick(new rx9(zt1Var, (byte) 25));
        eo0 c = go0Var.c(vi7Var, null, false);
        c.q(r1g.k(krdVar));
        c.V.e = true;
        c.r(an.M(8.0f));
        c.s(an.M(16.0f));
        vi7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(vi7Var.getColor());
        textView.setText(qo6.M0(2131743518, null));
        textView.setGravity(17);
        lxdVar2.addView(textView, tzg.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        zl8 zl8Var = new zl8(this, (byte) 28);
        WeakHashMap weakHashMap = sne.a;
        kne.i(lxdVar, zl8Var);
    }

    public final void a(boolean z, vc8 vc8Var) {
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
            public final nxd b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                nxd nxdVar = this.b;
                switch (b) {
                    case 0:
                        nxdVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        nxdVar.b.invalidate();
                        nxdVar.c.invalidate();
                        nxdVar.e();
                        return;
                    default:
                        nxdVar.H = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.h0.addListener(new oy(this, z, vc8Var, (byte) 15));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.h0;
        d93 d93Var = d93.h;
        valueAnimator3.setInterpolator(d93Var);
        this.h0.setDuration(j);
        this.h0.start();
        float f4 = this.H;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.i0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final nxd b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                nxd nxdVar = this.b;
                switch (b) {
                    case 0:
                        nxdVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        nxdVar.b.invalidate();
                        nxdVar.c.invalidate();
                        nxdVar.e();
                        return;
                    default:
                        nxdVar.H = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.i0.addListener(new sza((byte) 6, this, z));
        this.i0.setDuration(((float) j) * 1.5f);
        this.i0.setInterpolator(d93Var);
        this.i0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        wf2 wf2Var;
        vl9 vl9Var;
        if (z && (vl9Var = this.T) != null && vl9Var.getReactionsWindow() != null && !this.T.getReactionsWindow().r) {
            this.T.b();
        } else if (this.e0) {
        } else {
            this.e0 = true;
            this.a0 = false;
            zt1 zt1Var = this.e;
            zt1Var.i();
            if (zt1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (wf2Var = this.O) != null) {
                    wf2Var.setVisibility(4);
                    this.O.invalidate();
                }
            } else {
                wf2 wf2Var2 = this.O;
                if (wf2Var2 != null) {
                    wf2Var2.setVisibility(0);
                    wf2 wf2Var3 = this.O;
                    wf2Var3.i6 = -1;
                    wf2Var3.invalidate();
                }
            }
            this.f0 = !z;
            d();
            a(false, new vc8((byte) 19, this, z2));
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
            lxd lxdVar = this.b;
            if (lxdVar.getWidth() > 0) {
                wf2 wf2Var = this.O;
                if (wf2Var != null) {
                    int[] iArr = new int[2];
                    wf2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    t26 t26Var = this.n;
                    this.Y = i2 - t26Var.a;
                    float f = iArr[1] - t26Var.b;
                    this.Z = f;
                    if (!this.d0) {
                        this.d0 = true;
                        this.b0 = f;
                        if (this.W != null) {
                            float height = f + this.O.getHeight() + this.W.getHeight();
                            int height2 = lxdVar.getHeight();
                            t26 t26Var2 = this.n;
                            if (height > ((height2 - t26Var2.b) - t26Var2.d) - an.M(66.0f)) {
                                int height3 = lxdVar.getHeight();
                                t26 t26Var3 = this.n;
                                this.b0 = ((((height3 - t26Var3.b) - t26Var3.d) - an.M(66.0f)) - this.O.getHeight()) - this.W.getHeight();
                            }
                        }
                        int j2 = this.M.j2(this.S);
                        this.M.b2(j2);
                        float a2 = this.M.a2(j2);
                        float f2 = this.Z;
                        this.c0 = f2;
                        float f3 = (int) a2;
                        int height4 = lxdVar.getHeight();
                        t26 t26Var4 = this.n;
                        int M = ((height4 - t26Var4.b) - t26Var4.d) - an.M(78.0f);
                        TextView textView = this.f;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = lxdVar.getHeight();
                            t26 t26Var5 = this.n;
                            this.c0 = ((((height5 - t26Var5.b) - t26Var5.d) - an.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.U != null) {
                            float height6 = this.c0 + f3 + viewGroup.getHeight();
                            int height7 = lxdVar.getHeight();
                            t26 t26Var6 = this.n;
                            if (height6 > (((height7 - t26Var6.b) - t26Var6.d) - an.M(78.0f)) - textView.getHeight()) {
                                int height8 = lxdVar.getHeight();
                                t26 t26Var7 = this.n;
                                this.c0 = (((((height8 - t26Var7.b) - t26Var7.d) - an.M(78.0f)) - textView.getHeight()) - i) - this.U.getHeight();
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
        zt1 zt1Var = this.e;
        float positionAnimated = zt1Var.getPositionAnimated();
        int i2 = 0;
        float Y1 = an.Y1(positionAnimated, 0, -zt1Var.getWidth());
        float Y12 = an.Y1(positionAnimated, zt1Var.getWidth(), 0);
        if (this.a0) {
            ViewGroup viewGroup = this.W;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.Z;
                this.b0 = f5;
                float height = f5 + this.O.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                lxd lxdVar = this.b;
                int height2 = lxdVar.getHeight();
                t26 t26Var = this.n;
                if (height > ((height2 - t26Var.b) - t26Var.d) - an.M(66.0f)) {
                    int height3 = lxdVar.getHeight();
                    t26 t26Var2 = this.n;
                    this.b0 = ((((height3 - t26Var2.b) - t26Var2.d) - an.M(66.0f)) - this.O.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        ez8 ez8Var = this.N;
        float f6 = this.Y;
        if (this.f0) {
            f = 1.0f;
        } else {
            f = this.y;
        }
        ez8Var.setTranslationX(an.V1(f6, 0.0f, f) + Y12);
        ez8 ez8Var2 = this.N;
        float f7 = this.Z;
        float f8 = this.b0;
        if (this.f0) {
            f2 = 1.0f;
        } else {
            f2 = this.y;
        }
        ez8Var2.setTranslationY(an.V1(f7, f8, f2));
        ViewGroup viewGroup2 = this.W;
        lxd lxdVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.L;
            ez8 ez8Var3 = this.N;
            if (z) {
                viewGroup2.setTranslationX(((this.N.getPollButtonsLeft() + ((Y12 + 0.0f) + ez8Var3.getLeft())) - an.M(8.0f)) - this.W.getLeft());
            } else {
                float f9 = Y12 + 0.0f;
                if (ez8Var3.o3()) {
                    i = an.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.N.getLeft()) - this.W.getLeft());
            }
            this.X = lxdVar2.getMeasuredWidth() - (this.W.getX() - Y12);
            this.W.setTranslationY(((this.N.getY() + this.N.getHeight()) - this.W.getTop()) - lxdVar2.getTop());
            this.W.setAlpha(this.y);
            float V1 = an.V1(0.75f, 1.0f, this.y);
            this.W.setScaleX(V1);
            this.W.setScaleY(V1);
        }
        mxd mxdVar = this.M;
        float f10 = this.Y;
        if (this.f0) {
            f3 = 1.0f;
        } else {
            f3 = this.y;
        }
        mxdVar.setTranslationX(an.V1(f10, 0.0f, f3) + Y1);
        mxd mxdVar2 = this.M;
        float f11 = this.Z;
        float f12 = this.c0;
        if (this.f0) {
            f4 = 1.0f;
        } else {
            f4 = this.y;
        }
        mxdVar2.setTranslationY(an.V1(f11, f12, f4));
        if (this.U != null) {
            int j2 = this.M.j2(this.S);
            this.M.b2(j2);
            float a2 = this.M.a2(j2);
            boolean z2 = this.L;
            ViewGroup viewGroup3 = this.U;
            mxd mxdVar3 = this.M;
            if (z2) {
                viewGroup3.setTranslationX(((this.M.getPollButtonsLeft() + ((Y1 + 0.0f) + mxdVar3.getLeft())) - an.M(8.0f)) - this.U.getLeft());
            } else {
                float f13 = Y1 + 0.0f;
                if (mxdVar3.o3()) {
                    i2 = an.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.M.getLeft()) - this.U.getLeft());
            }
            this.V = lxdVar2.getMeasuredWidth() - (this.U.getX() - Y12);
            this.U.setTranslationY(((this.M.getY() + ((int) a2)) - this.U.getTop()) - lxdVar2.getTop());
            this.U.setAlpha(this.y);
            float V12 = an.V1(0.75f, 1.0f, this.y);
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
            this.T.setTranslationY(Math.max(0.0f, ((this.N.getY() - this.T.getHeight()) + an.M(22.0f)) - lxdVar2.getTop()));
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
        vi7 vi7Var = this.h;
        vi7Var.setSelectedTab(positionAnimated);
        vi7Var.setAlpha(this.y);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        lxd lxdVar = this.b;
        setContentView(lxdVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        an.m(attributes);
        window.setAttributes(attributes);
        lxdVar.setSystemUiVisibility(1284);
        an.o3(lxdVar, !ord.I.o());
    }

    @Override
    public final void show() {
        if (!an.O1(getContext())) {
            return;
        }
        super.show();
        ica.d(new sib(this, (byte) 9));
        this.R = true;
        a(true, null);
    }
}
