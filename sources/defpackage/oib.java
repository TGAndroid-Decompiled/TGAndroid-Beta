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
public final class oib extends Dialog {
    public float H;
    public ValueAnimator I;
    public boolean J;
    public fd6 K;
    public fq9 L;
    public final int a;
    public final c3b b;
    public final t1 c;
    public final v91 d;
    public final ImageView e;
    public final mib f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final bd7 x;
    public final bd7 y;

    public oib(Context context, final int i) {
        super(context, 2131755352);
        y73 y73Var = new y73();
        this.h = new Rect();
        this.J = false;
        this.a = i;
        c3b c3bVar = new c3b((byte) 4, context, this);
        this.b = c3bVar;
        c3bVar.setOnClickListener(new yka(this, (byte) 20));
        t1 t1Var = new t1((byte) 14, context, false);
        this.c = t1Var;
        t1Var.setOrientation(1);
        c3bVar.addView(t1Var, euh.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        lib libVar = new lib(this, context);
        libVar.setWillNotDraw(false);
        t1Var.addView(libVar, euh.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        libVar.addView(frameLayout, euh.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(2131744049, null));
        textView.setTextColor(-1);
        eu2.t(textView, 1, 18.0f);
        TextView m = nu8.m(frameLayout, textView, euh.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        m.setText(fj6.M0(2131744050, null));
        m.setTextColor(-8421505);
        m.setTextSize(1, 14.0f);
        frameLayout.addView(m, euh.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        v91 v91Var = new v91(this, context);
        this.d = v91Var;
        libVar.addView(v91Var, euh.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        v91Var.addView(imageView, euh.e(-1, -1, 119));
        mib mibVar = new mib(this, context, nm.p);
        this.f = mibVar;
        v91Var.addView(mibVar, euh.e(-2, -2, 17));
        h16 I = h16.I(c3bVar, y73Var, c3bVar);
        bd7 bd7Var = new bd7(getContext(), 2131624159, fj6.M0(2131744060, null), 2131624158, fj6.M0(2131744059, null), y73Var);
        this.x = bd7Var;
        bd7Var.setOnClickListener(new View.OnClickListener(this) {
            public final oib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                oib oibVar = this.b;
                switch (b) {
                    case 0:
                        fd6 fd6Var = oibVar.K;
                        boolean z = fd6Var.f;
                        fd6Var.f = !z;
                        oibVar.x.a(z, true);
                        oibVar.f.b(i2, oibVar.K, true);
                        return;
                    default:
                        fd6 fd6Var2 = oibVar.K;
                        boolean z2 = fd6Var2.e;
                        fd6Var2.e = !z2;
                        oibVar.y.a(z2, true);
                        oibVar.f.b(i2, oibVar.K, true);
                        return;
                }
            }
        });
        I.q(bd7Var);
        bd7 bd7Var2 = new bd7(context, 2131624108, fj6.M0(2131748535, null), 2131624105, fj6.M0(2131748534, null), y73Var);
        this.y = bd7Var2;
        bd7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final oib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                oib oibVar = this.b;
                switch (b) {
                    case 0:
                        fd6 fd6Var = oibVar.K;
                        boolean z = fd6Var.f;
                        fd6Var.f = !z;
                        oibVar.x.a(z, true);
                        oibVar.f.b(i2, oibVar.K, true);
                        return;
                    default:
                        fd6 fd6Var2 = oibVar.K;
                        boolean z2 = fd6Var2.e;
                        fd6Var2.e = !z2;
                        oibVar.y.a(z2, true);
                        oibVar.f.b(i2, oibVar.K, true);
                        return;
                }
            }
        });
        I.q(bd7Var2);
        I.k();
        I.b(2131232372, fj6.M0(2131754171, null), new iib(this, (byte) 2), false);
        I.b(2131232123, fj6.M0(2131751284, null), new iib(this, (byte) 3), true);
        t1Var.addView(I.H, euh.p(-2, -2, 0.0f, 85));
        c3bVar.setFitsSystemWindows(true);
        c3bVar.setOnApplyWindowInsetsListener(new nib(this));
    }

    public final void a(boolean z, iib iibVar) {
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
        ofFloat.addUpdateListener(new jib(this, (byte) 0));
        this.I.addListener(new yx(this, z, iibVar, (byte) 13));
        this.I.setInterpolator(i63.h);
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
        fq9 fq9Var = this.L;
        if (fq9Var != null) {
            fq9Var.a(this.K);
            this.L = null;
        }
        this.J = true;
        a(false, new iib(this, (byte) 1));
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
        c3b c3bVar = this.b;
        setContentView(c3bVar, layoutParams);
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
        c3bVar.setSystemUiVisibility(256);
        nm.o3(c3bVar, !yle.I.o());
    }

    @Override
    public final void show() {
        if (!nm.O1(getContext())) {
            return;
        }
        super.show();
        nm.n2(new fq9(this, (byte) 19), 14.0f);
        a(true, null);
    }
}
