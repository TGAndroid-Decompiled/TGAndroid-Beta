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
public final class cz9 extends Dialog {
    public static final int P = 0;
    public ViewGroup E;
    public Drawable F;
    public ul0 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public boolean M;
    public boolean N;
    public ValueAnimator O;
    public final Context a;
    public final vsb b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final c25 h;
    public final wl0 n;
    public float r;
    public final f56 s;
    public final sra w;
    public hx5 x;
    public FrameLayout y;

    public cz9(Context context, vsb vsbVar) {
        super(context, 2131755352);
        this.K = 1.0f;
        this.L = 1.0f;
        this.N = false;
        this.a = context;
        this.b = vsbVar;
        f56 f56Var = new f56((byte) 18, context, this);
        this.s = f56Var;
        f56Var.setOnClickListener(new ds8(this, (byte) 12));
        sra sraVar = new sra(context, null);
        this.w = sraVar;
        sraVar.setClipToPadding(false);
        f56Var.addView(sraVar, rxe.e(-1, -1, 119));
        c25 c25Var = new c25();
        this.h = c25Var;
        wl0 wl0Var = new wl0(c25Var, c25Var, c25Var);
        this.n = wl0Var;
        wl0Var.h = new xnc(f56Var);
        wl0Var.i = f56Var;
        fc9 fc9Var = new fc9(this, (byte) 7);
        WeakHashMap weakHashMap = imc.a;
        amc.i(f56Var, fc9Var);
    }

    public static void d(ihc ihcVar) {
        gl.k2(new hm9(ihcVar, (byte) 2), 15.0f);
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
        ofFloat.addUpdateListener(new t79(this, (byte) 12));
        this.O.addListener(new pw(this, z, runnable, (byte) 11));
        this.O.setInterpolator(q53.h);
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
        a(new rm1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(hx5 hx5Var) {
        int i = zsb.E8;
        vsb vsbVar = this.b;
        hx5Var.W(zsb.p1(0.06f, zsb.v0(i, vsbVar)));
        hx5Var.T(this.n, ezd.k(vsbVar), false);
        this.x = hx5Var;
        this.E = hx5Var.F;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.E, rxe.c(-2.0f, -2));
        this.w.addView(this.y, rxe.c(-2.0f, -2));
    }

    public final void f(defpackage.yc2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cz9.f(yc2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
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
        f56 f56Var = this.s;
        setContentView(f56Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        gl.m(attributes);
        window.setAttributes(attributes);
        f56Var.setSystemUiVisibility(256);
        gl.k3(f56Var, !zsb.I.o());
    }

    @Override
    public final void show() {
        if (!gl.L1(getContext())) {
            return;
        }
        super.show();
        d(new ym8(this, (byte) 15));
        a(null, true);
    }
}
