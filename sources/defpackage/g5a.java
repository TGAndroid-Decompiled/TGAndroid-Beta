package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
public final class g5a extends Dialog {
    public static final int P = 0;
    public ViewGroup E;
    public Drawable F;
    public qm0 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public boolean M;
    public boolean N;
    public ValueAnimator O;
    public final Context a;
    public final k0c b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final t55 h;
    public final sm0 n;
    public float r;
    public final bm6 s;
    public final oya w;
    public g16 x;
    public FrameLayout y;

    public g5a(Context context, k0c k0cVar) {
        super(context, 2131755352);
        this.K = 1.0f;
        this.L = 1.0f;
        this.N = false;
        this.a = context;
        this.b = k0cVar;
        bm6 bm6Var = new bm6((byte) 17, context, this);
        this.s = bm6Var;
        bm6Var.setOnClickListener(new aw8(this, (byte) 16));
        oya oyaVar = new oya(context, null);
        this.w = oyaVar;
        oyaVar.setClipToPadding(false);
        bm6Var.addView(oyaVar, n6f.e(-1, -1, 119));
        t55 t55Var = new t55();
        this.h = t55Var;
        sm0 sm0Var = new sm0(t55Var, t55Var, t55Var);
        this.n = sm0Var;
        sm0Var.h = new rwc(bm6Var);
        sm0Var.i = bm6Var;
        hm8 hm8Var = new hm8(this, (byte) 14);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(bm6Var, hm8Var);
    }

    public static void d(vpc vpcVar) {
        bm.n2(new gr9(vpcVar, (byte) 3), 15.0f);
    }

    public final void a(Runnable runnable, boolean z) {
        float f;
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.r;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.O = ofFloat;
        ofFloat.addUpdateListener(new s39(this, (byte) 19));
        this.O.addListener(new nx(this, z, runnable, (byte) 11));
        this.O.setInterpolator(a73.h);
        this.O.setDuration(350L);
        this.O.start();
    }

    public final void b() {
        super.dismiss();
    }

    public final void c() {
        super.dismiss();
    }

    @Override
    public final void dismiss() {
        if (this.N) {
            return;
        }
        this.N = true;
        a(new in1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(g16 g16Var) {
        int i = p0c.y8;
        k0c k0cVar = this.b;
        g16Var.W(p0c.p1(0.06f, p0c.u0(i, k0cVar)));
        g16Var.T(this.n, v7e.k(k0cVar), false);
        this.x = g16Var;
        this.E = g16Var.H;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.E, n6f.c(-2.0f, -2));
        this.w.addView(this.y, n6f.c(-2.0f, -2));
    }

    public final void f(defpackage.yd2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g5a.f(yd2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
    }

    @Override
    public final boolean isShowing() {
        return !this.N;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        bm6 bm6Var = this.s;
        setContentView(bm6Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        bm.m(attributes);
        window.setAttributes(attributes);
        bm6Var.setSystemUiVisibility(256);
        bm.n3(bm6Var, !p0c.I.o());
    }

    @Override
    public final void show() {
        if (!bm.O1(getContext())) {
            return;
        }
        super.show();
        d(new ys8(this, (byte) 16));
        a(null, true);
    }
}
