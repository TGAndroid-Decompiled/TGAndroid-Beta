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
public final class qca extends Dialog {
    public static final int S = 0;
    public ViewGroup H;
    public Drawable I;
    public io0 J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public boolean P;
    public boolean Q;
    public ValueAnimator R;
    public final Context a;
    public final h8c b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final gb5 h;
    public final ko0 n;
    public float r;
    public final if6 s;
    public final i6b w;
    public g76 x;
    public FrameLayout y;

    public qca(Context context, h8c h8cVar) {
        super(context, 2131755352);
        this.N = 1.0f;
        this.O = 1.0f;
        this.Q = false;
        this.a = context;
        this.b = h8cVar;
        if6 if6Var = new if6((byte) 18, context, this);
        this.s = if6Var;
        if6Var.setOnClickListener(new h29(this, (byte) 17));
        i6b i6bVar = new i6b(context, null);
        this.w = i6bVar;
        i6bVar.setClipToPadding(false);
        if6Var.addView(i6bVar, mgf.e(-1, -1, 119));
        gb5 gb5Var = new gb5();
        this.h = gb5Var;
        ko0 ko0Var = new ko0(gb5Var, gb5Var, gb5Var);
        this.n = ko0Var;
        ko0Var.h = new c6d(if6Var);
        ko0Var.i = if6Var;
        dw8 dw8Var = new dw8(this, (byte) 14);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(if6Var, dw8Var);
    }

    public static void d(dyc dycVar) {
        cn.n2(new fz9(dycVar, (byte) 2), 15.0f);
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
        ofFloat.addUpdateListener(new f99(this, (byte) 21));
        this.R.addListener(new qy(this, z, runnable, (byte) 11));
        this.R.setInterpolator(m93.h);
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
        a(new fp1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(g76 g76Var) {
        int i = l8c.y8;
        h8c h8cVar = this.b;
        g76Var.W(l8c.q1(0.06f, l8c.u0(i, h8cVar)));
        g76Var.T(this.n, fie.k(h8cVar), false);
        this.x = g76Var;
        this.H = g76Var.H;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.H, mgf.c(-2.0f, -2));
        this.w.addView(this.y, mgf.c(-2.0f, -2));
    }

    public final void f(defpackage.eg2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qca.f(eg2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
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
        if6 if6Var = this.s;
        setContentView(if6Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        cn.m(attributes);
        window.setAttributes(attributes);
        if6Var.setSystemUiVisibility(256);
        cn.n3(if6Var, !l8c.I.o());
    }

    @Override
    public final void show() {
        if (!cn.O1(getContext())) {
            return;
        }
        super.show();
        d(new mz8(this, (byte) 16));
        a(null, true);
    }
}
