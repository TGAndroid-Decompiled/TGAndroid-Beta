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
public final class m3a extends Dialog {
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
    public final cyb b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final k55 h;
    public final tm0 n;
    public float r;
    public final v86 s;
    public final pwa w;
    public v06 x;
    public FrameLayout y;

    public m3a(Context context, cyb cybVar) {
        super(context, 2131755352);
        this.K = 1.0f;
        this.L = 1.0f;
        this.N = false;
        this.a = context;
        this.b = cybVar;
        v86 v86Var = new v86((byte) 18, context, this);
        this.s = v86Var;
        v86Var.setOnClickListener(new su8(this, (byte) 15));
        pwa pwaVar = new pwa(context, null);
        this.w = pwaVar;
        pwaVar.setClipToPadding(false);
        v86Var.addView(pwaVar, l3f.e(-1, -1, 119));
        k55 k55Var = new k55();
        this.h = k55Var;
        tm0 tm0Var = new tm0(k55Var, k55Var, k55Var);
        this.n = tm0Var;
        tm0Var.h = new ktc(v86Var);
        tm0Var.i = v86Var;
        lv8 lv8Var = new lv8(this, (byte) 11);
        WeakHashMap weakHashMap = vrc.a;
        nrc.i(v86Var, lv8Var);
    }

    public static void d(vmc vmcVar) {
        bm.m2(new kp9(vmcVar, (byte) 3), 15.0f);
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
        ofFloat.addUpdateListener(new h29(this, (byte) 19));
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

    public final void e(v06 v06Var) {
        int i = gyb.y8;
        cyb cybVar = this.b;
        v06Var.W(gyb.p1(0.06f, gyb.u0(i, cybVar)));
        v06Var.T(this.n, u4e.k(cybVar), false);
        this.x = v06Var;
        this.E = v06Var.H;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.E, l3f.c(-2.0f, -2));
        this.w.addView(this.y, l3f.c(-2.0f, -2));
    }

    public final void f(defpackage.yd2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m3a.f(yd2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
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
        v86 v86Var = this.s;
        setContentView(v86Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        bm.m(attributes);
        window.setAttributes(attributes);
        v86Var.setSystemUiVisibility(256);
        bm.m3(v86Var, !gyb.I.o());
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        super.show();
        d(new ir8(this, (byte) 16));
        a(null, true);
    }
}
