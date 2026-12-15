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
public final class pib extends Dialog {
    public float E;
    public ValueAnimator F;
    public boolean G;
    public xc6 H;
    public ip9 I;
    public final int a;
    public final lib b;
    public final u1 c;
    public final p91 d;
    public final ImageView e;
    public final nib f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final cc7 x;
    public final cc7 y;

    public pib(Context context, final int i) {
        super(context, 2131755352);
        s83 s83Var = new s83();
        this.h = new Rect();
        this.G = false;
        this.a = i;
        lib libVar = new lib((byte) 0, context, this);
        this.b = libVar;
        libVar.setOnClickListener(new nra(this, (byte) 16));
        u1 u1Var = new u1((byte) 11, context, false);
        this.c = u1Var;
        u1Var.setOrientation(1);
        libVar.addView(u1Var, j3f.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        mib mibVar = new mib(this, context);
        mibVar.setWillNotDraw(false);
        u1Var.addView(mibVar, j3f.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        mibVar.addView(frameLayout, j3f.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(ii6.M0(2131744190, null));
        textView.setTextColor(-1);
        zu2.r(textView, 1, 18.0f);
        TextView l = dt8.l(frameLayout, textView, j3f.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        l.setText(ii6.M0(2131744191, null));
        l.setTextColor(-8421505);
        l.setTextSize(1, 14.0f);
        frameLayout.addView(l, j3f.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        p91 p91Var = new p91(this, context);
        this.d = p91Var;
        mibVar.addView(p91Var, j3f.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        p91Var.addView(imageView, j3f.e(-1, -1, 119));
        nib nibVar = new nib(this, context, bm.p);
        this.f = nibVar;
        p91Var.addView(nibVar, j3f.e(-2, -2, 17));
        t06 I = t06.I(libVar, s83Var, libVar);
        cc7 cc7Var = new cc7(getContext(), 2131624142, ii6.M0(2131744201, null), 2131624141, ii6.M0(2131744200, null), s83Var);
        this.x = cc7Var;
        cc7Var.setOnClickListener(new View.OnClickListener(this) {
            public final pib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                pib pibVar = this.b;
                switch (b) {
                    case 0:
                        xc6 xc6Var = pibVar.H;
                        boolean z = xc6Var.f;
                        xc6Var.f = !z;
                        pibVar.x.a(z, true);
                        pibVar.f.b(i2, pibVar.H, true);
                        return;
                    default:
                        xc6 xc6Var2 = pibVar.H;
                        boolean z2 = xc6Var2.e;
                        xc6Var2.e = !z2;
                        pibVar.y.a(z2, true);
                        pibVar.f.b(i2, pibVar.H, true);
                        return;
                }
            }
        });
        I.q(cc7Var);
        cc7 cc7Var2 = new cc7(context, 2131624091, ii6.M0(2131748617, null), 2131624088, ii6.M0(2131748616, null), s83Var);
        this.y = cc7Var2;
        cc7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final pib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                pib pibVar = this.b;
                switch (b) {
                    case 0:
                        xc6 xc6Var = pibVar.H;
                        boolean z = xc6Var.f;
                        xc6Var.f = !z;
                        pibVar.x.a(z, true);
                        pibVar.f.b(i2, pibVar.H, true);
                        return;
                    default:
                        xc6 xc6Var2 = pibVar.H;
                        boolean z2 = xc6Var2.e;
                        xc6Var2.e = !z2;
                        pibVar.y.a(z2, true);
                        pibVar.f.b(i2, pibVar.H, true);
                        return;
                }
            }
        });
        I.q(cc7Var2);
        I.k();
        I.b(2131232367, ii6.M0(2131754203, null), new jib(this, (byte) 2), false);
        I.b(2131232118, ii6.M0(2131751320, null), new jib(this, (byte) 3), true);
        u1Var.addView(I.H, j3f.p(-2, -2, 0.0f, 85));
        libVar.setFitsSystemWindows(true);
        libVar.setOnApplyWindowInsetsListener(new oib(this));
    }

    public final void a(boolean z, jib jibVar) {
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
        ofFloat.addUpdateListener(new eaa(this, (byte) 27));
        this.F.addListener(new nx(this, z, jibVar, (byte) 13));
        this.F.setInterpolator(f73.h);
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
        ip9 ip9Var = this.I;
        if (ip9Var != null) {
            ip9Var.a(this.H);
            this.I = null;
        }
        this.G = true;
        a(false, new jib(this, (byte) 1));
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
        lib libVar = this.b;
        setContentView(libVar, layoutParams);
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
        libVar.setSystemUiVisibility(256);
        bm.m3(libVar, !eyb.I.o());
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        super.show();
        bm.m2(new ip9(this, (byte) 17), 14.0f);
        a(true, null);
    }
}
