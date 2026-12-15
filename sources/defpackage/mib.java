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
public final class mib extends Dialog {
    public float E;
    public ValueAnimator F;
    public boolean G;
    public wc6 H;
    public hp9 I;
    public final int a;
    public final iib b;
    public final u1 c;
    public final p91 d;
    public final ImageView e;
    public final kib f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final bc7 x;
    public final bc7 y;

    public mib(Context context, final int i) {
        super(context, 2131755352);
        s83 s83Var = new s83();
        this.h = new Rect();
        this.G = false;
        this.a = i;
        iib iibVar = new iib((byte) 0, context, this);
        this.b = iibVar;
        iibVar.setOnClickListener(new mra(this, (byte) 16));
        u1 u1Var = new u1((byte) 11, context, false);
        this.c = u1Var;
        u1Var.setOrientation(1);
        iibVar.addView(u1Var, h3f.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        jib jibVar = new jib(this, context);
        jibVar.setWillNotDraw(false);
        u1Var.addView(jibVar, h3f.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        jibVar.addView(frameLayout, h3f.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(hi6.M0(2131744190, null));
        textView.setTextColor(-1);
        zu2.r(textView, 1, 18.0f);
        TextView l = ct8.l(frameLayout, textView, h3f.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        l.setText(hi6.M0(2131744191, null));
        l.setTextColor(-8421505);
        l.setTextSize(1, 14.0f);
        frameLayout.addView(l, h3f.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        p91 p91Var = new p91(this, context);
        this.d = p91Var;
        jibVar.addView(p91Var, h3f.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        p91Var.addView(imageView, h3f.e(-1, -1, 119));
        kib kibVar = new kib(this, context, bm.p);
        this.f = kibVar;
        p91Var.addView(kibVar, h3f.e(-2, -2, 17));
        s06 I = s06.I(iibVar, s83Var, iibVar);
        bc7 bc7Var = new bc7(getContext(), 2131624142, hi6.M0(2131744201, null), 2131624141, hi6.M0(2131744200, null), s83Var);
        this.x = bc7Var;
        bc7Var.setOnClickListener(new View.OnClickListener(this) {
            public final mib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                mib mibVar = this.b;
                switch (b) {
                    case 0:
                        wc6 wc6Var = mibVar.H;
                        boolean z = wc6Var.f;
                        wc6Var.f = !z;
                        mibVar.x.a(z, true);
                        mibVar.f.b(i2, mibVar.H, true);
                        return;
                    default:
                        wc6 wc6Var2 = mibVar.H;
                        boolean z2 = wc6Var2.e;
                        wc6Var2.e = !z2;
                        mibVar.y.a(z2, true);
                        mibVar.f.b(i2, mibVar.H, true);
                        return;
                }
            }
        });
        I.q(bc7Var);
        bc7 bc7Var2 = new bc7(context, 2131624091, hi6.M0(2131748617, null), 2131624088, hi6.M0(2131748616, null), s83Var);
        this.y = bc7Var2;
        bc7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final mib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                mib mibVar = this.b;
                switch (b) {
                    case 0:
                        wc6 wc6Var = mibVar.H;
                        boolean z = wc6Var.f;
                        wc6Var.f = !z;
                        mibVar.x.a(z, true);
                        mibVar.f.b(i2, mibVar.H, true);
                        return;
                    default:
                        wc6 wc6Var2 = mibVar.H;
                        boolean z2 = wc6Var2.e;
                        wc6Var2.e = !z2;
                        mibVar.y.a(z2, true);
                        mibVar.f.b(i2, mibVar.H, true);
                        return;
                }
            }
        });
        I.q(bc7Var2);
        I.k();
        I.b(2131232367, hi6.M0(2131754203, null), new gib(this, (byte) 2), false);
        I.b(2131232118, hi6.M0(2131751320, null), new gib(this, (byte) 3), true);
        u1Var.addView(I.H, h3f.p(-2, -2, 0.0f, 85));
        iibVar.setFitsSystemWindows(true);
        iibVar.setOnApplyWindowInsetsListener(new lib(this));
    }

    public final void a(boolean z, gib gibVar) {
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
        ofFloat.addUpdateListener(new daa(this, (byte) 27));
        this.F.addListener(new nx(this, z, gibVar, (byte) 13));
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
        hp9 hp9Var = this.I;
        if (hp9Var != null) {
            hp9Var.a(this.H);
            this.I = null;
        }
        this.G = true;
        a(false, new gib(this, (byte) 1));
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
        iib iibVar = this.b;
        setContentView(iibVar, layoutParams);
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
        iibVar.setSystemUiVisibility(256);
        bm.m3(iibVar, !cyb.I.o());
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        super.show();
        bm.m2(new hp9(this, (byte) 17), 14.0f);
        a(true, null);
    }
}
