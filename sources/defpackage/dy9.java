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
public final class dy9 extends Dialog {
    public static final int P = 0;
    public ViewGroup E;
    public Drawable F;
    public jl0 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public boolean M;
    public boolean N;
    public ValueAnimator O;
    public final Context a;
    public final trb b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final f15 h;
    public final ll0 n;
    public float r;
    public final i46 s;
    public final rqa w;
    public jw5 x;
    public FrameLayout y;

    public dy9(Context context, trb trbVar) {
        super(context, 2131755352);
        this.K = 1.0f;
        this.L = 1.0f;
        this.N = false;
        this.a = context;
        this.b = trbVar;
        i46 i46Var = new i46((byte) 18, context, this);
        this.s = i46Var;
        i46Var.setOnClickListener(new cr8(this, (byte) 12));
        rqa rqaVar = new rqa(context, null);
        this.w = rqaVar;
        rqaVar.setClipToPadding(false);
        i46Var.addView(rqaVar, rwe.e(-1, -1, 119));
        f15 f15Var = new f15();
        this.h = f15Var;
        ll0 ll0Var = new ll0(f15Var, f15Var, f15Var);
        this.n = ll0Var;
        ll0Var.h = new xmc(i46Var);
        ll0Var.i = i46Var;
        es8 es8Var = new es8(this, (byte) 12);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(i46Var, es8Var);
    }

    public static void d(ggc ggcVar) {
        hl.k2(new hl9(ggcVar, (byte) 2), 15.0f);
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
        ofFloat.addUpdateListener(new q79(this, (byte) 8));
        this.O.addListener(new qw(this, z, runnable, (byte) 11));
        this.O.setInterpolator(v43.h);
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
        a(new fm1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(jw5 jw5Var) {
        int i = xrb.E8;
        trb trbVar = this.b;
        jw5Var.W(xrb.p1(0.06f, xrb.v0(i, trbVar)));
        jw5Var.T(this.n, cyd.k(trbVar), false);
        this.x = jw5Var;
        this.E = jw5Var.F;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.E, rwe.c(-2.0f, -2));
        this.w.addView(this.y, rwe.c(-2.0f, -2));
    }

    public final void f(defpackage.fc2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dy9.f(fc2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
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
        i46 i46Var = this.s;
        setContentView(i46Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        hl.m(attributes);
        window.setAttributes(attributes);
        i46Var.setSystemUiVisibility(256);
        hl.k3(i46Var, !xrb.I.o());
    }

    @Override
    public final void show() {
        if (!hl.L1(getContext())) {
            return;
        }
        super.show();
        d(new wl8(this, (byte) 15));
        a(null, true);
    }
}
