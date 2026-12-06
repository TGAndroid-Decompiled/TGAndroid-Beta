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
public final class o1a extends Dialog {
    public static final int P = 0;
    public ViewGroup E;
    public Drawable F;
    public lm0 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public boolean M;
    public boolean N;
    public ValueAnimator O;
    public final Context a;
    public final nvb b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final m35 h;
    public final nm0 n;
    public float r;
    public final p66 s;
    public final kua w;
    public sy5 x;
    public FrameLayout y;

    public o1a(Context context, nvb nvbVar) {
        super(context, 2131755352);
        this.K = 1.0f;
        this.L = 1.0f;
        this.N = false;
        this.a = context;
        this.b = nvbVar;
        p66 p66Var = new p66((byte) 18, context, this);
        this.s = p66Var;
        p66Var.setOnClickListener(new gu8(this, (byte) 13));
        kua kuaVar = new kua(context, null);
        this.w = kuaVar;
        kuaVar.setClipToPadding(false);
        p66Var.addView(kuaVar, n0f.e(-1, -1, 119));
        m35 m35Var = new m35();
        this.h = m35Var;
        nm0 nm0Var = new nm0(m35Var, m35Var, m35Var);
        this.n = nm0Var;
        nm0Var.h = new wqc(p66Var);
        nm0Var.i = p66Var;
        cp8 cp8Var = new cp8(this, (byte) 12);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(p66Var, cp8Var);
    }

    public static void d(fkc fkcVar) {
        ul.l2(new ax9(fkcVar, (byte) 1), 15.0f);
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
        ofFloat.addUpdateListener(new n49(this, (byte) 16));
        this.O.addListener(new ix(this, z, runnable, (byte) 11));
        this.O.setInterpolator(n63.h);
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
        a(new kn1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(sy5 sy5Var) {
        int i = svb.E8;
        nvb nvbVar = this.b;
        sy5Var.W(svb.r1(0.06f, svb.w0(i, nvbVar)));
        sy5Var.T(this.n, c2e.k(nvbVar), false);
        this.x = sy5Var;
        this.E = sy5Var.H;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.E, n0f.c(-2.0f, -2));
        this.w.addView(this.y, n0f.c(-2.0f, -2));
    }

    public final void f(defpackage.qd2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o1a.f(qd2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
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
        p66 p66Var = this.s;
        setContentView(p66Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        ul.m(attributes);
        window.setAttributes(attributes);
        p66Var.setSystemUiVisibility(256);
        ul.l3(p66Var, !svb.I.o());
    }

    @Override
    public final void show() {
        if (!ul.M1(getContext())) {
            return;
        }
        super.show();
        d(new hp8(this, (byte) 16));
        a(null, true);
    }
}
