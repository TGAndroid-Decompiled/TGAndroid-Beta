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
public final class ooe extends Dialog {
    public float H;
    public final y65 I;
    public final kn0 J;
    public xa7 K;
    public boolean L;
    public noe M;
    public uq8 N;
    public od2 O;
    public float P;
    public float Q;
    public boolean R;
    public int S;
    public vc9 T;
    public ViewGroup U;
    public float V;
    public ViewGroup W;
    public float X;
    public float Y;
    public float Z;
    public final wie a;
    public boolean a0;
    public final moe b;
    public float b0;
    public final moe c;
    public float c0;
    public final moe d;
    public boolean d0;
    public final ms1 e;
    public boolean e0;
    public final TextView f;
    public boolean f0;
    public uu1 g0;
    public final ub7 h;
    public ValueAnimator h0;
    public ValueAnimator i0;
    public dx5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public ooe(Activity activity, wie wieVar) {
        super(activity, 2131755352);
        this.n = dx5.e;
        this.P = 0.0f;
        this.Q = 0.0f;
        this.V = -1.0f;
        this.X = -1.0f;
        this.e0 = false;
        this.a = wieVar;
        moe moeVar = new moe(this, activity, (byte) 0);
        this.b = moeVar;
        moeVar.setOnClickListener(new dja(this, (byte) 26));
        y65 y65Var = new y65();
        this.I = y65Var;
        kn0 kn0Var = new kn0(y65Var, y65Var, y65Var);
        this.J = kn0Var;
        kn0Var.h = new wff(moeVar);
        kn0Var.i = moeVar;
        moe moeVar2 = new moe(this, activity, (byte) 1);
        this.c = moeVar2;
        moeVar2.setClipToPadding(false);
        moeVar.addView(moeVar2, nqh.e(-1, -1, 119));
        ms1 ms1Var = new ms1((byte) 10, activity, this);
        this.e = ms1Var;
        ms1Var.setAdapter(new ap0((byte) 9, activity, this));
        moeVar2.addView(ms1Var, nqh.e(-1, -1, 119));
        moe moeVar3 = new moe(this, activity, (byte) 2);
        this.d = moeVar3;
        moeVar2.addView(moeVar3, nqh.e(-1, -1, 119));
        ub7 ub7Var = new ub7(activity, wieVar);
        this.h = ub7Var;
        ub7Var.a(0, ki6.M0(2131743516, null));
        ub7Var.a(1, ki6.M0(2131743517, null));
        moeVar2.addView(ub7Var, nqh.e(-1, 66, 80));
        ub7Var.setOnTabClick(new mo9(ms1Var, (byte) 25));
        in0 c = kn0Var.c(ub7Var, null, false);
        c.q(ksg.k(wieVar));
        c.V.e = true;
        c.r(nm.M(8.0f));
        c.s(nm.M(16.0f));
        ub7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(ub7Var.getColor());
        textView.setText(ki6.M0(2131743518, null));
        textView.setGravity(17);
        moeVar2.addView(textView, nqh.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        q19 q19Var = new q19(this, (byte) 21);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(moeVar, q19Var);
    }

    public final void a(boolean z, dc8 dc8Var) {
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
            public final ooe b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                ooe ooeVar = this.b;
                switch (b) {
                    case 0:
                        ooeVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ooeVar.b.invalidate();
                        ooeVar.c.invalidate();
                        ooeVar.e();
                        return;
                    default:
                        ooeVar.H = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.h0.addListener(new yx(this, z, dc8Var, (byte) 15));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.h0;
        h63 h63Var = h63.h;
        valueAnimator3.setInterpolator(h63Var);
        this.h0.setDuration(j);
        this.h0.start();
        float f4 = this.H;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.i0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final ooe b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                ooe ooeVar = this.b;
                switch (b) {
                    case 0:
                        ooeVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        ooeVar.b.invalidate();
                        ooeVar.c.invalidate();
                        ooeVar.e();
                        return;
                    default:
                        ooeVar.H = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.i0.addListener(new bpa(this, z, (byte) 6));
        this.i0.setDuration(((float) j) * 1.5f);
        this.i0.setInterpolator(h63Var);
        this.i0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        od2 od2Var;
        vc9 vc9Var;
        if (z && (vc9Var = this.T) != null && vc9Var.getReactionsWindow() != null && !this.T.getReactionsWindow().r) {
            this.T.b();
        } else if (this.e0) {
        } else {
            this.e0 = true;
            this.a0 = false;
            ms1 ms1Var = this.e;
            ms1Var.j();
            if (ms1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (od2Var = this.O) != null) {
                    od2Var.setVisibility(4);
                    this.O.invalidate();
                }
            } else {
                od2 od2Var2 = this.O;
                if (od2Var2 != null) {
                    od2Var2.setVisibility(0);
                    od2 od2Var3 = this.O;
                    od2Var3.i6 = -1;
                    od2Var3.invalidate();
                }
            }
            this.f0 = !z;
            d();
            a(false, new dc8(this, z2, (byte) 18));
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
            moe moeVar = this.b;
            if (moeVar.getWidth() > 0) {
                od2 od2Var = this.O;
                if (od2Var != null) {
                    int[] iArr = new int[2];
                    od2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    dx5 dx5Var = this.n;
                    this.Y = i2 - dx5Var.a;
                    float f = iArr[1] - dx5Var.b;
                    this.Z = f;
                    if (!this.d0) {
                        this.d0 = true;
                        this.b0 = f;
                        if (this.W != null) {
                            float height = f + this.O.getHeight() + this.W.getHeight();
                            int height2 = moeVar.getHeight();
                            dx5 dx5Var2 = this.n;
                            if (height > ((height2 - dx5Var2.b) - dx5Var2.d) - nm.M(66.0f)) {
                                int height3 = moeVar.getHeight();
                                dx5 dx5Var3 = this.n;
                                this.b0 = ((((height3 - dx5Var3.b) - dx5Var3.d) - nm.M(66.0f)) - this.O.getHeight()) - this.W.getHeight();
                            }
                        }
                        int j2 = this.M.j2(this.S);
                        this.M.b2(j2);
                        float a2 = this.M.a2(j2);
                        float f2 = this.Z;
                        this.c0 = f2;
                        float f3 = (int) a2;
                        int height4 = moeVar.getHeight();
                        dx5 dx5Var4 = this.n;
                        int M = ((height4 - dx5Var4.b) - dx5Var4.d) - nm.M(78.0f);
                        TextView textView = this.f;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = moeVar.getHeight();
                            dx5 dx5Var5 = this.n;
                            this.c0 = ((((height5 - dx5Var5.b) - dx5Var5.d) - nm.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.U != null) {
                            float height6 = this.c0 + f3 + viewGroup.getHeight();
                            int height7 = moeVar.getHeight();
                            dx5 dx5Var6 = this.n;
                            if (height6 > (((height7 - dx5Var6.b) - dx5Var6.d) - nm.M(78.0f)) - textView.getHeight()) {
                                int height8 = moeVar.getHeight();
                                dx5 dx5Var7 = this.n;
                                this.c0 = (((((height8 - dx5Var7.b) - dx5Var7.d) - nm.M(78.0f)) - textView.getHeight()) - i) - this.U.getHeight();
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
        ms1 ms1Var = this.e;
        float positionAnimated = ms1Var.getPositionAnimated();
        int i2 = 0;
        float Y1 = nm.Y1(positionAnimated, 0, -ms1Var.getWidth());
        float Y12 = nm.Y1(positionAnimated, ms1Var.getWidth(), 0);
        if (this.a0) {
            ViewGroup viewGroup = this.W;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.Z;
                this.b0 = f5;
                float height = f5 + this.O.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                moe moeVar = this.b;
                int height2 = moeVar.getHeight();
                dx5 dx5Var = this.n;
                if (height > ((height2 - dx5Var.b) - dx5Var.d) - nm.M(66.0f)) {
                    int height3 = moeVar.getHeight();
                    dx5 dx5Var2 = this.n;
                    this.b0 = ((((height3 - dx5Var2.b) - dx5Var2.d) - nm.M(66.0f)) - this.O.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        uq8 uq8Var = this.N;
        float f6 = this.Y;
        if (this.f0) {
            f = 1.0f;
        } else {
            f = this.y;
        }
        uq8Var.setTranslationX(nm.V1(f6, 0.0f, f) + Y12);
        uq8 uq8Var2 = this.N;
        float f7 = this.Z;
        float f8 = this.b0;
        if (this.f0) {
            f2 = 1.0f;
        } else {
            f2 = this.y;
        }
        uq8Var2.setTranslationY(nm.V1(f7, f8, f2));
        ViewGroup viewGroup2 = this.W;
        moe moeVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.L;
            uq8 uq8Var3 = this.N;
            if (z) {
                viewGroup2.setTranslationX(((this.N.getPollButtonsLeft() + ((Y12 + 0.0f) + uq8Var3.getLeft())) - nm.M(8.0f)) - this.W.getLeft());
            } else {
                float f9 = Y12 + 0.0f;
                if (uq8Var3.o3()) {
                    i = nm.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.N.getLeft()) - this.W.getLeft());
            }
            this.X = moeVar2.getMeasuredWidth() - (this.W.getX() - Y12);
            this.W.setTranslationY(((this.N.getY() + this.N.getHeight()) - this.W.getTop()) - moeVar2.getTop());
            this.W.setAlpha(this.y);
            float V1 = nm.V1(0.75f, 1.0f, this.y);
            this.W.setScaleX(V1);
            this.W.setScaleY(V1);
        }
        noe noeVar = this.M;
        float f10 = this.Y;
        if (this.f0) {
            f3 = 1.0f;
        } else {
            f3 = this.y;
        }
        noeVar.setTranslationX(nm.V1(f10, 0.0f, f3) + Y1);
        noe noeVar2 = this.M;
        float f11 = this.Z;
        float f12 = this.c0;
        if (this.f0) {
            f4 = 1.0f;
        } else {
            f4 = this.y;
        }
        noeVar2.setTranslationY(nm.V1(f11, f12, f4));
        if (this.U != null) {
            int j2 = this.M.j2(this.S);
            this.M.b2(j2);
            float a2 = this.M.a2(j2);
            boolean z2 = this.L;
            ViewGroup viewGroup3 = this.U;
            noe noeVar3 = this.M;
            if (z2) {
                viewGroup3.setTranslationX(((this.M.getPollButtonsLeft() + ((Y1 + 0.0f) + noeVar3.getLeft())) - nm.M(8.0f)) - this.U.getLeft());
            } else {
                float f13 = Y1 + 0.0f;
                if (noeVar3.o3()) {
                    i2 = nm.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.M.getLeft()) - this.U.getLeft());
            }
            this.V = moeVar2.getMeasuredWidth() - (this.U.getX() - Y12);
            this.U.setTranslationY(((this.M.getY() + ((int) a2)) - this.U.getTop()) - moeVar2.getTop());
            this.U.setAlpha(this.y);
            float V12 = nm.V1(0.75f, 1.0f, this.y);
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
            this.T.setTranslationY(Math.max(0.0f, ((this.N.getY() - this.T.getHeight()) + nm.M(22.0f)) - moeVar2.getTop()));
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
        ub7 ub7Var = this.h;
        ub7Var.setSelectedTab(positionAnimated);
        ub7Var.setAlpha(this.y);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        moe moeVar = this.b;
        setContentView(moeVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        nm.m(attributes);
        window.setAttributes(attributes);
        moeVar.setSystemUiVisibility(1284);
        nm.o3(moeVar, !aje.I.o());
    }

    @Override
    public final void show() {
        if (!nm.O1(getContext())) {
            return;
        }
        super.show();
        q2a.d(new o7b(this, (byte) 9));
        this.R = true;
        a(true, null);
    }
}
