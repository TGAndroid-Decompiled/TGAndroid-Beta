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
public final class t1c extends Dialog {
    public float E;
    public final r45 F;
    public final tm0 G;
    public ca7 H;
    public boolean I;
    public r1c J;
    public zp8 K;
    public td2 L;
    public float M;
    public float N;
    public boolean O;
    public int P;
    public ec9 Q;
    public ViewGroup R;
    public float S;
    public ViewGroup T;
    public float U;
    public float V;
    public float W;
    public boolean X;
    public float Y;
    public float Z;
    public final ewb a;
    public boolean a0;
    public final q1c b;
    public boolean b0;
    public final q1c c;
    public boolean c0;
    public final q1c d;
    public av1 d0;
    public final rs1 e;
    public ValueAnimator e0;
    public final TextView f;
    public ValueAnimator f0;
    public final cb7 h;
    public xv5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public t1c(Activity activity, ewb ewbVar) {
        super(activity, 2131755352);
        this.n = xv5.e;
        this.M = 0.0f;
        this.N = 0.0f;
        this.S = -1.0f;
        this.U = -1.0f;
        this.b0 = false;
        this.a = ewbVar;
        q1c q1cVar = new q1c(this, activity, (byte) 0);
        this.b = q1cVar;
        q1cVar.setOnClickListener(new opa(this, (byte) 24));
        r45 r45Var = new r45();
        this.F = r45Var;
        tm0 tm0Var = new tm0(r45Var, r45Var, r45Var);
        this.G = tm0Var;
        tm0Var.h = new frc(q1cVar);
        tm0Var.i = q1cVar;
        q1c q1cVar2 = new q1c(this, activity, (byte) 1);
        this.c = q1cVar2;
        q1cVar2.setClipToPadding(false);
        q1cVar.addView(q1cVar2, b1f.e(-1, -1, 119));
        rs1 rs1Var = new rs1((byte) 9, activity, this);
        this.e = rs1Var;
        rs1Var.setAdapter(new ko0((byte) 8, activity, this));
        q1cVar2.addView(rs1Var, b1f.e(-1, -1, 119));
        q1c q1cVar3 = new q1c(this, activity, (byte) 2);
        this.d = q1cVar3;
        q1cVar2.addView(q1cVar3, b1f.e(-1, -1, 119));
        cb7 cb7Var = new cb7(activity, ewbVar);
        this.h = cb7Var;
        cb7Var.a(0, jh6.M0(2131743641, null));
        cb7Var.a(1, jh6.M0(2131743642, null));
        q1cVar2.addView(cb7Var, b1f.e(-1, 66, 80));
        cb7Var.setOnTabClick(new ox9(rs1Var, (byte) 21));
        rm0 c = tm0Var.c(cb7Var, null, false);
        c.q(o2e.k(ewbVar));
        c.T.e = true;
        c.r(am.M(8.0f));
        c.s(am.M(16.0f));
        cb7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(cb7Var.getColor());
        textView.setText(jh6.M0(2131743643, null));
        textView.setGravity(17);
        q1cVar2.addView(textView, b1f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        q79 q79Var = new q79(this, (byte) 21);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(q1cVar, q79Var);
    }

    public final void a(boolean z, cb8 cb8Var) {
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
            public final t1c b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                t1c t1cVar = this.b;
                switch (b) {
                    case 0:
                        t1cVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        t1cVar.b.invalidate();
                        t1cVar.c.invalidate();
                        t1cVar.e();
                        return;
                    default:
                        t1cVar.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.e0.addListener(new mx(this, z, cb8Var, (byte) 15));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.e0;
        r63 r63Var = r63.h;
        valueAnimator3.setInterpolator(r63Var);
        this.e0.setDuration(j);
        this.e0.start();
        float f4 = this.E;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final t1c b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                t1c t1cVar = this.b;
                switch (b) {
                    case 0:
                        t1cVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        t1cVar.b.invalidate();
                        t1cVar.c.invalidate();
                        t1cVar.e();
                        return;
                    default:
                        t1cVar.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.f0.addListener(new z8a((byte) 8, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(r63Var);
        this.f0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        td2 td2Var;
        ec9 ec9Var;
        if (z && (ec9Var = this.Q) != null && ec9Var.getReactionsWindow() != null && !this.Q.getReactionsWindow().r) {
            this.Q.b();
        } else if (this.b0) {
        } else {
            this.b0 = true;
            this.X = false;
            rs1 rs1Var = this.e;
            rs1Var.h();
            if (rs1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (td2Var = this.L) != null) {
                    td2Var.setVisibility(4);
                    this.L.invalidate();
                }
            } else {
                td2 td2Var2 = this.L;
                if (td2Var2 != null) {
                    td2Var2.setVisibility(0);
                    td2 td2Var3 = this.L;
                    td2Var3.e6 = -1;
                    td2Var3.invalidate();
                }
            }
            this.c0 = !z;
            d();
            a(false, new cb8((byte) 19, this, z2));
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
            q1c q1cVar = this.b;
            if (q1cVar.getWidth() > 0) {
                td2 td2Var = this.L;
                if (td2Var != null) {
                    int[] iArr = new int[2];
                    td2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    xv5 xv5Var = this.n;
                    this.V = i2 - xv5Var.a;
                    float f = iArr[1] - xv5Var.b;
                    this.W = f;
                    if (!this.a0) {
                        this.a0 = true;
                        this.Y = f;
                        if (this.T != null) {
                            float height = f + this.L.getHeight() + this.T.getHeight();
                            int height2 = q1cVar.getHeight();
                            xv5 xv5Var2 = this.n;
                            if (height > ((height2 - xv5Var2.b) - xv5Var2.d) - am.M(66.0f)) {
                                int height3 = q1cVar.getHeight();
                                xv5 xv5Var3 = this.n;
                                this.Y = ((((height3 - xv5Var3.b) - xv5Var3.d) - am.M(66.0f)) - this.L.getHeight()) - this.T.getHeight();
                            }
                        }
                        int g2 = this.J.g2(this.P);
                        this.J.Z1(g2);
                        float Y1 = this.J.Y1(g2);
                        float f2 = this.W;
                        this.Z = f2;
                        float f3 = (int) Y1;
                        int height4 = q1cVar.getHeight();
                        xv5 xv5Var4 = this.n;
                        int M = ((height4 - xv5Var4.b) - xv5Var4.d) - am.M(78.0f);
                        TextView textView = this.f;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = q1cVar.getHeight();
                            xv5 xv5Var5 = this.n;
                            this.Z = ((((height5 - xv5Var5.b) - xv5Var5.d) - am.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.R != null) {
                            float height6 = this.Z + f3 + viewGroup.getHeight();
                            int height7 = q1cVar.getHeight();
                            xv5 xv5Var6 = this.n;
                            if (height6 > (((height7 - xv5Var6.b) - xv5Var6.d) - am.M(78.0f)) - textView.getHeight()) {
                                int height8 = q1cVar.getHeight();
                                xv5 xv5Var7 = this.n;
                                this.Z = (((((height8 - xv5Var7.b) - xv5Var7.d) - am.M(78.0f)) - textView.getHeight()) - i) - this.R.getHeight();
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
        float X1 = am.X1(positionAnimated, 0, -rs1Var.getWidth());
        float X12 = am.X1(positionAnimated, rs1Var.getWidth(), 0);
        if (this.X) {
            ViewGroup viewGroup = this.T;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.W;
                this.Y = f5;
                float height = f5 + this.L.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                q1c q1cVar = this.b;
                int height2 = q1cVar.getHeight();
                xv5 xv5Var = this.n;
                if (height > ((height2 - xv5Var.b) - xv5Var.d) - am.M(66.0f)) {
                    int height3 = q1cVar.getHeight();
                    xv5 xv5Var2 = this.n;
                    this.Y = ((((height3 - xv5Var2.b) - xv5Var2.d) - am.M(66.0f)) - this.L.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        zp8 zp8Var = this.K;
        float f6 = this.V;
        if (this.c0) {
            f = 1.0f;
        } else {
            f = this.y;
        }
        zp8Var.setTranslationX(am.U1(f6, 0.0f, f) + X12);
        zp8 zp8Var2 = this.K;
        float f7 = this.W;
        float f8 = this.Y;
        if (this.c0) {
            f2 = 1.0f;
        } else {
            f2 = this.y;
        }
        zp8Var2.setTranslationY(am.U1(f7, f8, f2));
        ViewGroup viewGroup2 = this.T;
        q1c q1cVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.I;
            zp8 zp8Var3 = this.K;
            if (z) {
                viewGroup2.setTranslationX(((this.K.getPollButtonsLeft() + ((X12 + 0.0f) + zp8Var3.getLeft())) - am.M(8.0f)) - this.T.getLeft());
            } else {
                float f9 = X12 + 0.0f;
                if (zp8Var3.d3()) {
                    i = am.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.K.getLeft()) - this.T.getLeft());
            }
            this.U = q1cVar2.getMeasuredWidth() - (this.T.getX() - X12);
            this.T.setTranslationY(((this.K.getY() + this.K.getHeight()) - this.T.getTop()) - q1cVar2.getTop());
            this.T.setAlpha(this.y);
            float U1 = am.U1(0.75f, 1.0f, this.y);
            this.T.setScaleX(U1);
            this.T.setScaleY(U1);
        }
        r1c r1cVar = this.J;
        float f10 = this.V;
        if (this.c0) {
            f3 = 1.0f;
        } else {
            f3 = this.y;
        }
        r1cVar.setTranslationX(am.U1(f10, 0.0f, f3) + X1);
        r1c r1cVar2 = this.J;
        float f11 = this.W;
        float f12 = this.Z;
        if (this.c0) {
            f4 = 1.0f;
        } else {
            f4 = this.y;
        }
        r1cVar2.setTranslationY(am.U1(f11, f12, f4));
        if (this.R != null) {
            int g2 = this.J.g2(this.P);
            this.J.Z1(g2);
            float Y1 = this.J.Y1(g2);
            boolean z2 = this.I;
            ViewGroup viewGroup3 = this.R;
            r1c r1cVar3 = this.J;
            if (z2) {
                viewGroup3.setTranslationX(((this.J.getPollButtonsLeft() + ((X1 + 0.0f) + r1cVar3.getLeft())) - am.M(8.0f)) - this.R.getLeft());
            } else {
                float f13 = X1 + 0.0f;
                if (r1cVar3.d3()) {
                    i2 = am.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.J.getLeft()) - this.R.getLeft());
            }
            this.S = q1cVar2.getMeasuredWidth() - (this.R.getX() - X12);
            this.R.setTranslationY(((this.J.getY() + ((int) Y1)) - this.R.getTop()) - q1cVar2.getTop());
            this.R.setAlpha(this.y);
            float U12 = am.U1(0.75f, 1.0f, this.y);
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
            this.Q.setTranslationY(Math.max(0.0f, ((this.K.getY() - this.Q.getHeight()) + am.M(22.0f)) - q1cVar2.getTop()));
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
        cb7 cb7Var = this.h;
        cb7Var.setSelectedTab(positionAnimated);
        cb7Var.setAlpha(this.y);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        q1c q1cVar = this.b;
        setContentView(q1cVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        am.m(attributes);
        window.setAttributes(attributes);
        q1cVar.setSystemUiVisibility(1284);
        am.m3(q1cVar, !jwb.I.o());
    }

    @Override
    public final void show() {
        if (!am.N1(getContext())) {
            return;
        }
        super.show();
        a2a.d(new p7b(this, (byte) 9));
        this.O = true;
        a(true, null);
    }
}
