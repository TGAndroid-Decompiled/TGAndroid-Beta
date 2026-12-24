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
public final class kec extends Dialog {
    public float H;
    public final gb5 I;
    public final ko0 J;
    public fi7 K;
    public boolean L;
    public iec M;
    public jz8 N;
    public eg2 O;
    public float P;
    public float Q;
    public boolean R;
    public int S;
    public bm9 T;
    public ViewGroup U;
    public float V;
    public ViewGroup W;
    public float X;
    public float Y;
    public float Z;
    public final h8c a;
    public boolean a0;
    public final hec b;
    public float b0;
    public final hec c;
    public float c0;
    public final hec d;
    public boolean d0;
    public final gu1 e;
    public boolean e0;
    public final TextView f;
    public boolean f0;
    public qw1 g0;
    public final ej7 h;
    public ValueAnimator h0;
    public ValueAnimator i0;
    public b36 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public kec(Activity activity, h8c h8cVar) {
        super(activity, 2131755352);
        this.n = b36.e;
        this.P = 0.0f;
        this.Q = 0.0f;
        this.V = -1.0f;
        this.X = -1.0f;
        this.e0 = false;
        this.a = h8cVar;
        hec hecVar = new hec(this, activity, (byte) 0);
        this.b = hecVar;
        hecVar.setOnClickListener(new rxa(this, (byte) 25));
        gb5 gb5Var = new gb5();
        this.I = gb5Var;
        ko0 ko0Var = new ko0(gb5Var, gb5Var, gb5Var);
        this.J = ko0Var;
        ko0Var.h = new c6d(hecVar);
        ko0Var.i = hecVar;
        hec hecVar2 = new hec(this, activity, (byte) 1);
        this.c = hecVar2;
        hecVar2.setClipToPadding(false);
        hecVar.addView(hecVar2, mgf.e(-1, -1, 119));
        gu1 gu1Var = new gu1((byte) 9, activity, this);
        this.e = gu1Var;
        gu1Var.setAdapter(new aq0((byte) 8, activity, this));
        hecVar2.addView(gu1Var, mgf.e(-1, -1, 119));
        hec hecVar3 = new hec(this, activity, (byte) 2);
        this.d = hecVar3;
        hecVar2.addView(hecVar3, mgf.e(-1, -1, 119));
        ej7 ej7Var = new ej7(activity, h8cVar);
        this.h = ej7Var;
        ej7Var.a(0, xo6.M0(2131743513, null));
        ej7Var.a(1, xo6.M0(2131743514, null));
        hecVar2.addView(ej7Var, mgf.e(-1, 66, 80));
        ej7Var.setOnTabClick(new fz9(gu1Var, (byte) 25));
        io0 c = ko0Var.c(ej7Var, null, false);
        c.q(fie.k(h8cVar));
        c.V.e = true;
        c.r(cn.M(8.0f));
        c.s(cn.M(16.0f));
        ej7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(ej7Var.getColor());
        textView.setText(xo6.M0(2131743515, null));
        textView.setGravity(17);
        hecVar2.addView(textView, mgf.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        r39 r39Var = new r39(this, (byte) 21);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(hecVar, r39Var);
    }

    public final void a(boolean z, ad8 ad8Var) {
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
            public final kec b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b = r2;
                kec kecVar = this.b;
                switch (b) {
                    case 0:
                        kecVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        kecVar.b.invalidate();
                        kecVar.c.invalidate();
                        kecVar.e();
                        return;
                    default:
                        kecVar.H = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.h0.addListener(new qy(this, z, ad8Var, (byte) 15));
        if (!z) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.h0;
        m93 m93Var = m93.h;
        valueAnimator3.setInterpolator(m93Var);
        this.h0.setDuration(j);
        this.h0.start();
        float f4 = this.H;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.i0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final kec b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                kec kecVar = this.b;
                switch (b) {
                    case 0:
                        kecVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        kecVar.b.invalidate();
                        kecVar.c.invalidate();
                        kecVar.e();
                        return;
                    default:
                        kecVar.H = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        return;
                }
            }
        });
        this.i0.addListener(new kua((byte) 7, this, z));
        this.i0.setDuration(((float) j) * 1.5f);
        this.i0.setInterpolator(m93Var);
        this.i0.start();
    }

    public final void b(boolean z) {
        boolean z2;
        eg2 eg2Var;
        bm9 bm9Var;
        if (z && (bm9Var = this.T) != null && bm9Var.getReactionsWindow() != null && !this.T.getReactionsWindow().r) {
            this.T.b();
        } else if (this.e0) {
        } else {
            this.e0 = true;
            this.a0 = false;
            gu1 gu1Var = this.e;
            gu1Var.j();
            if (gu1Var.getCurrentPosition() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2 && (eg2Var = this.O) != null) {
                    eg2Var.setVisibility(4);
                    this.O.invalidate();
                }
            } else {
                eg2 eg2Var2 = this.O;
                if (eg2Var2 != null) {
                    eg2Var2.setVisibility(0);
                    eg2 eg2Var3 = this.O;
                    eg2Var3.i6 = -1;
                    eg2Var3.invalidate();
                }
            }
            this.f0 = !z;
            d();
            a(false, new ad8((byte) 19, this, z2));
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
            hec hecVar = this.b;
            if (hecVar.getWidth() > 0) {
                eg2 eg2Var = this.O;
                if (eg2Var != null) {
                    int[] iArr = new int[2];
                    eg2Var.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    b36 b36Var = this.n;
                    this.Y = i2 - b36Var.a;
                    float f = iArr[1] - b36Var.b;
                    this.Z = f;
                    if (!this.d0) {
                        this.d0 = true;
                        this.b0 = f;
                        if (this.W != null) {
                            float height = f + this.O.getHeight() + this.W.getHeight();
                            int height2 = hecVar.getHeight();
                            b36 b36Var2 = this.n;
                            if (height > ((height2 - b36Var2.b) - b36Var2.d) - cn.M(66.0f)) {
                                int height3 = hecVar.getHeight();
                                b36 b36Var3 = this.n;
                                this.b0 = ((((height3 - b36Var3.b) - b36Var3.d) - cn.M(66.0f)) - this.O.getHeight()) - this.W.getHeight();
                            }
                        }
                        int i22 = this.M.i2(this.S);
                        this.M.a2(i22);
                        float Z1 = this.M.Z1(i22);
                        float f2 = this.Z;
                        this.c0 = f2;
                        float f3 = (int) Z1;
                        int height4 = hecVar.getHeight();
                        b36 b36Var4 = this.n;
                        int M = ((height4 - b36Var4.b) - b36Var4.d) - cn.M(78.0f);
                        TextView textView = this.f;
                        if (f2 + f3 > M - textView.getHeight()) {
                            int height5 = hecVar.getHeight();
                            b36 b36Var5 = this.n;
                            this.c0 = ((((height5 - b36Var5.b) - b36Var5.d) - cn.M(78.0f)) - textView.getHeight()) - i;
                        }
                        if (this.U != null) {
                            float height6 = this.c0 + f3 + viewGroup.getHeight();
                            int height7 = hecVar.getHeight();
                            b36 b36Var6 = this.n;
                            if (height6 > (((height7 - b36Var6.b) - b36Var6.d) - cn.M(78.0f)) - textView.getHeight()) {
                                int height8 = hecVar.getHeight();
                                b36 b36Var7 = this.n;
                                this.c0 = (((((height8 - b36Var7.b) - b36Var7.d) - cn.M(78.0f)) - textView.getHeight()) - i) - this.U.getHeight();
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
        gu1 gu1Var = this.e;
        float positionAnimated = gu1Var.getPositionAnimated();
        int i2 = 0;
        float Y1 = cn.Y1(positionAnimated, 0, -gu1Var.getWidth());
        float Y12 = cn.Y1(positionAnimated, gu1Var.getWidth(), 0);
        if (this.a0) {
            ViewGroup viewGroup = this.W;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f5 = this.Z;
                this.b0 = f5;
                float height = f5 + this.O.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                hec hecVar = this.b;
                int height2 = hecVar.getHeight();
                b36 b36Var = this.n;
                if (height > ((height2 - b36Var.b) - b36Var.d) - cn.M(66.0f)) {
                    int height3 = hecVar.getHeight();
                    b36 b36Var2 = this.n;
                    this.b0 = ((((height3 - b36Var2.b) - b36Var2.d) - cn.M(66.0f)) - this.O.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        jz8 jz8Var = this.N;
        float f6 = this.Y;
        if (this.f0) {
            f = 1.0f;
        } else {
            f = this.y;
        }
        jz8Var.setTranslationX(cn.V1(f6, 0.0f, f) + Y12);
        jz8 jz8Var2 = this.N;
        float f7 = this.Z;
        float f8 = this.b0;
        if (this.f0) {
            f2 = 1.0f;
        } else {
            f2 = this.y;
        }
        jz8Var2.setTranslationY(cn.V1(f7, f8, f2));
        ViewGroup viewGroup2 = this.W;
        hec hecVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.L;
            jz8 jz8Var3 = this.N;
            if (z) {
                viewGroup2.setTranslationX(((this.N.getPollButtonsLeft() + ((Y12 + 0.0f) + jz8Var3.getLeft())) - cn.M(8.0f)) - this.W.getLeft());
            } else {
                float f9 = Y12 + 0.0f;
                if (jz8Var3.n3()) {
                    i = cn.M(48.0f);
                } else {
                    i = 0;
                }
                viewGroup2.setTranslationX(((f9 + i) + this.N.getLeft()) - this.W.getLeft());
            }
            this.X = hecVar2.getMeasuredWidth() - (this.W.getX() - Y12);
            this.W.setTranslationY(((this.N.getY() + this.N.getHeight()) - this.W.getTop()) - hecVar2.getTop());
            this.W.setAlpha(this.y);
            float V1 = cn.V1(0.75f, 1.0f, this.y);
            this.W.setScaleX(V1);
            this.W.setScaleY(V1);
        }
        iec iecVar = this.M;
        float f10 = this.Y;
        if (this.f0) {
            f3 = 1.0f;
        } else {
            f3 = this.y;
        }
        iecVar.setTranslationX(cn.V1(f10, 0.0f, f3) + Y1);
        iec iecVar2 = this.M;
        float f11 = this.Z;
        float f12 = this.c0;
        if (this.f0) {
            f4 = 1.0f;
        } else {
            f4 = this.y;
        }
        iecVar2.setTranslationY(cn.V1(f11, f12, f4));
        if (this.U != null) {
            int i22 = this.M.i2(this.S);
            this.M.a2(i22);
            float Z1 = this.M.Z1(i22);
            boolean z2 = this.L;
            ViewGroup viewGroup3 = this.U;
            iec iecVar3 = this.M;
            if (z2) {
                viewGroup3.setTranslationX(((this.M.getPollButtonsLeft() + ((Y1 + 0.0f) + iecVar3.getLeft())) - cn.M(8.0f)) - this.U.getLeft());
            } else {
                float f13 = Y1 + 0.0f;
                if (iecVar3.n3()) {
                    i2 = cn.M(48.0f);
                }
                viewGroup3.setTranslationX(((f13 + i2) + this.M.getLeft()) - this.U.getLeft());
            }
            this.V = hecVar2.getMeasuredWidth() - (this.U.getX() - Y12);
            this.U.setTranslationY(((this.M.getY() + ((int) Z1)) - this.U.getTop()) - hecVar2.getTop());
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
            this.T.setTranslationY(Math.max(0.0f, ((this.N.getY() - this.T.getHeight()) + cn.M(22.0f)) - hecVar2.getTop()));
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
        ej7 ej7Var = this.h;
        ej7Var.setSelectedTab(positionAnimated);
        ej7Var.setAlpha(this.y);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        hec hecVar = this.b;
        setContentView(hecVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 48;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        cn.m(attributes);
        window.setAttributes(attributes);
        hecVar.setSystemUiVisibility(1284);
        cn.n3(hecVar, !l8c.I.o());
    }

    @Override
    public final void show() {
        if (!cn.O1(getContext())) {
            return;
        }
        super.show();
        qca.d(new zib(this, (byte) 9));
        this.R = true;
        a(true, null);
    }
}
