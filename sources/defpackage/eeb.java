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
public final class eeb extends Dialog {
    public float E;
    public ValueAnimator F;
    public boolean G;
    public da6 H;
    public an9 I;
    public final int a;
    public final aeb b;
    public final u1 c;
    public final a91 d;
    public final ImageView e;
    public final ceb f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final t97 x;
    public final t97 y;

    public eeb(Context context, final int i) {
        super(context, 2131755352);
        w73 w73Var = new w73();
        this.h = new Rect();
        this.G = false;
        this.a = i;
        aeb aebVar = new aeb((byte) 0, context, this);
        this.b = aebVar;
        aebVar.setOnClickListener(new fya(this, (byte) 11));
        u1 u1Var = new u1((byte) 11, context, false);
        this.c = u1Var;
        u1Var.setOrientation(1);
        aebVar.addView(u1Var, sye.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        beb bebVar = new beb(this, context);
        bebVar.setWillNotDraw(false);
        u1Var.addView(bebVar, sye.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        bebVar.addView(frameLayout, sye.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(of6.M0(2131744273, null));
        textView.setTextColor(-1);
        wt2.t(textView, 1, 18.0f);
        TextView l = np8.l(frameLayout, textView, sye.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        l.setText(of6.M0(2131744274, null));
        l.setTextColor(-8421505);
        l.setTextSize(1, 14.0f);
        frameLayout.addView(l, sye.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        a91 a91Var = new a91(this, context);
        this.d = a91Var;
        bebVar.addView(a91Var, sye.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        a91Var.addView(imageView, sye.e(-1, -1, 119));
        ceb cebVar = new ceb(this, context, ol.p);
        this.f = cebVar;
        a91Var.addView(cebVar, sye.e(-2, -2, 17));
        by5 I = by5.I(aebVar, w73Var, aebVar);
        t97 t97Var = new t97(getContext(), 2131624141, of6.M0(2131744284, null), 2131624140, of6.M0(2131744283, null), w73Var);
        this.x = t97Var;
        t97Var.setOnClickListener(new View.OnClickListener(this) {
            public final eeb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                eeb eebVar = this.b;
                switch (b) {
                    case 0:
                        da6 da6Var = eebVar.H;
                        boolean z = da6Var.f;
                        da6Var.f = !z;
                        eebVar.x.a(z, true);
                        eebVar.f.b(i2, eebVar.H, true);
                        return;
                    default:
                        da6 da6Var2 = eebVar.H;
                        boolean z2 = da6Var2.e;
                        da6Var2.e = !z2;
                        eebVar.y.a(z2, true);
                        eebVar.f.b(i2, eebVar.H, true);
                        return;
                }
            }
        });
        I.q(t97Var);
        t97 t97Var2 = new t97(context, 2131624090, of6.M0(2131748642, null), 2131624087, of6.M0(2131748641, null), w73Var);
        this.y = t97Var2;
        t97Var2.setOnClickListener(new View.OnClickListener(this) {
            public final eeb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                eeb eebVar = this.b;
                switch (b) {
                    case 0:
                        da6 da6Var = eebVar.H;
                        boolean z = da6Var.f;
                        da6Var.f = !z;
                        eebVar.x.a(z, true);
                        eebVar.f.b(i2, eebVar.H, true);
                        return;
                    default:
                        da6 da6Var2 = eebVar.H;
                        boolean z2 = da6Var2.e;
                        da6Var2.e = !z2;
                        eebVar.y.a(z2, true);
                        eebVar.f.b(i2, eebVar.H, true);
                        return;
                }
            }
        });
        I.q(t97Var2);
        I.k();
        I.b(2131232365, of6.M0(2131754203, null), new ydb(this, (byte) 2), false);
        I.b(2131232116, of6.M0(2131751318, null), new ydb(this, (byte) 3), true);
        u1Var.addView(I.F, sye.p(-2, -2, 0.0f, 85));
        aebVar.setFitsSystemWindows(true);
        aebVar.setOnApplyWindowInsetsListener(new deb(this));
    }

    public final void a(boolean z, ydb ydbVar) {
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
        ofFloat.addUpdateListener(new cja(this, (byte) 20));
        this.F.addListener(new cx(this, z, ydbVar, (byte) 13));
        this.F.setInterpolator(j63.h);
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
        an9 an9Var = this.I;
        if (an9Var != null) {
            an9Var.a(this.H);
            this.I = null;
        }
        this.G = true;
        a(false, new ydb(this, (byte) 1));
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
        aeb aebVar = this.b;
        setContentView(aebVar, layoutParams);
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
        aebVar.setSystemUiVisibility(256);
        ol.k3(aebVar, !wtb.I.o());
    }

    @Override
    public final void show() {
        if (!ol.L1(getContext())) {
            return;
        }
        super.show();
        ol.k2(new an9(this, (byte) 15), 14.0f);
        a(true, null);
    }
}
