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
public final class q2a extends Dialog {
    public static final int S = 0;
    public ViewGroup H;
    public Drawable I;
    public in0 J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public boolean P;
    public boolean Q;
    public ValueAnimator R;
    public final Context a;
    public final wie b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final y65 h;
    public final kn0 n;
    public float r;
    public final sx5 s;
    public final zua w;
    public g16 x;
    public FrameLayout y;

    public q2a(Context context, wie wieVar) {
        super(context, 2131755352);
        this.N = 1.0f;
        this.O = 1.0f;
        this.Q = false;
        this.a = context;
        this.b = wieVar;
        sx5 sx5Var = new sx5((byte) 21, context, this);
        this.s = sx5Var;
        sx5Var.setOnClickListener(new fr8(this, (byte) 18));
        zua zuaVar = new zua(context, null);
        this.w = zuaVar;
        zuaVar.setClipToPadding(false);
        sx5Var.addView(zuaVar, nqh.e(-1, -1, 119));
        y65 y65Var = new y65();
        this.h = y65Var;
        kn0 kn0Var = new kn0(y65Var, y65Var, y65Var);
        this.n = kn0Var;
        kn0Var.h = new wff(sx5Var);
        kn0Var.i = sx5Var;
        ph8 ph8Var = new ph8(this, (byte) 13);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(sx5Var, ph8Var);
    }

    public static void d(w7f w7fVar) {
        nm.n2(new mo9(w7fVar, (byte) 3), 15.0f);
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
        ofFloat.addUpdateListener(new py8(this, (byte) 22));
        this.R.addListener(new yx(this, z, runnable, (byte) 11));
        this.R.setInterpolator(h63.h);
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
        a(new on1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(g16 g16Var) {
        int i = aje.y8;
        wie wieVar = this.b;
        g16Var.W(aje.q1(0.06f, aje.u0(i, wieVar)));
        g16Var.T(this.n, ksg.k(wieVar), false);
        this.x = g16Var;
        this.H = g16Var.H;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.H, nqh.c(-2.0f, -2));
        this.w.addView(this.y, nqh.c(-2.0f, -2));
    }

    public final void f(defpackage.od2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q2a.f(od2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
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
        sx5 sx5Var = this.s;
        setContentView(sx5Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        nm.m(attributes);
        window.setAttributes(attributes);
        sx5Var.setSystemUiVisibility(256);
        nm.o3(sx5Var, !aje.I.o());
    }

    @Override
    public final void show() {
        if (!nm.O1(getContext())) {
            return;
        }
        super.show();
        d(new xq8(this, (byte) 16));
        a(null, true);
    }
}
