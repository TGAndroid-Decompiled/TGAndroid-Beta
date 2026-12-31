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
public final class ny9 extends Dialog {
    public static final int S = 0;
    public ViewGroup H;
    public Drawable I;
    public cn0 J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public boolean P;
    public boolean Q;
    public ValueAnimator R;
    public final Context a;
    public final wue b;
    public Bitmap c;
    public BitmapShader d;
    public Paint e;
    public Matrix f;
    public final f45 h;
    public final en0 n;
    public float r;
    public final ju5 s;
    public final cqa w;
    public wx5 x;
    public FrameLayout y;

    public ny9(Context context, wue wueVar) {
        super(context, 2131755352);
        this.N = 1.0f;
        this.O = 1.0f;
        this.Q = false;
        this.a = context;
        this.b = wueVar;
        ju5 ju5Var = new ju5((byte) 22, context, this);
        this.s = ju5Var;
        ju5Var.setOnClickListener(new bo8(this, (byte) 18));
        cqa cqaVar = new cqa(context, null);
        this.w = cqaVar;
        cqaVar.setClipToPadding(false);
        ju5Var.addView(cqaVar, g2i.e(-1, -1, 119));
        f45 f45Var = new f45();
        this.h = f45Var;
        en0 en0Var = new en0(f45Var, f45Var, f45Var);
        this.n = en0Var;
        en0Var.h = new xrf(ju5Var);
        en0Var.i = ju5Var;
        je8 je8Var = new je8(this, (byte) 16);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(ju5Var, je8Var);
    }

    public static void d(rjf rjfVar) {
        pm.n2(new pk9(rjfVar, (byte) 3), 15.0f);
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
        ofFloat.addUpdateListener(new gv8(this, (byte) 22));
        this.R.addListener(new ux(this, z, runnable, (byte) 11));
        this.R.setInterpolator(t43.h);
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
        a(new wm1(this, (byte) 3), false);
        this.s.invalidate();
    }

    public final void e(wx5 wx5Var) {
        int i = ave.y8;
        wue wueVar = this.b;
        wx5Var.W(ave.q1(0.06f, ave.u0(i, wueVar)));
        wx5Var.T(this.n, u3h.k(wueVar), false);
        this.x = wx5Var;
        this.H = wx5Var.H;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.y = frameLayout;
        frameLayout.addView(this.H, g2i.c(-2.0f, -2));
        this.w.addView(this.y, g2i.c(-2.0f, -2));
    }

    public final void f(defpackage.hc2 r29, android.text.style.CharacterStyle r30, android.text.SpannableString r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ny9.f(hc2, android.text.style.CharacterStyle, android.text.SpannableString, boolean):void");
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
        ju5 ju5Var = this.s;
        setContentView(ju5Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        pm.m(attributes);
        window.setAttributes(attributes);
        ju5Var.setSystemUiVisibility(256);
        pm.o3(ju5Var, !ave.I.o());
    }

    @Override
    public final void show() {
        if (!pm.O1(getContext())) {
            return;
        }
        super.show();
        d(new un8(this, (byte) 16));
        a(null, true);
    }
}
