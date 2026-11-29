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
public final class ex9 extends Dialog {
    public static final int P = 0;
    public ViewGroup E;
    public Drawable F;
    public jm0 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public boolean M;
    public boolean N;
    public ValueAnimator O;
    public final Context a;
    public final wqb b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final g15 h;
    public final lm0 n;
    public float r;
    public final a46 s;
    public final rpa w;
    public bw5 x;
    public FrameLayout y;

    public ex9(Context context, wqb wqbVar) {
        super(context, 2131755352);
        this.K = 1.0f;
        this.L = 1.0f;
        this.N = false;
        this.a = context;
        this.b = wqbVar;
        a46 a46Var = new a46((byte) 18, context, this);
        this.s = a46Var;
        a46Var.setOnClickListener(new uo8(this, (byte) 15));
        rpa rpaVar = new rpa(context, null);
        this.w = rpaVar;
        rpaVar.setClipToPadding(false);
        a46Var.addView(rpaVar, dve.e(-1, -1, 119));
        g15 g15Var = new g15();
        this.h = g15Var;
        lm0 lm0Var = new lm0(g15Var, g15Var, g15Var);
        this.n = lm0Var;
        lm0Var.h = new amc(a46Var);
        lm0Var.i = a46Var;
        dr8 dr8Var = new dr8(this, (byte) 12);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(a46Var, dr8Var);
    }

    public static void d(kfc kfcVar) {
        hm.j2(new kk9(kfcVar, (byte) 2), 15.0f);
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
        ofFloat.addUpdateListener(new o69(this, (byte) 10));
        this.O.addListener(new qx(this, z, runnable, (byte) 11));
        this.O.setInterpolator(r53.h);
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
        a(new dn1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(bw5 bw5Var) {
        int i = brb.E8;
        wqb wqbVar = this.b;
        bw5Var.U(brb.p1(0.06f, brb.v0(i, wqbVar)));
        bw5Var.R(this.n, swd.k(wqbVar), false);
        this.x = bw5Var;
        this.E = bw5Var.A;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.E, dve.c(-2.0f, -2));
        this.w.addView(this.y, dve.c(-2.0f, -2));
    }

    public final void f(defpackage.bd2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ex9.f(bd2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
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
        a46 a46Var = this.s;
        setContentView(a46Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        hm.m(attributes);
        window.setAttributes(attributes);
        a46Var.setSystemUiVisibility(256);
        hm.j3(a46Var, !brb.I.o());
    }

    @Override
    public final void show() {
        if (!hm.K1(getContext())) {
            return;
        }
        super.show();
        d(new tl8(this, (byte) 14));
        a(null, true);
    }
}
