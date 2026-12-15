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
public final class g3a extends Dialog {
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
    public final rxb b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final f55 h;
    public final tm0 n;
    public float r;
    public final q86 s;
    public final jwa w;
    public q06 x;
    public FrameLayout y;

    public g3a(Context context, rxb rxbVar) {
        super(context, 2131755352);
        this.K = 1.0f;
        this.L = 1.0f;
        this.N = false;
        this.a = context;
        this.b = rxbVar;
        q86 q86Var = new q86((byte) 18, context, this);
        this.s = q86Var;
        q86Var.setOnClickListener(new mu8(this, (byte) 15));
        jwa jwaVar = new jwa(context, null);
        this.w = jwaVar;
        jwaVar.setClipToPadding(false);
        q86Var.addView(jwaVar, x2f.e(-1, -1, 119));
        f55 f55Var = new f55();
        this.h = f55Var;
        tm0 tm0Var = new tm0(f55Var, f55Var, f55Var);
        this.n = tm0Var;
        tm0Var.h = new ysc(q86Var);
        tm0Var.i = q86Var;
        fv8 fv8Var = new fv8(this, (byte) 11);
        WeakHashMap weakHashMap = jrc.a;
        brc.i(q86Var, fv8Var);
    }

    public static void d(jmc jmcVar) {
        bm.m2(new kq9(jmcVar, (byte) 2), 15.0f);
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
        ofFloat.addUpdateListener(new b29(this, (byte) 19));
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

    public final void e(q06 q06Var) {
        int i = vxb.y8;
        rxb rxbVar = this.b;
        q06Var.W(vxb.p1(0.06f, vxb.u0(i, rxbVar)));
        q06Var.T(this.n, g4e.k(rxbVar), false);
        this.x = q06Var;
        this.E = q06Var.H;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.E, x2f.c(-2.0f, -2));
        this.w.addView(this.y, x2f.c(-2.0f, -2));
    }

    public final void f(defpackage.yd2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g3a.f(yd2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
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
        q86 q86Var = this.s;
        setContentView(q86Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        bm.m(attributes);
        window.setAttributes(attributes);
        q86Var.setSystemUiVisibility(256);
        bm.m3(q86Var, !vxb.I.o());
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        super.show();
        d(new cr8(this, (byte) 16));
        a(null, true);
    }
}
