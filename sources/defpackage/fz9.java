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
public final class fz9 extends Dialog {
    public static final int P = 0;
    public ViewGroup E;
    public Drawable F;
    public ul0 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public boolean M;
    public boolean N;
    public ValueAnimator O;
    public final Context a;
    public final ysb b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final d25 h;
    public final wl0 n;
    public float r;
    public final g56 s;
    public final vra w;
    public ix5 x;
    public FrameLayout y;

    public fz9(Context context, ysb ysbVar) {
        super(context, 2131755352);
        this.K = 1.0f;
        this.L = 1.0f;
        this.N = false;
        this.a = context;
        this.b = ysbVar;
        g56 g56Var = new g56((byte) 18, context, this);
        this.s = g56Var;
        g56Var.setOnClickListener(new gs8(this, (byte) 12));
        vra vraVar = new vra(context, null);
        this.w = vraVar;
        vraVar.setClipToPadding(false);
        g56Var.addView(vraVar, uxe.e(-1, -1, 119));
        d25 d25Var = new d25();
        this.h = d25Var;
        wl0 wl0Var = new wl0(d25Var, d25Var, d25Var);
        this.n = wl0Var;
        wl0Var.h = new aoc(g56Var);
        wl0Var.i = g56Var;
        ic9 ic9Var = new ic9(this, (byte) 7);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(g56Var, ic9Var);
    }

    public static void d(lhc lhcVar) {
        gl.k2(new km9(lhcVar, (byte) 2), 15.0f);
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
        ofFloat.addUpdateListener(new w79(this, (byte) 12));
        this.O.addListener(new pw(this, z, runnable, (byte) 11));
        this.O.setInterpolator(q53.h);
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
        a(new rm1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(ix5 ix5Var) {
        int i = ctb.E8;
        ysb ysbVar = this.b;
        ix5Var.W(ctb.p1(0.06f, ctb.v0(i, ysbVar)));
        ix5Var.T(this.n, hzd.k(ysbVar), false);
        this.x = ix5Var;
        this.E = ix5Var.F;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.E, uxe.c(-2.0f, -2));
        this.w.addView(this.y, uxe.c(-2.0f, -2));
    }

    public final void f(defpackage.yc2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fz9.f(yc2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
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
        g56 g56Var = this.s;
        setContentView(g56Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        gl.m(attributes);
        window.setAttributes(attributes);
        g56Var.setSystemUiVisibility(256);
        gl.k3(g56Var, !ctb.I.o());
    }

    @Override
    public final void show() {
        if (!gl.L1(getContext())) {
            return;
        }
        super.show();
        d(new bn8(this, (byte) 15));
        a(null, true);
    }
}
