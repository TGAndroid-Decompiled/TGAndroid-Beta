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
public final class k3a extends Dialog {
    public static final int P = 0;
    public ViewGroup E;
    public Drawable F;
    public rm0 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public boolean M;
    public boolean N;
    public ValueAnimator O;
    public final Context a;
    public final ayb b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final i55 h;
    public final tm0 n;
    public float r;
    public final t86 s;
    public final nwa w;
    public t06 x;
    public FrameLayout y;

    public k3a(Context context, ayb aybVar) {
        super(context, 2131755352);
        this.K = 1.0f;
        this.L = 1.0f;
        this.N = false;
        this.a = context;
        this.b = aybVar;
        t86 t86Var = new t86((byte) 18, context, this);
        this.s = t86Var;
        t86Var.setOnClickListener(new qu8(this, (byte) 15));
        nwa nwaVar = new nwa(context, null);
        this.w = nwaVar;
        nwaVar.setClipToPadding(false);
        t86Var.addView(nwaVar, j3f.e(-1, -1, 119));
        i55 i55Var = new i55();
        this.h = i55Var;
        tm0 tm0Var = new tm0(i55Var, i55Var, i55Var);
        this.n = tm0Var;
        tm0Var.h = new itc(t86Var);
        tm0Var.i = t86Var;
        jv8 jv8Var = new jv8(this, (byte) 11);
        WeakHashMap weakHashMap = trc.a;
        lrc.i(t86Var, jv8Var);
    }

    public static void d(smc smcVar) {
        bm.m2(new ip9(smcVar, (byte) 3), 15.0f);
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
        ofFloat.addUpdateListener(new f29(this, (byte) 19));
        this.O.addListener(new nx(this, z, runnable, (byte) 11));
        this.O.setInterpolator(f73.h);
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
        a(new ln1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(t06 t06Var) {
        int i = eyb.y8;
        ayb aybVar = this.b;
        t06Var.W(eyb.p1(0.06f, eyb.u0(i, aybVar)));
        t06Var.T(this.n, s4e.k(aybVar), false);
        this.x = t06Var;
        this.E = t06Var.H;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.E, j3f.c(-2.0f, -2));
        this.w.addView(this.y, j3f.c(-2.0f, -2));
    }

    public final void f(defpackage.yd2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k3a.f(yd2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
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
        t86 t86Var = this.s;
        setContentView(t86Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        bm.m(attributes);
        window.setAttributes(attributes);
        t86Var.setSystemUiVisibility(256);
        bm.m3(t86Var, !eyb.I.o());
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        super.show();
        d(new gr8(this, (byte) 16));
        a(null, true);
    }
}
