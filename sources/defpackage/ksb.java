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
public final class ksb extends Dialog {
    public float H;
    public ValueAnimator I;
    public boolean J;
    public mj6 K;
    public fz9 L;
    public final int a;
    public final gsb b;
    public final t1 c;
    public final fb1 d;
    public final ImageView e;
    public final isb f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final fj7 x;
    public final fj7 y;

    public ksb(Context context, final int i) {
        super(context, 2131755352);
        cb3 cb3Var = new cb3();
        this.h = new Rect();
        this.J = false;
        this.a = i;
        gsb gsbVar = new gsb((byte) 0, context, this);
        this.b = gsbVar;
        gsbVar.setOnClickListener(new rxa(this, (byte) 19));
        t1 t1Var = new t1((byte) 11, context, false);
        this.c = t1Var;
        t1Var.setOrientation(1);
        gsbVar.addView(t1Var, mgf.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        hsb hsbVar = new hsb(this, context);
        hsbVar.setWillNotDraw(false);
        t1Var.addView(hsbVar, mgf.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        hsbVar.addView(frameLayout, mgf.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(xo6.M0(2131744080, null));
        textView.setTextColor(-1);
        ax2.t(textView, 1, 18.0f);
        TextView m = j19.m(frameLayout, textView, mgf.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        m.setText(xo6.M0(2131744081, null));
        m.setTextColor(-8421505);
        m.setTextSize(1, 14.0f);
        frameLayout.addView(m, mgf.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        fb1 fb1Var = new fb1(this, context);
        this.d = fb1Var;
        hsbVar.addView(fb1Var, mgf.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        fb1Var.addView(imageView, mgf.e(-1, -1, 119));
        isb isbVar = new isb(this, context, cn.p);
        this.f = isbVar;
        fb1Var.addView(isbVar, mgf.e(-2, -2, 17));
        g76 I = g76.I(gsbVar, cb3Var, gsbVar);
        fj7 fj7Var = new fj7(getContext(), 2131624159, xo6.M0(2131744091, null), 2131624158, xo6.M0(2131744090, null), cb3Var);
        this.x = fj7Var;
        fj7Var.setOnClickListener(new View.OnClickListener(this) {
            public final ksb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                ksb ksbVar = this.b;
                switch (b) {
                    case 0:
                        mj6 mj6Var = ksbVar.K;
                        boolean z = mj6Var.f;
                        mj6Var.f = !z;
                        ksbVar.x.a(z, true);
                        ksbVar.f.b(i2, ksbVar.K, true);
                        return;
                    default:
                        mj6 mj6Var2 = ksbVar.K;
                        boolean z2 = mj6Var2.e;
                        mj6Var2.e = !z2;
                        ksbVar.y.a(z2, true);
                        ksbVar.f.b(i2, ksbVar.K, true);
                        return;
                }
            }
        });
        I.q(fj7Var);
        fj7 fj7Var2 = new fj7(context, 2131624108, xo6.M0(2131748535, null), 2131624105, xo6.M0(2131748534, null), cb3Var);
        this.y = fj7Var2;
        fj7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ksb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                ksb ksbVar = this.b;
                switch (b) {
                    case 0:
                        mj6 mj6Var = ksbVar.K;
                        boolean z = mj6Var.f;
                        mj6Var.f = !z;
                        ksbVar.x.a(z, true);
                        ksbVar.f.b(i2, ksbVar.K, true);
                        return;
                    default:
                        mj6 mj6Var2 = ksbVar.K;
                        boolean z2 = mj6Var2.e;
                        mj6Var2.e = !z2;
                        ksbVar.y.a(z2, true);
                        ksbVar.f.b(i2, ksbVar.K, true);
                        return;
                }
            }
        });
        I.q(fj7Var2);
        I.k();
        I.b(2131232372, xo6.M0(2131754171, null), new esb(this, (byte) 2), false);
        I.b(2131232123, xo6.M0(2131751284, null), new esb(this, (byte) 3), true);
        t1Var.addView(I.H, mgf.p(-2, -2, 0.0f, 85));
        gsbVar.setFitsSystemWindows(true);
        gsbVar.setOnApplyWindowInsetsListener(new jsb(this));
    }

    public final void a(boolean z, esb esbVar) {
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
        ofFloat.addUpdateListener(new mia(this, (byte) 29));
        this.I.addListener(new qy(this, z, esbVar, (byte) 13));
        this.I.setInterpolator(m93.h);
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
        fz9 fz9Var = this.L;
        if (fz9Var != null) {
            fz9Var.a(this.K);
            this.L = null;
        }
        this.J = true;
        a(false, new esb(this, (byte) 1));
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
        gsb gsbVar = this.b;
        setContentView(gsbVar, layoutParams);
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
        gsbVar.setSystemUiVisibility(256);
        cn.n3(gsbVar, !l8c.I.o());
    }

    @Override
    public final void show() {
        if (!cn.O1(getContext())) {
            return;
        }
        super.show();
        cn.n2(new fz9(this, (byte) 19), 14.0f);
        a(true, null);
    }
}
