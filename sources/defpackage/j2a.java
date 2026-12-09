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
public final class j2a extends Dialog {
    public static final int P = 0;
    public ViewGroup E;
    public Drawable F;
    public qm0 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public boolean M;
    public boolean N;
    public ValueAnimator O;
    public final Context a;
    public final iwb b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final r45 h;
    public final sm0 n;
    public float r;
    public final i46 s;
    public final hva w;
    public wz5 x;
    public FrameLayout y;

    public j2a(Context context, iwb iwbVar) {
        super(context, 2131755352);
        this.K = 1.0f;
        this.L = 1.0f;
        this.N = false;
        this.a = context;
        this.b = iwbVar;
        i46 i46Var = new i46((byte) 19, context, this);
        this.s = i46Var;
        i46Var.setOnClickListener(new zt8(this, (byte) 15));
        hva hvaVar = new hva(context, null);
        this.w = hvaVar;
        hvaVar.setClipToPadding(false);
        i46Var.addView(hvaVar, k1f.e(-1, -1, 119));
        r45 r45Var = new r45();
        this.h = r45Var;
        sm0 sm0Var = new sm0(r45Var, r45Var, r45Var);
        this.n = sm0Var;
        sm0Var.h = new prc(i46Var);
        sm0Var.i = i46Var;
        sm9 sm9Var = new sm9(this, (byte) 5);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(i46Var, sm9Var);
    }

    public static void d(zkc zkcVar) {
        bm.m2(new xx9(zkcVar, (byte) 1), 15.0f);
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
        ofFloat.addUpdateListener(new f09(this, (byte) 20));
        this.O.addListener(new nx(this, z, runnable, (byte) 11));
        this.O.setInterpolator(t63.h);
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
        a(new pn1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(wz5 wz5Var) {
        int i = nwb.E8;
        iwb iwbVar = this.b;
        wz5Var.W(nwb.r1(0.06f, nwb.w0(i, iwbVar)));
        wz5Var.T(this.n, v2e.k(iwbVar), false);
        this.x = wz5Var;
        this.E = wz5Var.H;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.E, k1f.c(-2.0f, -2));
        this.w.addView(this.y, k1f.c(-2.0f, -2));
    }

    public final void f(defpackage.vd2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j2a.f(vd2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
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
        bm.m(attributes);
        window.setAttributes(attributes);
        i46Var.setSystemUiVisibility(256);
        bm.m3(i46Var, !nwb.I.o());
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        super.show();
        d(new mq8(this, (byte) 16));
        a(null, true);
    }
}
