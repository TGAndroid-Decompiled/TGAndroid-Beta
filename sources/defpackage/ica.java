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
public final class ica extends Dialog {
    public static final int S = 0;
    public ViewGroup H;
    public Drawable I;
    public eo0 J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public boolean P;
    public boolean Q;
    public ValueAnimator R;
    public final Context a;
    public final krd b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final ab5 h;
    public final go0 n;
    public float r;
    public final af6 s;
    public final b6b w;
    public y66 x;
    public FrameLayout y;

    public ica(Context context, krd krdVar) {
        super(context, 2131755352);
        this.N = 1.0f;
        this.O = 1.0f;
        this.Q = false;
        this.a = context;
        this.b = krdVar;
        af6 af6Var = new af6((byte) 18, context, this);
        this.s = af6Var;
        af6Var.setOnClickListener(new pz8(this, (byte) 18));
        b6b b6bVar = new b6b(context, null);
        this.w = b6bVar;
        b6bVar.setClipToPadding(false);
        af6Var.addView(b6bVar, tzg.e(-1, -1, 119));
        ab5 ab5Var = new ab5();
        this.h = ab5Var;
        go0 go0Var = new go0(ab5Var, ab5Var, ab5Var);
        this.n = go0Var;
        go0Var.h = new ipe(af6Var);
        go0Var.i = af6Var;
        c89 c89Var = new c89(this, (byte) 11);
        WeakHashMap weakHashMap = sne.a;
        kne.i(af6Var, c89Var);
    }

    public static void d(jhe jheVar) {
        an.n2(new rx9(jheVar, (byte) 3), 15.0f);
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
        ofFloat.addUpdateListener(new d79(this, (byte) 22));
        this.R.addListener(new oy(this, z, runnable, (byte) 11));
        this.R.setInterpolator(d93.h);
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
        a(new zo1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(y66 y66Var) {
        int i = ord.y8;
        krd krdVar = this.b;
        y66Var.W(ord.q1(0.06f, ord.u0(i, krdVar)));
        y66Var.T(this.n, r1g.k(krdVar), false);
        this.x = y66Var;
        this.H = y66Var.H;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.H, tzg.c(-2.0f, -2));
        this.w.addView(this.y, tzg.c(-2.0f, -2));
    }

    public final void f(defpackage.wf2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ica.f(wf2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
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
        af6 af6Var = this.s;
        setContentView(af6Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        an.m(attributes);
        window.setAttributes(attributes);
        af6Var.setSystemUiVisibility(256);
        an.o3(af6Var, !ord.I.o());
    }

    @Override
    public final void show() {
        if (!an.O1(getContext())) {
            return;
        }
        super.show();
        d(new hz8(this, (byte) 16));
        a(null, true);
    }
}
