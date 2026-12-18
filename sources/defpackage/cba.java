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
public final class cba extends Dialog {
    public static final int S = 0;
    public ViewGroup H;
    public Drawable I;
    public hn0 J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public boolean P;
    public boolean Q;
    public ValueAnimator R;
    public final Context a;
    public final f6c b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final x95 h;
    public final jn0 n;
    public float r;
    public final la6 s;
    public final l4b w;
    public y56 x;
    public FrameLayout y;

    public cba(Context context, f6c f6cVar) {
        super(context, 2131755352);
        this.N = 1.0f;
        this.O = 1.0f;
        this.Q = false;
        this.a = context;
        this.b = f6cVar;
        la6 la6Var = new la6((byte) 19, context, this);
        this.s = la6Var;
        la6Var.setOnClickListener(new b19(this, (byte) 16));
        l4b l4bVar = new l4b(context, null);
        this.w = l4bVar;
        l4bVar.setClipToPadding(false);
        la6Var.addView(l4bVar, zdf.e(-1, -1, 119));
        x95 x95Var = new x95();
        this.h = x95Var;
        jn0 jn0Var = new jn0(x95Var, x95Var, x95Var);
        this.n = jn0Var;
        jn0Var.h = new s3d(la6Var);
        jn0Var.i = la6Var;
        it8 it8Var = new it8(this, (byte) 13);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(la6Var, it8Var);
    }

    public static void d(rvc rvcVar) {
        cm.m2(new nx9(rvcVar, (byte) 2), 15.0f);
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
        ofFloat.addUpdateListener(new v79(this, (byte) 20));
        this.R.addListener(new px(this, z, runnable, (byte) 11));
        this.R.setInterpolator(i83.h);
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
        a(new go1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(y56 y56Var) {
        int i = j6c.y8;
        f6c f6cVar = this.b;
        y56Var.W(j6c.p1(0.06f, j6c.u0(i, f6cVar)));
        y56Var.T(this.n, pfe.k(f6cVar), false);
        this.x = y56Var;
        this.H = y56Var.H;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.H, zdf.c(-2.0f, -2));
        this.w.addView(this.y, zdf.c(-2.0f, -2));
    }

    public final void f(defpackage.bf2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cba.f(bf2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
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
        la6 la6Var = this.s;
        setContentView(la6Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        cm.m(attributes);
        window.setAttributes(attributes);
        la6Var.setSystemUiVisibility(256);
        cm.m3(la6Var, !j6c.I.o());
    }

    @Override
    public final void show() {
        if (!cm.N1(getContext())) {
            return;
        }
        super.show();
        d(new zx8(this, (byte) 16));
        a(null, true);
    }
}
