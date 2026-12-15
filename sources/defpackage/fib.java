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
public final class fib extends Dialog {
    public float E;
    public ValueAnimator F;
    public boolean G;
    public uc6 H;
    public kq9 I;
    public final int a;
    public final bib b;
    public final u1 c;
    public final p91 d;
    public final ImageView e;
    public final dib f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final xb7 x;
    public final xb7 y;

    public fib(Context context, final int i) {
        super(context, 2131755352);
        s83 s83Var = new s83();
        this.h = new Rect();
        this.G = false;
        this.a = i;
        bib bibVar = new bib((byte) 0, context, this);
        this.b = bibVar;
        bibVar.setOnClickListener(new jra(this, (byte) 16));
        u1 u1Var = new u1((byte) 11, context, false);
        this.c = u1Var;
        u1Var.setOrientation(1);
        bibVar.addView(u1Var, x2f.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        cib cibVar = new cib(this, context);
        cibVar.setWillNotDraw(false);
        u1Var.addView(cibVar, x2f.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        cibVar.addView(frameLayout, x2f.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(fi6.M0(2131744190, null));
        textView.setTextColor(-1);
        zu2.r(textView, 1, 18.0f);
        TextView l = zs8.l(frameLayout, textView, x2f.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        l.setText(fi6.M0(2131744191, null));
        l.setTextColor(-8421505);
        l.setTextSize(1, 14.0f);
        frameLayout.addView(l, x2f.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        p91 p91Var = new p91(this, context);
        this.d = p91Var;
        cibVar.addView(p91Var, x2f.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        p91Var.addView(imageView, x2f.e(-1, -1, 119));
        dib dibVar = new dib(this, context, bm.p);
        this.f = dibVar;
        p91Var.addView(dibVar, x2f.e(-2, -2, 17));
        q06 I = q06.I(bibVar, s83Var, bibVar);
        xb7 xb7Var = new xb7(getContext(), 2131624142, fi6.M0(2131744201, null), 2131624141, fi6.M0(2131744200, null), s83Var);
        this.x = xb7Var;
        xb7Var.setOnClickListener(new View.OnClickListener(this) {
            public final fib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                fib fibVar = this.b;
                switch (b) {
                    case 0:
                        uc6 uc6Var = fibVar.H;
                        boolean z = uc6Var.f;
                        uc6Var.f = !z;
                        fibVar.x.a(z, true);
                        fibVar.f.b(i2, fibVar.H, true);
                        return;
                    default:
                        uc6 uc6Var2 = fibVar.H;
                        boolean z2 = uc6Var2.e;
                        uc6Var2.e = !z2;
                        fibVar.y.a(z2, true);
                        fibVar.f.b(i2, fibVar.H, true);
                        return;
                }
            }
        });
        I.q(xb7Var);
        xb7 xb7Var2 = new xb7(context, 2131624091, fi6.M0(2131748617, null), 2131624088, fi6.M0(2131748616, null), s83Var);
        this.y = xb7Var2;
        xb7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final fib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                fib fibVar = this.b;
                switch (b) {
                    case 0:
                        uc6 uc6Var = fibVar.H;
                        boolean z = uc6Var.f;
                        uc6Var.f = !z;
                        fibVar.x.a(z, true);
                        fibVar.f.b(i2, fibVar.H, true);
                        return;
                    default:
                        uc6 uc6Var2 = fibVar.H;
                        boolean z2 = uc6Var2.e;
                        uc6Var2.e = !z2;
                        fibVar.y.a(z2, true);
                        fibVar.f.b(i2, fibVar.H, true);
                        return;
                }
            }
        });
        I.q(xb7Var2);
        I.k();
        I.b(2131232367, fi6.M0(2131754203, null), new zhb(this, (byte) 2), false);
        I.b(2131232118, fi6.M0(2131751320, null), new zhb(this, (byte) 3), true);
        u1Var.addView(I.H, x2f.p(-2, -2, 0.0f, 85));
        bibVar.setFitsSystemWindows(true);
        bibVar.setOnApplyWindowInsetsListener(new eib(this));
    }

    public final void a(boolean z, zhb zhbVar) {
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
        ofFloat.addUpdateListener(new aaa(this, (byte) 27));
        this.F.addListener(new nx(this, z, zhbVar, (byte) 13));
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
        kq9 kq9Var = this.I;
        if (kq9Var != null) {
            kq9Var.a(this.H);
            this.I = null;
        }
        this.G = true;
        a(false, new zhb(this, (byte) 1));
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
        bib bibVar = this.b;
        setContentView(bibVar, layoutParams);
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
        bibVar.setSystemUiVisibility(256);
        bm.m3(bibVar, !vxb.I.o());
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        super.show();
        bm.m2(new kq9(this, (byte) 16), 14.0f);
        a(true, null);
    }
}
