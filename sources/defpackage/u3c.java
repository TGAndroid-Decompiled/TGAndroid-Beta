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
public final class u3c extends Dialog {
    public float E;
    public final i55 F;
    public final tm0 G;
    public bb7 H;
    public boolean I;
    public s3c J;
    public dr8 K;
    public yd2 L;
    public float M;
    public float N;
    public boolean O;
    public int P;
    public kd9 Q;
    public ViewGroup R;
    public float S;
    public ViewGroup T;
    public float U;
    public float V;
    public float W;
    public boolean X;
    public float Y;
    public float Z;
    public final ayb a;
    public boolean a0;
    public final r3c b;
    public boolean b0;
    public final r3c c;
    public boolean c0;
    public final r3c d;
    public zu1 d0;
    public final rs1 e;
    public ValueAnimator e0;
    public final TextView f;
    public ValueAnimator f0;
    public final bc7 h;
    public vw5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public u3c(Activity activity, ayb aybVar) {
        super(activity, 2131755352);
        this.n = vw5.e;
        this.M = 0.0f;
        this.N = 0.0f;
        this.S = -1.0f;
        this.U = -1.0f;
        this.b0 = false;
        this.a = aybVar;
        r3c r3cVar = new r3c(this, activity, (byte) 0);
        this.b = r3cVar;
        r3cVar.setOnClickListener(new nra(this, (byte) 22));
        i55 i55Var = new i55();
        this.F = i55Var;
        tm0 tm0Var = new tm0(i55Var, i55Var, i55Var);
        this.G = tm0Var;
        tm0Var.h = new itc(r3cVar);
        tm0Var.i = r3cVar;
        r3c r3cVar2 = new r3c(this, activity, (byte) 1);
        this.c = r3cVar2;
        r3cVar2.setClipToPadding(false);
        r3cVar.addView(r3cVar2, j3f.e(-1, -1, 119));
        rs1 rs1Var = new rs1((byte) 9, activity, this);
        this.e = rs1Var;
        rs1Var.setAdapter(new ko0((byte) 8, activity, this));
        r3cVar2.addView(rs1Var, j3f.e(-1, -1, 119));
        r3c r3cVar3 = new r3c(this, activity, (byte) 2);
        this.d = r3cVar3;
        r3cVar2.addView(r3cVar3, j3f.e(-1, -1, 119));
        bc7 bc7Var = new bc7(activity, aybVar);
        this.h = bc7Var;
        bc7Var.a(0, ii6.M0(2131743625, null));
        bc7Var.a(1, ii6.M0(2131743626, null));
        r3cVar2.addView(bc7Var, j3f.e(-1, 66, 80));
        bc7Var.setOnTabClick(new ip9(rs1Var, (byte) 23));
        rm0 c = tm0Var.c(bc7Var, null, false);
        c.q(s4e.k(aybVar));
        c.T.e = true;
        c.r(bm.M(8.0f));
        c.s(bm.M(16.0f));
        bc7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(bc7Var.getColor());
        textView.setText(ii6.M0(2131743627, null));
        textView.setGravity(17);
        r3cVar2.addView(textView, j3f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        a09 a09Var = new a09(this, (byte) 20);
        WeakHashMap weakHashMap = trc.a;
        lrc.i(r3cVar, a09Var);
    }

    public final void a(boolean z, ic8 ic8Var) {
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
            public final u3c b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                u3c u3cVar = this.b;
                switch (b) {
                    case 0:
                        u3cVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        u3cVar.b.invalidate();
                        u3cVar.c.invalidate();
                        u3cVar.e();
                        return;
                    default:
                        u3cVar.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.e0.addListener(new nx(this, z, ic8Var, (byte) 15));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.e0;
        f73 f73Var = f73.h;
        valueAnimator3.setInterpolator(f73Var);
        this.e0.setDuration(j);
        this.e0.start();
        float f4 = this.E;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final u3c b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                u3c u3cVar = this.b;
                switch (b) {
                    case 0:
                        u3cVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        u3cVar.b.invalidate();
                        u3cVar.c.invalidate();
                        u3cVar.e();
                        return;
                    default:
                        u3cVar.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.f0.addListener(new iaa((byte) 8, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(f73Var);
        this.f0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        yd2 yd2Var;
        kd9 kd9Var;
        if (z && (kd9Var = this.Q) != null && kd9Var.getReactionsWindow() != null && !this.Q.getReactionsWindow().r) {
            this.Q.b();
        } else if (this.b0) {
        } else {
            this.b0 = true;
            this.X = false;
            rs1 rs1Var = this.e;
            rs1Var.j();
            if (rs1Var.getCurrentPosition() == 1) {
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
            a(false, new ic8((byte) 19, this, z2));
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
            r3c r3cVar = this.b;
            if (r3cVar.getWidth() > 0) {
                yd2 yd2Var = this.L;
                if (yd2Var != null) {
                    int[] iArr = new int[2];
                    yd2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    vw5 vw5Var = this.n;
                    this.V = i2 - vw5Var.a;
                    float f = iArr[1] - vw5Var.b;
                    this.W = f;
                    if (!this.a0) {
                        this.a0 = true;
                        this.Y = f;
                        if (this.T != null) {
                            float height = f + this.L.getHeight() + this.T.getHeight();
                            int height2 = r3cVar.getHeight();
                            vw5 vw5Var2 = this.n;
                            if (height > ((height2 - vw5Var2.b) - vw5Var2.d) - bm.M(66.0f)) {
                                int height3 = r3cVar.getHeight();
                                vw5 vw5Var3 = this.n;
                                this.Y = ((((height3 - vw5Var3.b) - vw5Var3.d) - bm.M(66.0f)) - this.L.getHeight()) - this.T.getHeight();
                            }
                        }
                        int e2 = this.J.e2(this.P);
                        this.J.W1(e2);
                        float V1 = this.J.V1(e2);
                        float f2 = this.W;
                        this.Z = f2;
                        float f3 = (int) V1;
                        int height4 = r3cVar.getHeight();
                        vw5 vw5Var4 = this.n;
                        int M = ((height4 - vw5Var4.b) - vw5Var4.d) - bm.M(78.0f);
                        TextView textView = this.f;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = r3cVar.getHeight();
                            vw5 vw5Var5 = this.n;
                            this.Z = ((((height5 - vw5Var5.b) - vw5Var5.d) - bm.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.R != null) {
                            float height6 = this.Z + f3 + viewGroup.getHeight();
                            int height7 = r3cVar.getHeight();
                            vw5 vw5Var6 = this.n;
                            if (height6 > (((height7 - vw5Var6.b) - vw5Var6.d) - bm.M(78.0f)) - textView.getHeight()) {
                                int height8 = r3cVar.getHeight();
                                vw5 vw5Var7 = this.n;
                                this.Z = (((((height8 - vw5Var7.b) - vw5Var7.d) - bm.M(78.0f)) - textView.getHeight()) - i) - this.R.getHeight();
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
        rs1 rs1Var = this.e;
        float positionAnimated = rs1Var.getPositionAnimated();
        int i2 = 0;
        float X1 = bm.X1(positionAnimated, 0, -rs1Var.getWidth());
        float X12 = bm.X1(positionAnimated, rs1Var.getWidth(), 0);
        if (this.X) {
            ViewGroup viewGroup = this.T;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.W;
                this.Y = f5;
                float height = f5 + this.L.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                r3c r3cVar = this.b;
                int height2 = r3cVar.getHeight();
                vw5 vw5Var = this.n;
                if (height > ((height2 - vw5Var.b) - vw5Var.d) - bm.M(66.0f)) {
                    int height3 = r3cVar.getHeight();
                    vw5 vw5Var2 = this.n;
                    this.Y = ((((height3 - vw5Var2.b) - vw5Var2.d) - bm.M(66.0f)) - this.L.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        dr8 dr8Var = this.K;
        float f6 = this.V;
        if (this.c0) {
            f = 1.0f;
        } else {
            f = this.y;
        }
        dr8Var.setTranslationX(bm.U1(f6, 0.0f, f) + X12);
        dr8 dr8Var2 = this.K;
        float f7 = this.W;
        float f8 = this.Y;
        if (this.c0) {
            f2 = 1.0f;
        } else {
            f2 = this.y;
        }
        dr8Var2.setTranslationY(bm.U1(f7, f8, f2));
        ViewGroup viewGroup2 = this.T;
        r3c r3cVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.I;
            dr8 dr8Var3 = this.K;
            if (z) {
                viewGroup2.setTranslationX(((this.K.getPollButtonsLeft() + ((X12 + 0.0f) + dr8Var3.getLeft())) - bm.M(8.0f)) - this.T.getLeft());
            } else {
                float f9 = X12 + 0.0f;
                if (dr8Var3.d3()) {
                    i = bm.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.K.getLeft()) - this.T.getLeft());
            }
            this.U = r3cVar2.getMeasuredWidth() - (this.T.getX() - X12);
            this.T.setTranslationY(((this.K.getY() + this.K.getHeight()) - this.T.getTop()) - r3cVar2.getTop());
            this.T.setAlpha(this.y);
            float U1 = bm.U1(0.75f, 1.0f, this.y);
            this.T.setScaleX(U1);
            this.T.setScaleY(U1);
        }
        s3c s3cVar = this.J;
        float f10 = this.V;
        if (this.c0) {
            f3 = 1.0f;
        } else {
            f3 = this.y;
        }
        s3cVar.setTranslationX(bm.U1(f10, 0.0f, f3) + X1);
        s3c s3cVar2 = this.J;
        float f11 = this.W;
        float f12 = this.Z;
        if (this.c0) {
            f4 = 1.0f;
        } else {
            f4 = this.y;
        }
        s3cVar2.setTranslationY(bm.U1(f11, f12, f4));
        if (this.R != null) {
            int e2 = this.J.e2(this.P);
            this.J.W1(e2);
            float V1 = this.J.V1(e2);
            boolean z2 = this.I;
            ViewGroup viewGroup3 = this.R;
            s3c s3cVar3 = this.J;
            if (z2) {
                viewGroup3.setTranslationX(((this.J.getPollButtonsLeft() + ((X1 + 0.0f) + s3cVar3.getLeft())) - bm.M(8.0f)) - this.R.getLeft());
            } else {
                float f13 = X1 + 0.0f;
                if (s3cVar3.d3()) {
                    i2 = bm.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.J.getLeft()) - this.R.getLeft());
            }
            this.S = r3cVar2.getMeasuredWidth() - (this.R.getX() - X12);
            this.R.setTranslationY(((this.J.getY() + ((int) V1)) - this.R.getTop()) - r3cVar2.getTop());
            this.R.setAlpha(this.y);
            float U12 = bm.U1(0.75f, 1.0f, this.y);
            this.R.setScaleX(U12);
            this.R.setScaleY(U12);
        }
        if (this.c0) {
            this.K.setAlpha(this.y);
            this.J.setAlpha(this.y);
        }
        if (this.Q != null) {
            float max = X12 + Math.max(0.0f, ((this.K.getBoundsLeft() + this.K.getBoundsRight()) / 2.0f) - (this.Q.getWidth() * 0.8f));
            this.Q.setTranslationX(max);
            this.Q.setTranslationY(Math.max(0.0f, ((this.K.getY() - this.Q.getHeight()) + bm.M(22.0f)) - r3cVar2.getTop()));
            this.Q.setAlpha(this.y);
            View windowView = this.Q.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.y);
            }
        }
        TextView textView = this.f;
        textView.setTranslationX(X1);
        textView.setAlpha(this.y);
        bc7 bc7Var = this.h;
        bc7Var.setSelectedTab(positionAnimated);
        bc7Var.setAlpha(this.y);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        r3c r3cVar = this.b;
        setContentView(r3cVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        bm.m(attributes);
        window.setAttributes(attributes);
        r3cVar.setSystemUiVisibility(1284);
        bm.m3(r3cVar, !eyb.I.o());
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        super.show();
        k3a.d(new g9b(this, (byte) 9));
        this.O = true;
        a(true, null);
    }
}
