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
public final class d1a extends Dialog {
    public static final int P = 0;
    public ViewGroup E;
    public Drawable F;
    public hm0 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public boolean M;
    public boolean N;
    public ValueAnimator O;
    public final Context a;
    public final hvb b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final g35 h;
    public final jm0 n;
    public float r;
    public final k66 s;
    public final bua w;
    public ny5 x;
    public FrameLayout y;

    public d1a(Context context, hvb hvbVar) {
        super(context, 2131755352);
        this.K = 1.0f;
        this.L = 1.0f;
        this.N = false;
        this.a = context;
        this.b = hvbVar;
        k66 k66Var = new k66((byte) 18, context, this);
        this.s = k66Var;
        k66Var.setOnClickListener(new au8(this, (byte) 13));
        bua buaVar = new bua(context, null);
        this.w = buaVar;
        buaVar.setClipToPadding(false);
        k66Var.addView(buaVar, j0f.e(-1, -1, 119));
        g35 g35Var = new g35();
        this.h = g35Var;
        jm0 jm0Var = new jm0(g35Var, g35Var, g35Var);
        this.n = jm0Var;
        jm0Var.h = new pqc(k66Var);
        jm0Var.i = k66Var;
        vp8 vp8Var = new vp8(this, (byte) 13);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(k66Var, vp8Var);
    }

    public static void d(yjc yjcVar) {
        pl.l2(new pw9(yjcVar, (byte) 1), 15.0f);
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
        ofFloat.addUpdateListener(new e49(this, (byte) 16));
        this.O.addListener(new dx(this, z, runnable, (byte) 11));
        this.O.setInterpolator(j63.h);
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
        a(new en1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(ny5 ny5Var) {
        int i = lvb.E8;
        hvb hvbVar = this.b;
        ny5Var.W(lvb.p1(0.06f, lvb.v0(i, hvbVar)));
        ny5Var.T(this.n, x1e.k(hvbVar), false);
        this.x = ny5Var;
        this.E = ny5Var.G;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.E, j0f.c(-2.0f, -2));
        this.w.addView(this.y, j0f.c(-2.0f, -2));
    }

    public final void f(defpackage.ld2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d1a.f(ld2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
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
        k66 k66Var = this.s;
        setContentView(k66Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        pl.m(attributes);
        window.setAttributes(attributes);
        k66Var.setSystemUiVisibility(256);
        pl.l3(k66Var, !lvb.I.o());
    }

    @Override
    public final void show() {
        if (!pl.M1(getContext())) {
            return;
        }
        super.show();
        d(new zo8(this, (byte) 16));
        a(null, true);
    }
}
