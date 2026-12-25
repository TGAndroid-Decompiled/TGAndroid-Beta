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
public final class qba extends Dialog {
    public static final int S = 0;
    public ViewGroup H;
    public Drawable I;
    public ho0 J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public boolean P;
    public boolean Q;
    public ValueAnimator R;
    public final Context a;
    public final z6c b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final eb5 h;
    public final jo0 n;
    public float r;
    public final ff6 s;
    public final j5b w;
    public d76 x;
    public FrameLayout y;

    public qba(Context context, z6c z6cVar) {
        super(context, 2131755352);
        this.N = 1.0f;
        this.O = 1.0f;
        this.Q = false;
        this.a = context;
        this.b = z6cVar;
        ff6 ff6Var = new ff6((byte) 18, context, this);
        this.s = ff6Var;
        ff6Var.setOnClickListener(new uy8(this, (byte) 18));
        j5b j5bVar = new j5b(context, null);
        this.w = j5bVar;
        j5bVar.setClipToPadding(false);
        ff6Var.addView(j5bVar, eff.e(-1, -1, 119));
        eb5 eb5Var = new eb5();
        this.h = eb5Var;
        jo0 jo0Var = new jo0(eb5Var, eb5Var, eb5Var);
        this.n = jo0Var;
        jo0Var.h = new r4d(ff6Var);
        jo0Var.i = ff6Var;
        dv8 dv8Var = new dv8(this, (byte) 14);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(ff6Var, dv8Var);
    }

    public static void d(vwc vwcVar) {
        cn.n2(new yw9(vwcVar, (byte) 3), 15.0f);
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
        ofFloat.addUpdateListener(new j69(this, (byte) 22));
        this.R.addListener(new qy(this, z, runnable, (byte) 11));
        this.R.setInterpolator(k93.h);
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
        a(new dp1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(d76 d76Var) {
        int i = d7c.y8;
        z6c z6cVar = this.b;
        d76Var.W(d7c.q1(0.06f, d7c.u0(i, z6cVar)));
        d76Var.T(this.n, che.k(z6cVar), false);
        this.x = d76Var;
        this.H = d76Var.H;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.H, eff.c(-2.0f, -2));
        this.w.addView(this.y, eff.c(-2.0f, -2));
    }

    public final void f(defpackage.dg2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qba.f(dg2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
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
        ff6 ff6Var = this.s;
        setContentView(ff6Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        cn.m(attributes);
        window.setAttributes(attributes);
        ff6Var.setSystemUiVisibility(256);
        cn.n3(ff6Var, !d7c.I.o());
    }

    @Override
    public final void show() {
        if (!cn.O1(getContext())) {
            return;
        }
        super.show();
        d(new my8(this, (byte) 16));
        a(null, true);
    }
}
