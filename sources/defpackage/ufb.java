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
public final class ufb extends Dialog {
    public float E;
    public ValueAnimator F;
    public boolean G;
    public pa6 H;
    public pw9 I;
    public final int a;
    public final qfb b;
    public final u1 c;
    public final b91 d;
    public final ImageView e;
    public final sfb f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final fa7 x;
    public final fa7 y;

    public ufb(Context context, final int i) {
        super(context, 2131755352);
        w73 w73Var = new w73();
        this.h = new Rect();
        this.G = false;
        this.a = i;
        qfb qfbVar = new qfb((byte) 0, context, this);
        this.b = qfbVar;
        qfbVar.setOnClickListener(new dya(this, (byte) 12));
        u1 u1Var = new u1((byte) 11, context, false);
        this.c = u1Var;
        u1Var.setOrientation(1);
        qfbVar.addView(u1Var, j0f.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        rfb rfbVar = new rfb(this, context);
        rfbVar.setWillNotDraw(false);
        u1Var.addView(rfbVar, j0f.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        rfbVar.addView(frameLayout, j0f.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(ag6.M0(2131744228, null));
        textView.setTextColor(-1);
        zt2.s(textView, 1, 18.0f);
        TextView l = xq8.l(frameLayout, textView, j0f.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        l.setText(ag6.M0(2131744229, null));
        l.setTextColor(-8421505);
        l.setTextSize(1, 14.0f);
        frameLayout.addView(l, j0f.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        b91 b91Var = new b91(this, context);
        this.d = b91Var;
        rfbVar.addView(b91Var, j0f.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        b91Var.addView(imageView, j0f.e(-1, -1, 119));
        sfb sfbVar = new sfb(this, context, pl.p);
        this.f = sfbVar;
        b91Var.addView(sfbVar, j0f.e(-2, -2, 17));
        ny5 I = ny5.I(qfbVar, w73Var, qfbVar);
        fa7 fa7Var = new fa7(getContext(), 2131624141, ag6.M0(2131744239, null), 2131624140, ag6.M0(2131744238, null), w73Var);
        this.x = fa7Var;
        fa7Var.setOnClickListener(new View.OnClickListener(this) {
            public final ufb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                ufb ufbVar = this.b;
                switch (b) {
                    case 0:
                        pa6 pa6Var = ufbVar.H;
                        boolean z = pa6Var.f;
                        pa6Var.f = !z;
                        ufbVar.x.a(z, true);
                        ufbVar.f.b(i2, ufbVar.H, true);
                        return;
                    default:
                        pa6 pa6Var2 = ufbVar.H;
                        boolean z2 = pa6Var2.e;
                        pa6Var2.e = !z2;
                        ufbVar.y.a(z2, true);
                        ufbVar.f.b(i2, ufbVar.H, true);
                        return;
                }
            }
        });
        I.q(fa7Var);
        fa7 fa7Var2 = new fa7(context, 2131624090, ag6.M0(2131748642, null), 2131624087, ag6.M0(2131748641, null), w73Var);
        this.y = fa7Var2;
        fa7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ufb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                ufb ufbVar = this.b;
                switch (b) {
                    case 0:
                        pa6 pa6Var = ufbVar.H;
                        boolean z = pa6Var.f;
                        pa6Var.f = !z;
                        ufbVar.x.a(z, true);
                        ufbVar.f.b(i2, ufbVar.H, true);
                        return;
                    default:
                        pa6 pa6Var2 = ufbVar.H;
                        boolean z2 = pa6Var2.e;
                        pa6Var2.e = !z2;
                        ufbVar.y.a(z2, true);
                        ufbVar.f.b(i2, ufbVar.H, true);
                        return;
                }
            }
        });
        I.q(fa7Var2);
        I.k();
        I.b(2131232365, ag6.M0(2131754203, null), new ofb(this, (byte) 2), false);
        I.b(2131232116, ag6.M0(2131751318, null), new ofb(this, (byte) 3), true);
        u1Var.addView(I.G, j0f.p(-2, -2, 0.0f, 85));
        qfbVar.setFitsSystemWindows(true);
        qfbVar.setOnApplyWindowInsetsListener(new tfb(this));
    }

    public final void a(boolean z, ofb ofbVar) {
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
        ofFloat.addUpdateListener(new saa(this, (byte) 24));
        this.F.addListener(new dx(this, z, ofbVar, (byte) 13));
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
        pw9 pw9Var = this.I;
        if (pw9Var != null) {
            pw9Var.a(this.H);
            this.I = null;
        }
        this.G = true;
        a(false, new ofb(this, (byte) 1));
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
        qfb qfbVar = this.b;
        setContentView(qfbVar, layoutParams);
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
        qfbVar.setSystemUiVisibility(256);
        pl.l3(qfbVar, !lvb.I.o());
    }

    @Override
    public final void show() {
        if (!pl.M1(getContext())) {
            return;
        }
        super.show();
        pl.l2(new pw9(this, (byte) 14), 14.0f);
        a(true, null);
    }
}
