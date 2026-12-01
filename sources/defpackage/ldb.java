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
public final class ldb extends Dialog {
    public float E;
    public ValueAnimator F;
    public boolean G;
    public k96 H;
    public km9 I;
    public final int a;
    public final hdb b;
    public final u1 c;
    public final o81 d;
    public final ImageView e;
    public final jdb f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final b97 x;
    public final b97 y;

    public ldb(Context context, final int i) {
        super(context, 2131755352);
        d73 d73Var = new d73();
        this.h = new Rect();
        this.G = false;
        this.a = i;
        hdb hdbVar = new hdb((byte) 0, context, this);
        this.b = hdbVar;
        hdbVar.setOnClickListener(new mxa(this, (byte) 11));
        u1 u1Var = new u1((byte) 11, context, false);
        this.c = u1Var;
        u1Var.setOrientation(1);
        hdbVar.addView(u1Var, uxe.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        idb idbVar = new idb(this, context);
        idbVar.setWillNotDraw(false);
        u1Var.addView(idbVar, uxe.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        idbVar.addView(frameLayout, uxe.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(ve6.M0(2131744279, null));
        textView.setTextColor(-1);
        et2.s(textView, 1, 18.0f);
        TextView l = yo8.l(frameLayout, textView, uxe.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        l.setText(ve6.M0(2131744280, null));
        l.setTextColor(-8421505);
        l.setTextSize(1, 14.0f);
        frameLayout.addView(l, uxe.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        o81 o81Var = new o81(this, context);
        this.d = o81Var;
        idbVar.addView(o81Var, uxe.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        o81Var.addView(imageView, uxe.e(-1, -1, 119));
        jdb jdbVar = new jdb(this, context, gl.p);
        this.f = jdbVar;
        o81Var.addView(jdbVar, uxe.e(-2, -2, 17));
        ix5 I = ix5.I(hdbVar, d73Var, hdbVar);
        b97 b97Var = new b97(getContext(), 2131624141, ve6.M0(2131744290, null), 2131624140, ve6.M0(2131744289, null), d73Var);
        this.x = b97Var;
        b97Var.setOnClickListener(new View.OnClickListener(this) {
            public final ldb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                ldb ldbVar = this.b;
                switch (b) {
                    case 0:
                        k96 k96Var = ldbVar.H;
                        boolean z = k96Var.f;
                        k96Var.f = !z;
                        ldbVar.x.a(z, true);
                        ldbVar.f.b(i2, ldbVar.H, true);
                        return;
                    default:
                        k96 k96Var2 = ldbVar.H;
                        boolean z2 = k96Var2.e;
                        k96Var2.e = !z2;
                        ldbVar.y.a(z2, true);
                        ldbVar.f.b(i2, ldbVar.H, true);
                        return;
                }
            }
        });
        I.q(b97Var);
        b97 b97Var2 = new b97(context, 2131624090, ve6.M0(2131748645, null), 2131624087, ve6.M0(2131748644, null), d73Var);
        this.y = b97Var2;
        b97Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ldb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                ldb ldbVar = this.b;
                switch (b) {
                    case 0:
                        k96 k96Var = ldbVar.H;
                        boolean z = k96Var.f;
                        k96Var.f = !z;
                        ldbVar.x.a(z, true);
                        ldbVar.f.b(i2, ldbVar.H, true);
                        return;
                    default:
                        k96 k96Var2 = ldbVar.H;
                        boolean z2 = k96Var2.e;
                        k96Var2.e = !z2;
                        ldbVar.y.a(z2, true);
                        ldbVar.f.b(i2, ldbVar.H, true);
                        return;
                }
            }
        });
        I.q(b97Var2);
        I.k();
        I.b(2131232365, ve6.M0(2131754203, null), new fdb(this, (byte) 2), false);
        I.b(2131232116, ve6.M0(2131751318, null), new fdb(this, (byte) 3), true);
        u1Var.addView(I.F, uxe.p(-2, -2, 0.0f, 85));
        hdbVar.setFitsSystemWindows(true);
        hdbVar.setOnApplyWindowInsetsListener(new kdb(this));
    }

    public final void a(boolean z, fdb fdbVar) {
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
        ofFloat.addUpdateListener(new mia(this, (byte) 20));
        this.F.addListener(new pw(this, z, fdbVar, (byte) 13));
        this.F.setInterpolator(q53.h);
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
        km9 km9Var = this.I;
        if (km9Var != null) {
            km9Var.a(this.H);
            this.I = null;
        }
        this.G = true;
        a(false, new fdb(this, (byte) 1));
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
        hdb hdbVar = this.b;
        setContentView(hdbVar, layoutParams);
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
        hdbVar.setSystemUiVisibility(256);
        gl.k3(hdbVar, !ctb.I.o());
    }

    @Override
    public final void show() {
        if (!gl.L1(getContext())) {
            return;
        }
        super.show();
        gl.k2(new km9(this, (byte) 15), 14.0f);
        a(true, null);
    }
}
