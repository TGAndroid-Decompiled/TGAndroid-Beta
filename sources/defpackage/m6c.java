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
public final class m6c extends Dialog {
    public float E;
    public final t55 F;
    public final sm0 G;
    public fc7 H;
    public boolean I;
    public k6c J;
    public vs8 K;
    public yd2 L;
    public float M;
    public float N;
    public boolean O;
    public int P;
    public hf9 Q;
    public ViewGroup R;
    public float S;
    public ViewGroup T;
    public float U;
    public float V;
    public float W;
    public boolean X;
    public float Y;
    public float Z;
    public final k0c a;
    public boolean a0;
    public final j6c b;
    public boolean b0;
    public final j6c c;
    public boolean c0;
    public final j6c d;
    public su1 d0;
    public final ks1 e;
    public ValueAnimator e0;
    public final TextView f;
    public ValueAnimator f0;
    public final fd7 h;
    public hx5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public m6c(Activity activity, k0c k0cVar) {
        super(activity, 2131755352);
        this.n = hx5.e;
        this.M = 0.0f;
        this.N = 0.0f;
        this.S = -1.0f;
        this.U = -1.0f;
        this.b0 = false;
        this.a = k0cVar;
        j6c j6cVar = new j6c(this, activity, (byte) 0);
        this.b = j6cVar;
        j6cVar.setOnClickListener(new wsa(this, (byte) 24));
        t55 t55Var = new t55();
        this.F = t55Var;
        sm0 sm0Var = new sm0(t55Var, t55Var, t55Var);
        this.G = sm0Var;
        sm0Var.h = new rwc(j6cVar);
        sm0Var.i = j6cVar;
        j6c j6cVar2 = new j6c(this, activity, (byte) 1);
        this.c = j6cVar2;
        j6cVar2.setClipToPadding(false);
        j6cVar.addView(j6cVar2, n6f.e(-1, -1, 119));
        ks1 ks1Var = new ks1((byte) 9, activity, this);
        this.e = ks1Var;
        ks1Var.setAdapter(new io0((byte) 8, activity, this));
        j6cVar2.addView(ks1Var, n6f.e(-1, -1, 119));
        j6c j6cVar3 = new j6c(this, activity, (byte) 2);
        this.d = j6cVar3;
        j6cVar2.addView(j6cVar3, n6f.e(-1, -1, 119));
        fd7 fd7Var = new fd7(activity, k0cVar);
        this.h = fd7Var;
        fd7Var.a(0, wi6.M0(2131743544, null));
        fd7Var.a(1, wi6.M0(2131743545, null));
        j6cVar2.addView(fd7Var, n6f.e(-1, 66, 80));
        fd7Var.setOnTabClick(new gr9(ks1Var, (byte) 26));
        qm0 c = sm0Var.c(fd7Var, null, false);
        c.q(v7e.k(k0cVar));
        c.S.e = true;
        c.r(bm.M(8.0f));
        c.s(bm.M(16.0f));
        fd7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(fd7Var.getColor());
        textView.setText(wi6.M0(2131743546, null));
        textView.setGravity(17);
        j6cVar2.addView(textView, n6f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        oq9 oq9Var = new oq9(this, (byte) 12);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(j6cVar, oq9Var);
    }

    public final void a(boolean z, n68 n68Var) {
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
            public final m6c b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                m6c m6cVar = this.b;
                switch (b) {
                    case 0:
                        m6cVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        m6cVar.b.invalidate();
                        m6cVar.c.invalidate();
                        m6cVar.e();
                        return;
                    default:
                        m6cVar.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.e0.addListener(new nx(this, z, n68Var, (byte) 15));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.e0;
        a73 a73Var = a73.h;
        valueAnimator3.setInterpolator(a73Var);
        this.e0.setDuration(j);
        this.e0.start();
        float f4 = this.E;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final m6c b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                m6c m6cVar = this.b;
                switch (b) {
                    case 0:
                        m6cVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        m6cVar.b.invalidate();
                        m6cVar.c.invalidate();
                        m6cVar.e();
                        return;
                    default:
                        m6cVar.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.f0.addListener(new uma((byte) 7, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(a73Var);
        this.f0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        yd2 yd2Var;
        hf9 hf9Var;
        if (z && (hf9Var = this.Q) != null && hf9Var.getReactionsWindow() != null && !this.Q.getReactionsWindow().r) {
            this.Q.b();
        } else if (this.b0) {
        } else {
            this.b0 = true;
            this.X = false;
            ks1 ks1Var = this.e;
            ks1Var.k();
            if (ks1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (yd2Var = this.L) != null) {
                    yd2Var.setVisibility(4);
                    this.L.invalidate();
                }
            } else {
                yd2 yd2Var2 = this.L;
                if (yd2Var2 != null) {
                    yd2Var2.setVisibility(0);
                    yd2 yd2Var3 = this.L;
                    yd2Var3.f6 = -1;
                    yd2Var3.invalidate();
                }
            }
            this.c0 = !z;
            d();
            a(false, new n68((byte) 20, this, z2));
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
            j6c j6cVar = this.b;
            if (j6cVar.getWidth() > 0) {
                yd2 yd2Var = this.L;
                if (yd2Var != null) {
                    int[] iArr = new int[2];
                    yd2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    hx5 hx5Var = this.n;
                    this.V = i2 - hx5Var.a;
                    float f = iArr[1] - hx5Var.b;
                    this.W = f;
                    if (!this.a0) {
                        this.a0 = true;
                        this.Y = f;
                        if (this.T != null) {
                            float height = f + this.L.getHeight() + this.T.getHeight();
                            int height2 = j6cVar.getHeight();
                            hx5 hx5Var2 = this.n;
                            if (height > ((height2 - hx5Var2.b) - hx5Var2.d) - bm.M(66.0f)) {
                                int height3 = j6cVar.getHeight();
                                hx5 hx5Var3 = this.n;
                                this.Y = ((((height3 - hx5Var3.b) - hx5Var3.d) - bm.M(66.0f)) - this.L.getHeight()) - this.T.getHeight();
                            }
                        }
                        int i22 = this.J.i2(this.P);
                        this.J.a2(i22);
                        float Z1 = this.J.Z1(i22);
                        float f2 = this.W;
                        this.Z = f2;
                        float f3 = (int) Z1;
                        int height4 = j6cVar.getHeight();
                        hx5 hx5Var4 = this.n;
                        int M = ((height4 - hx5Var4.b) - hx5Var4.d) - bm.M(78.0f);
                        TextView textView = this.f;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = j6cVar.getHeight();
                            hx5 hx5Var5 = this.n;
                            this.Z = ((((height5 - hx5Var5.b) - hx5Var5.d) - bm.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.R != null) {
                            float height6 = this.Z + f3 + viewGroup.getHeight();
                            int height7 = j6cVar.getHeight();
                            hx5 hx5Var6 = this.n;
                            if (height6 > (((height7 - hx5Var6.b) - hx5Var6.d) - bm.M(78.0f)) - textView.getHeight()) {
                                int height8 = j6cVar.getHeight();
                                hx5 hx5Var7 = this.n;
                                this.Z = (((((height8 - hx5Var7.b) - hx5Var7.d) - bm.M(78.0f)) - textView.getHeight()) - i) - this.R.getHeight();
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
        ks1 ks1Var = this.e;
        float positionAnimated = ks1Var.getPositionAnimated();
        int i2 = 0;
        float Y1 = bm.Y1(positionAnimated, 0, -ks1Var.getWidth());
        float Y12 = bm.Y1(positionAnimated, ks1Var.getWidth(), 0);
        if (this.X) {
            ViewGroup viewGroup = this.T;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.W;
                this.Y = f5;
                float height = f5 + this.L.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                j6c j6cVar = this.b;
                int height2 = j6cVar.getHeight();
                hx5 hx5Var = this.n;
                if (height > ((height2 - hx5Var.b) - hx5Var.d) - bm.M(66.0f)) {
                    int height3 = j6cVar.getHeight();
                    hx5 hx5Var2 = this.n;
                    this.Y = ((((height3 - hx5Var2.b) - hx5Var2.d) - bm.M(66.0f)) - this.L.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        vs8 vs8Var = this.K;
        float f6 = this.V;
        if (this.c0) {
            f = 1.0f;
        } else {
            f = this.y;
        }
        vs8Var.setTranslationX(bm.V1(f6, 0.0f, f) + Y12);
        vs8 vs8Var2 = this.K;
        float f7 = this.W;
        float f8 = this.Y;
        if (this.c0) {
            f2 = 1.0f;
        } else {
            f2 = this.y;
        }
        vs8Var2.setTranslationY(bm.V1(f7, f8, f2));
        ViewGroup viewGroup2 = this.T;
        j6c j6cVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.I;
            vs8 vs8Var3 = this.K;
            if (z) {
                viewGroup2.setTranslationX(((this.K.getPollButtonsLeft() + ((Y12 + 0.0f) + vs8Var3.getLeft())) - bm.M(8.0f)) - this.T.getLeft());
            } else {
                float f9 = Y12 + 0.0f;
                if (vs8Var3.m3()) {
                    i = bm.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.K.getLeft()) - this.T.getLeft());
            }
            this.U = j6cVar2.getMeasuredWidth() - (this.T.getX() - Y12);
            this.T.setTranslationY(((this.K.getY() + this.K.getHeight()) - this.T.getTop()) - j6cVar2.getTop());
            this.T.setAlpha(this.y);
            float V1 = bm.V1(0.75f, 1.0f, this.y);
            this.T.setScaleX(V1);
            this.T.setScaleY(V1);
        }
        k6c k6cVar = this.J;
        float f10 = this.V;
        if (this.c0) {
            f3 = 1.0f;
        } else {
            f3 = this.y;
        }
        k6cVar.setTranslationX(bm.V1(f10, 0.0f, f3) + Y1);
        k6c k6cVar2 = this.J;
        float f11 = this.W;
        float f12 = this.Z;
        if (this.c0) {
            f4 = 1.0f;
        } else {
            f4 = this.y;
        }
        k6cVar2.setTranslationY(bm.V1(f11, f12, f4));
        if (this.R != null) {
            int i22 = this.J.i2(this.P);
            this.J.a2(i22);
            float Z1 = this.J.Z1(i22);
            boolean z2 = this.I;
            ViewGroup viewGroup3 = this.R;
            k6c k6cVar3 = this.J;
            if (z2) {
                viewGroup3.setTranslationX(((this.J.getPollButtonsLeft() + ((Y1 + 0.0f) + k6cVar3.getLeft())) - bm.M(8.0f)) - this.R.getLeft());
            } else {
                float f13 = Y1 + 0.0f;
                if (k6cVar3.m3()) {
                    i2 = bm.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.J.getLeft()) - this.R.getLeft());
            }
            this.S = j6cVar2.getMeasuredWidth() - (this.R.getX() - Y12);
            this.R.setTranslationY(((this.J.getY() + ((int) Z1)) - this.R.getTop()) - j6cVar2.getTop());
            this.R.setAlpha(this.y);
            float V12 = bm.V1(0.75f, 1.0f, this.y);
            this.R.setScaleX(V12);
            this.R.setScaleY(V12);
        }
        if (this.c0) {
            this.K.setAlpha(this.y);
            this.J.setAlpha(this.y);
        }
        if (this.Q != null) {
            float max = Y12 + Math.max(0.0f, ((this.K.getBoundsLeft() + this.K.getBoundsRight()) / 2.0f) - (this.Q.getWidth() * 0.8f));
            this.Q.setTranslationX(max);
            this.Q.setTranslationY(Math.max(0.0f, ((this.K.getY() - this.Q.getHeight()) + bm.M(22.0f)) - j6cVar2.getTop()));
            this.Q.setAlpha(this.y);
            View windowView = this.Q.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.y);
            }
        }
        TextView textView = this.f;
        textView.setTranslationX(Y1);
        textView.setAlpha(this.y);
        fd7 fd7Var = this.h;
        fd7Var.setSelectedTab(positionAnimated);
        fd7Var.setAlpha(this.y);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        j6c j6cVar = this.b;
        setContentView(j6cVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        bm.m(attributes);
        window.setAttributes(attributes);
        j6cVar.setSystemUiVisibility(1284);
        bm.n3(j6cVar, !p0c.I.o());
    }

    @Override
    public final void show() {
        if (!bm.O1(getContext())) {
            return;
        }
        super.show();
        g5a.d(new bbb(this, (byte) 9));
        this.O = true;
        a(true, null);
    }
}
