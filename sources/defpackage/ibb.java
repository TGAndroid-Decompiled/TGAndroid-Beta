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
public final class ibb extends Dialog {
    public float E;
    public ValueAnimator F;
    public boolean G;
    public e86 H;
    public kk9 I;
    public final int a;
    public final ebb b;
    public final u1 c;
    public final d91 d;
    public final ImageView e;
    public final gbb f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final s77 x;
    public final s77 y;

    public ibb(Context context, final int i) {
        super(context, 2131755352);
        f73 f73Var = new f73();
        this.h = new Rect();
        this.G = false;
        this.a = i;
        ebb ebbVar = new ebb((byte) 0, context, this);
        this.b = ebbVar;
        ebbVar.setOnClickListener(new ama(this, (byte) 14));
        u1 u1Var = new u1((byte) 11, context, false);
        this.c = u1Var;
        u1Var.setOrientation(1);
        ebbVar.addView(u1Var, dve.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        fbb fbbVar = new fbb(this, context);
        fbbVar.setWillNotDraw(false);
        u1Var.addView(fbbVar, dve.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        fbbVar.addView(frameLayout, dve.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(nd6.M0(2131744255, null));
        textView.setTextColor(-1);
        ht2.t(textView, 1, 18.0f);
        TextView l = um8.l(frameLayout, textView, dve.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        l.setText(nd6.M0(2131744256, null));
        l.setTextColor(-8421505);
        l.setTextSize(1, 14.0f);
        frameLayout.addView(l, dve.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        d91 d91Var = new d91(this, context);
        this.d = d91Var;
        fbbVar.addView(d91Var, dve.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        d91Var.addView(imageView, dve.e(-1, -1, 119));
        gbb gbbVar = new gbb(this, context, hm.p);
        this.f = gbbVar;
        d91Var.addView(gbbVar, dve.e(-2, -2, 17));
        bw5 G = bw5.G(ebbVar, f73Var, ebbVar);
        s77 s77Var = new s77(getContext(), 2131624139, nd6.M0(2131744266, null), 2131624138, nd6.M0(2131744265, null), f73Var);
        this.x = s77Var;
        s77Var.setOnClickListener(new View.OnClickListener(this) {
            public final ibb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                ibb ibbVar = this.b;
                switch (b) {
                    case 0:
                        e86 e86Var = ibbVar.H;
                        boolean z = e86Var.f;
                        e86Var.f = !z;
                        ibbVar.x.a(z, true);
                        ibbVar.f.b(i2, ibbVar.H, true);
                        return;
                    default:
                        e86 e86Var2 = ibbVar.H;
                        boolean z2 = e86Var2.e;
                        e86Var2.e = !z2;
                        ibbVar.y.a(z2, true);
                        ibbVar.f.b(i2, ibbVar.H, true);
                        return;
                }
            }
        });
        G.p(s77Var);
        s77 s77Var2 = new s77(context, 2131624090, nd6.M0(2131748621, null), 2131624087, nd6.M0(2131748620, null), f73Var);
        this.y = s77Var2;
        s77Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ibb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                ibb ibbVar = this.b;
                switch (b) {
                    case 0:
                        e86 e86Var = ibbVar.H;
                        boolean z = e86Var.f;
                        e86Var.f = !z;
                        ibbVar.x.a(z, true);
                        ibbVar.f.b(i2, ibbVar.H, true);
                        return;
                    default:
                        e86 e86Var2 = ibbVar.H;
                        boolean z2 = e86Var2.e;
                        e86Var2.e = !z2;
                        ibbVar.y.a(z2, true);
                        ibbVar.f.b(i2, ibbVar.H, true);
                        return;
                }
            }
        });
        G.p(s77Var2);
        G.j();
        G.b(2131232363, nd6.M0(2131754179, null), new cbb(this, (byte) 2), false);
        G.b(2131232114, nd6.M0(2131751294, null), new cbb(this, (byte) 3), true);
        u1Var.addView(G.A, dve.p(-2, -2, 0.0f, 85));
        ebbVar.setFitsSystemWindows(true);
        ebbVar.setOnApplyWindowInsetsListener(new hbb(this));
    }

    public final void a(boolean z, cbb cbbVar) {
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
        ofFloat.addUpdateListener(new pia(this, (byte) 18));
        this.F.addListener(new qx(this, z, cbbVar, (byte) 13));
        this.F.setInterpolator(r53.h);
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
        kk9 kk9Var = this.I;
        if (kk9Var != null) {
            kk9Var.a(this.H);
            this.I = null;
        }
        this.G = true;
        a(false, new cbb(this, (byte) 1));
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
        ebb ebbVar = this.b;
        setContentView(ebbVar, layoutParams);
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
        ebbVar.setSystemUiVisibility(256);
        hm.j3(ebbVar, !brb.I.o());
    }

    @Override
    public final void show() {
        if (!hm.K1(getContext())) {
            return;
        }
        super.show();
        hm.j2(new kk9(this, (byte) 15), 14.0f);
        a(true, null);
    }
}
