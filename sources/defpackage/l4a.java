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
public final class l4a extends Dialog {
    public static final int S = 0;
    public ViewGroup H;
    public Drawable I;
    public in0 J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public boolean P;
    public boolean Q;
    public ValueAnimator R;
    public final Context a;
    public final ule b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final z65 h;
    public final kn0 n;
    public float r;
    public final tx5 s;
    public final uwa w;
    public h16 x;
    public FrameLayout y;

    public l4a(Context context, ule uleVar) {
        super(context, 2131755352);
        this.N = 1.0f;
        this.O = 1.0f;
        this.Q = false;
        this.a = context;
        this.b = uleVar;
        tx5 tx5Var = new tx5((byte) 21, context, this);
        this.s = tx5Var;
        tx5Var.setOnClickListener(new xs8(this, (byte) 18));
        uwa uwaVar = new uwa(context, null);
        this.w = uwaVar;
        uwaVar.setClipToPadding(false);
        tx5Var.addView(uwaVar, euh.e(-1, -1, 119));
        z65 z65Var = new z65();
        this.h = z65Var;
        kn0 kn0Var = new kn0(z65Var, z65Var, z65Var);
        this.n = kn0Var;
        kn0Var.h = new tjf(tx5Var);
        kn0Var.i = tx5Var;
        hj8 hj8Var = new hj8(this, (byte) 13);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(tx5Var, hj8Var);
    }

    public static void d(nbf nbfVar) {
        nm.n2(new fq9(nbfVar, (byte) 3), 15.0f);
    }

    public final void a(Runnable runnable, boolean z) {
        float f;
        ValueAnimator valueAnimator = this.R;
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
        this.R = ofFloat;
        ofFloat.addUpdateListener(new h09(this, (byte) 22));
        this.R.addListener(new yx(this, z, runnable, (byte) 11));
        this.R.setInterpolator(i63.h);
        this.R.setDuration(350L);
        this.R.start();
    }

    public final void b() {
        super.dismiss();
    }

    public final void c() {
        super.dismiss();
    }

    @Override
    public final void dismiss() {
        if (this.Q) {
            return;
        }
        this.Q = true;
        a(new pn1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(h16 h16Var) {
        int i = yle.y8;
        ule uleVar = this.b;
        h16Var.W(yle.q1(0.06f, yle.u0(i, uleVar)));
        h16Var.T(this.n, awg.k(uleVar), false);
        this.x = h16Var;
        this.H = h16Var.H;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.H, euh.c(-2.0f, -2));
        this.w.addView(this.y, euh.c(-2.0f, -2));
    }

    public final void f(defpackage.pd2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l4a.f(pd2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
    }

    @Override
    public final boolean isShowing() {
        return !this.Q;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        tx5 tx5Var = this.s;
        setContentView(tx5Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        nm.m(attributes);
        window.setAttributes(attributes);
        tx5Var.setSystemUiVisibility(256);
        nm.o3(tx5Var, !yle.I.o());
    }

    @Override
    public final void show() {
        if (!nm.O1(getContext())) {
            return;
        }
        super.show();
        d(new ps8(this, (byte) 16));
        a(null, true);
    }
}
