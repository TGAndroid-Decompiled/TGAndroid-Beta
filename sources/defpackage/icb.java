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
public final class icb extends Dialog {
    public float E;
    public ValueAnimator F;
    public boolean G;
    public m86 H;
    public hl9 I;
    public final int a;
    public final ecb b;
    public final u1 c;
    public final c81 d;
    public final ImageView e;
    public final gcb f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final a87 x;
    public final a87 y;

    public icb(Context context, final int i) {
        super(context, 2131755352);
        j63 j63Var = new j63();
        this.h = new Rect();
        this.G = false;
        this.a = i;
        ecb ecbVar = new ecb((byte) 0, context, this);
        this.b = ecbVar;
        ecbVar.setOnClickListener(new iwa(this, (byte) 11));
        u1 u1Var = new u1((byte) 11, context, false);
        this.c = u1Var;
        u1Var.setOrientation(1);
        ecbVar.addView(u1Var, rwe.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        fcb fcbVar = new fcb(this, context);
        fcbVar.setWillNotDraw(false);
        u1Var.addView(fcbVar, rwe.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        fcbVar.addView(frameLayout, rwe.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(xd6.M0(2131744279, null));
        textView.setTextColor(-1);
        ls2.s(textView, 1, 18.0f);
        TextView l = tn8.l(frameLayout, textView, rwe.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        l.setText(xd6.M0(2131744280, null));
        l.setTextColor(-8421505);
        l.setTextSize(1, 14.0f);
        frameLayout.addView(l, rwe.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        c81 c81Var = new c81(this, context);
        this.d = c81Var;
        fcbVar.addView(c81Var, rwe.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        c81Var.addView(imageView, rwe.e(-1, -1, 119));
        gcb gcbVar = new gcb(this, context, hl.p);
        this.f = gcbVar;
        c81Var.addView(gcbVar, rwe.e(-2, -2, 17));
        jw5 I = jw5.I(ecbVar, j63Var, ecbVar);
        a87 a87Var = new a87(getContext(), 2131624141, xd6.M0(2131744290, null), 2131624140, xd6.M0(2131744289, null), j63Var);
        this.x = a87Var;
        a87Var.setOnClickListener(new View.OnClickListener(this) {
            public final icb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                icb icbVar = this.b;
                switch (b) {
                    case 0:
                        m86 m86Var = icbVar.H;
                        boolean z = m86Var.f;
                        m86Var.f = !z;
                        icbVar.x.a(z, true);
                        icbVar.f.b(i2, icbVar.H, true);
                        return;
                    default:
                        m86 m86Var2 = icbVar.H;
                        boolean z2 = m86Var2.e;
                        m86Var2.e = !z2;
                        icbVar.y.a(z2, true);
                        icbVar.f.b(i2, icbVar.H, true);
                        return;
                }
            }
        });
        I.q(a87Var);
        a87 a87Var2 = new a87(context, 2131624090, xd6.M0(2131748645, null), 2131624087, xd6.M0(2131748644, null), j63Var);
        this.y = a87Var2;
        a87Var2.setOnClickListener(new View.OnClickListener(this) {
            public final icb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                icb icbVar = this.b;
                switch (b) {
                    case 0:
                        m86 m86Var = icbVar.H;
                        boolean z = m86Var.f;
                        m86Var.f = !z;
                        icbVar.x.a(z, true);
                        icbVar.f.b(i2, icbVar.H, true);
                        return;
                    default:
                        m86 m86Var2 = icbVar.H;
                        boolean z2 = m86Var2.e;
                        m86Var2.e = !z2;
                        icbVar.y.a(z2, true);
                        icbVar.f.b(i2, icbVar.H, true);
                        return;
                }
            }
        });
        I.q(a87Var2);
        I.k();
        I.b(2131232365, xd6.M0(2131754203, null), new ccb(this, (byte) 2), false);
        I.b(2131232116, xd6.M0(2131751318, null), new ccb(this, (byte) 3), true);
        u1Var.addView(I.F, rwe.p(-2, -2, 0.0f, 85));
        ecbVar.setFitsSystemWindows(true);
        ecbVar.setOnApplyWindowInsetsListener(new hcb(this));
    }

    public final void a(boolean z, ccb ccbVar) {
        float f;
        long j;
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.E;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new opa(this, (byte) 16));
        this.F.addListener(new qw(this, z, ccbVar, (byte) 13));
        this.F.setInterpolator(v43.h);
        ValueAnimator valueAnimator2 = this.F;
        if (z) {
            j = 420;
        } else {
            j = 320;
        }
        valueAnimator2.setDuration(j);
        this.F.start();
    }

    public final void b() {
        super.dismiss();
    }

    @Override
    public final void dismiss() {
        if (this.G) {
            return;
        }
        hl9 hl9Var = this.I;
        if (hl9Var != null) {
            hl9Var.a(this.H);
            this.I = null;
        }
        this.G = true;
        a(false, new ccb(this, (byte) 1));
        this.b.invalidate();
    }

    @Override
    public final boolean isShowing() {
        return !this.G;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ecb ecbVar = this.b;
        setContentView(ecbVar, layoutParams);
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
        ecbVar.setSystemUiVisibility(256);
        hl.k3(ecbVar, !xrb.I.o());
    }

    @Override
    public final void show() {
        if (!hl.L1(getContext())) {
            return;
        }
        super.show();
        hl.k2(new hl9(this, (byte) 15), 14.0f);
        a(true, null);
    }
}
