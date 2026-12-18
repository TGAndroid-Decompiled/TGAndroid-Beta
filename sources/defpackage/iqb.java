package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class iqb extends Dialog {
    public float H;
    public ValueAnimator I;
    public boolean J;
    public di6 K;
    public nx9 L;
    public final int a;
    public final ylb b;
    public final t1 c;
    public final ga1 d;
    public final ImageView e;
    public final gqb f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final uh7 x;
    public final uh7 y;

    public iqb(Context context, final int i) {
        super(context, 2131755352);
        y93 y93Var = new y93();
        this.h = new Rect();
        this.J = false;
        this.a = i;
        ylb ylbVar = new ylb((byte) 1, context, this);
        this.b = ylbVar;
        ylbVar.setOnClickListener(new wya(this, (byte) 17));
        t1 t1Var = new t1((byte) 11, context, false);
        this.c = t1Var;
        t1Var.setOrientation(1);
        ylbVar.addView(t1Var, zdf.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        fqb fqbVar = new fqb(this, context);
        fqbVar.setWillNotDraw(false);
        t1Var.addView(fqbVar, zdf.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        fqbVar.addView(frameLayout, zdf.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(on6.M0(2131744154, null));
        textView.setTextColor(-1);
        xv2.t(textView, 1, 18.0f);
        TextView l = wz8.l(frameLayout, textView, zdf.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        l.setText(on6.M0(2131744155, null));
        l.setTextColor(-8421505);
        l.setTextSize(1, 14.0f);
        frameLayout.addView(l, zdf.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        ga1 ga1Var = new ga1(this, context);
        this.d = ga1Var;
        fqbVar.addView(ga1Var, zdf.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        ga1Var.addView(imageView, zdf.e(-1, -1, 119));
        gqb gqbVar = new gqb(this, context, cm.p);
        this.f = gqbVar;
        ga1Var.addView(gqbVar, zdf.e(-2, -2, 17));
        y56 I = y56.I(ylbVar, y93Var, ylbVar);
        uh7 uh7Var = new uh7(getContext(), 2131624158, on6.M0(2131744165, null), 2131624157, on6.M0(2131744164, null), y93Var);
        this.x = uh7Var;
        uh7Var.setOnClickListener(new View.OnClickListener(this) {
            public final iqb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                iqb iqbVar = this.b;
                switch (b) {
                    case 0:
                        di6 di6Var = iqbVar.K;
                        boolean z = di6Var.f;
                        di6Var.f = !z;
                        iqbVar.x.a(z, true);
                        iqbVar.f.b(i2, iqbVar.K, true);
                        return;
                    default:
                        di6 di6Var2 = iqbVar.K;
                        boolean z2 = di6Var2.e;
                        di6Var2.e = !z2;
                        iqbVar.y.a(z2, true);
                        iqbVar.f.b(i2, iqbVar.K, true);
                        return;
                }
            }
        });
        I.q(uh7Var);
        uh7 uh7Var2 = new uh7(context, 2131624107, on6.M0(2131748581, null), 2131624104, on6.M0(2131748580, null), y93Var);
        this.y = uh7Var2;
        uh7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final iqb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                iqb iqbVar = this.b;
                switch (b) {
                    case 0:
                        di6 di6Var = iqbVar.K;
                        boolean z = di6Var.f;
                        di6Var.f = !z;
                        iqbVar.x.a(z, true);
                        iqbVar.f.b(i2, iqbVar.K, true);
                        return;
                    default:
                        di6 di6Var2 = iqbVar.K;
                        boolean z2 = di6Var2.e;
                        di6Var2.e = !z2;
                        iqbVar.y.a(z2, true);
                        iqbVar.f.b(i2, iqbVar.K, true);
                        return;
                }
            }
        });
        I.q(uh7Var2);
        I.k();
        I.b(2131232371, on6.M0(2131754203, null), new dqb(this, (byte) 2), false);
        I.b(2131232122, on6.M0(2131751320, null), new dqb(this, (byte) 3), true);
        t1Var.addView(I.H, zdf.p(-2, -2, 0.0f, 85));
        ylbVar.setFitsSystemWindows(true);
        ylbVar.setOnApplyWindowInsetsListener(new hqb(this));
    }

    public final void a(boolean z, dqb dqbVar) {
        float f;
        long j;
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.H;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new vha(this, (byte) 28));
        this.I.addListener(new px(this, z, dqbVar, (byte) 13));
        this.I.setInterpolator(i83.h);
        ValueAnimator valueAnimator2 = this.I;
        if (z) {
            j = 420;
        } else {
            j = 320;
        }
        valueAnimator2.setDuration(j);
        this.I.start();
    }

    public final void b() {
        super.dismiss();
    }

    @Override
    public final void dismiss() {
        if (this.J) {
            return;
        }
        nx9 nx9Var = this.L;
        if (nx9Var != null) {
            nx9Var.a(this.K);
            this.L = null;
        }
        this.J = true;
        a(false, new dqb(this, (byte) 1));
        this.b.invalidate();
    }

    @Override
    public final boolean isShowing() {
        return !this.J;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ylb ylbVar = this.b;
        setContentView(ylbVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
        ylbVar.setSystemUiVisibility(256);
        cm.m3(ylbVar, !j6c.I.o());
    }

    @Override
    public final void show() {
        if (!cm.N1(getContext())) {
            return;
        }
        super.show();
        cm.m2(new nx9(this, (byte) 16), 14.0f);
        a(true, null);
    }
}
