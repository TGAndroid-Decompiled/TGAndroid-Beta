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
public final class a2a extends Dialog {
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
    public final ewb b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final r45 h;
    public final tm0 n;
    public float r;
    public final u76 s;
    public final bva w;
    public uz5 x;
    public FrameLayout y;

    public a2a(Context context, ewb ewbVar) {
        super(context, 2131755352);
        this.K = 1.0f;
        this.L = 1.0f;
        this.N = false;
        this.a = context;
        this.b = ewbVar;
        u76 u76Var = new u76((byte) 18, context, this);
        this.s = u76Var;
        u76Var.setOnClickListener(new mt8(this, (byte) 16));
        bva bvaVar = new bva(context, null);
        this.w = bvaVar;
        bvaVar.setClipToPadding(false);
        u76Var.addView(bvaVar, b1f.e(-1, -1, 119));
        r45 r45Var = new r45();
        this.h = r45Var;
        tm0 tm0Var = new tm0(r45Var, r45Var, r45Var);
        this.n = tm0Var;
        tm0Var.h = new frc(u76Var);
        tm0Var.i = u76Var;
        q79 q79Var = new q79(this, (byte) 9);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(u76Var, q79Var);
    }

    public static void d(qkc qkcVar) {
        am.m2(new ox9(qkcVar, (byte) 1), 15.0f);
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
        ofFloat.addUpdateListener(new e39(this, (byte) 18));
        this.O.addListener(new mx(this, z, runnable, (byte) 11));
        this.O.setInterpolator(r63.h);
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
        a(new mn1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(uz5 uz5Var) {
        int i = jwb.E8;
        ewb ewbVar = this.b;
        uz5Var.W(jwb.r1(0.06f, jwb.w0(i, ewbVar)));
        uz5Var.T(this.n, o2e.k(ewbVar), false);
        this.x = uz5Var;
        this.E = uz5Var.H;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.E, b1f.c(-2.0f, -2));
        this.w.addView(this.y, b1f.c(-2.0f, -2));
    }

    public final void f(defpackage.td2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a2a.f(td2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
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
        u76 u76Var = this.s;
        setContentView(u76Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        am.m(attributes);
        window.setAttributes(attributes);
        u76Var.setSystemUiVisibility(256);
        am.m3(u76Var, !jwb.I.o());
    }

    @Override
    public final void show() {
        if (!am.N1(getContext())) {
            return;
        }
        super.show();
        d(new cq8(this, (byte) 16));
        a(null, true);
    }
}
