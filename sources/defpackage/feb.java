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
public final class feb extends Dialog {
    public float E;
    public ValueAnimator F;
    public boolean G;
    public fa6 H;
    public bn9 I;
    public final int a;
    public final beb b;
    public final u1 c;
    public final b91 d;
    public final ImageView e;
    public final deb f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final v97 x;
    public final v97 y;

    public feb(Context context, final int i) {
        super(context, 2131755352);
        x73 x73Var = new x73();
        this.h = new Rect();
        this.G = false;
        this.a = i;
        beb bebVar = new beb((byte) 0, context, this);
        this.b = bebVar;
        bebVar.setOnClickListener(new gya(this, (byte) 11));
        u1 u1Var = new u1((byte) 11, context, false);
        this.c = u1Var;
        u1Var.setOrientation(1);
        bebVar.addView(u1Var, sye.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        ceb cebVar = new ceb(this, context);
        cebVar.setWillNotDraw(false);
        u1Var.addView(cebVar, sye.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        cebVar.addView(frameLayout, sye.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(qf6.M0(2131744270, null));
        textView.setTextColor(-1);
        zt2.s(textView, 1, 18.0f);
        TextView l = op8.l(frameLayout, textView, sye.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        l.setText(qf6.M0(2131744271, null));
        l.setTextColor(-8421505);
        l.setTextSize(1, 14.0f);
        frameLayout.addView(l, sye.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        b91 b91Var = new b91(this, context);
        this.d = b91Var;
        cebVar.addView(b91Var, sye.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        b91Var.addView(imageView, sye.e(-1, -1, 119));
        deb debVar = new deb(this, context, pl.p);
        this.f = debVar;
        b91Var.addView(debVar, sye.e(-2, -2, 17));
        dy5 I = dy5.I(bebVar, x73Var, bebVar);
        v97 v97Var = new v97(getContext(), 2131624141, qf6.M0(2131744281, null), 2131624140, qf6.M0(2131744280, null), x73Var);
        this.x = v97Var;
        v97Var.setOnClickListener(new View.OnClickListener(this) {
            public final feb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                feb febVar = this.b;
                switch (b) {
                    case 0:
                        fa6 fa6Var = febVar.H;
                        boolean z = fa6Var.f;
                        fa6Var.f = !z;
                        febVar.x.a(z, true);
                        febVar.f.b(i2, febVar.H, true);
                        return;
                    default:
                        fa6 fa6Var2 = febVar.H;
                        boolean z2 = fa6Var2.e;
                        fa6Var2.e = !z2;
                        febVar.y.a(z2, true);
                        febVar.f.b(i2, febVar.H, true);
                        return;
                }
            }
        });
        I.q(v97Var);
        v97 v97Var2 = new v97(context, 2131624090, qf6.M0(2131748642, null), 2131624087, qf6.M0(2131748641, null), x73Var);
        this.y = v97Var2;
        v97Var2.setOnClickListener(new View.OnClickListener(this) {
            public final feb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                feb febVar = this.b;
                switch (b) {
                    case 0:
                        fa6 fa6Var = febVar.H;
                        boolean z = fa6Var.f;
                        fa6Var.f = !z;
                        febVar.x.a(z, true);
                        febVar.f.b(i2, febVar.H, true);
                        return;
                    default:
                        fa6 fa6Var2 = febVar.H;
                        boolean z2 = fa6Var2.e;
                        fa6Var2.e = !z2;
                        febVar.y.a(z2, true);
                        febVar.f.b(i2, febVar.H, true);
                        return;
                }
            }
        });
        I.q(v97Var2);
        I.k();
        I.b(2131232365, qf6.M0(2131754203, null), new zdb(this, (byte) 2), false);
        I.b(2131232116, qf6.M0(2131751318, null), new zdb(this, (byte) 3), true);
        u1Var.addView(I.F, sye.p(-2, -2, 0.0f, 85));
        bebVar.setFitsSystemWindows(true);
        bebVar.setOnApplyWindowInsetsListener(new eeb(this));
    }

    public final void a(boolean z, zdb zdbVar) {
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
        ofFloat.addUpdateListener(new dja(this, (byte) 20));
        this.F.addListener(new dx(this, z, zdbVar, (byte) 13));
        this.F.setInterpolator(k63.h);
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
        bn9 bn9Var = this.I;
        if (bn9Var != null) {
            bn9Var.a(this.H);
            this.I = null;
        }
        this.G = true;
        a(false, new zdb(this, (byte) 1));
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
        beb bebVar = this.b;
        setContentView(bebVar, layoutParams);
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
        bebVar.setSystemUiVisibility(256);
        pl.l3(bebVar, !wtb.I.o());
    }

    @Override
    public final void show() {
        if (!pl.M1(getContext())) {
            return;
        }
        super.show();
        pl.l2(new bn9(this, (byte) 15), 14.0f);
        a(true, null);
    }
}
