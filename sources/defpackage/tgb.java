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
public final class tgb extends Dialog {
    public float H;
    public ValueAnimator I;
    public boolean J;
    public bd6 K;
    public mo9 L;
    public final int a;
    public final j1b b;
    public final t1 c;
    public final u91 d;
    public final ImageView e;
    public final rgb f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final vb7 x;
    public final vb7 y;

    public tgb(Context context, final int i) {
        super(context, 2131755352);
        x73 x73Var = new x73();
        this.h = new Rect();
        this.J = false;
        this.a = i;
        j1b j1bVar = new j1b((byte) 4, context, this);
        this.b = j1bVar;
        j1bVar.setOnClickListener(new dja(this, (byte) 20));
        t1 t1Var = new t1((byte) 14, context, false);
        this.c = t1Var;
        t1Var.setOrientation(1);
        j1bVar.addView(t1Var, nqh.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        qgb qgbVar = new qgb(this, context);
        qgbVar.setWillNotDraw(false);
        t1Var.addView(qgbVar, nqh.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        qgbVar.addView(frameLayout, nqh.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131744083, null));
        textView.setTextColor(-1);
        du2.t(textView, 1, 18.0f);
        TextView m = vs8.m(frameLayout, textView, nqh.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        m.setText(ki6.M0(2131744084, null));
        m.setTextColor(-8421505);
        m.setTextSize(1, 14.0f);
        frameLayout.addView(m, nqh.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        u91 u91Var = new u91(this, context);
        this.d = u91Var;
        qgbVar.addView(u91Var, nqh.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        u91Var.addView(imageView, nqh.e(-1, -1, 119));
        rgb rgbVar = new rgb(this, context, nm.p);
        this.f = rgbVar;
        u91Var.addView(rgbVar, nqh.e(-2, -2, 17));
        g16 I = g16.I(j1bVar, x73Var, j1bVar);
        vb7 vb7Var = new vb7(getContext(), 2131624159, ki6.M0(2131744094, null), 2131624158, ki6.M0(2131744093, null), x73Var);
        this.x = vb7Var;
        vb7Var.setOnClickListener(new View.OnClickListener(this) {
            public final tgb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                tgb tgbVar = this.b;
                switch (b) {
                    case 0:
                        bd6 bd6Var = tgbVar.K;
                        boolean z = bd6Var.f;
                        bd6Var.f = !z;
                        tgbVar.x.a(z, true);
                        tgbVar.f.b(i2, tgbVar.K, true);
                        return;
                    default:
                        bd6 bd6Var2 = tgbVar.K;
                        boolean z2 = bd6Var2.e;
                        bd6Var2.e = !z2;
                        tgbVar.y.a(z2, true);
                        tgbVar.f.b(i2, tgbVar.K, true);
                        return;
                }
            }
        });
        I.q(vb7Var);
        vb7 vb7Var2 = new vb7(context, 2131624108, ki6.M0(2131748538, null), 2131624105, ki6.M0(2131748537, null), x73Var);
        this.y = vb7Var2;
        vb7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final tgb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                int i2 = i;
                tgb tgbVar = this.b;
                switch (b) {
                    case 0:
                        bd6 bd6Var = tgbVar.K;
                        boolean z = bd6Var.f;
                        bd6Var.f = !z;
                        tgbVar.x.a(z, true);
                        tgbVar.f.b(i2, tgbVar.K, true);
                        return;
                    default:
                        bd6 bd6Var2 = tgbVar.K;
                        boolean z2 = bd6Var2.e;
                        bd6Var2.e = !z2;
                        tgbVar.y.a(z2, true);
                        tgbVar.f.b(i2, tgbVar.K, true);
                        return;
                }
            }
        });
        I.q(vb7Var2);
        I.k();
        I.b(2131232372, ki6.M0(2131754171, null), new ngb(this, (byte) 2), false);
        I.b(2131232123, ki6.M0(2131751284, null), new ngb(this, (byte) 3), true);
        t1Var.addView(I.H, nqh.p(-2, -2, 0.0f, 85));
        j1bVar.setFitsSystemWindows(true);
        j1bVar.setOnApplyWindowInsetsListener(new sgb(this));
    }

    public final void a(boolean z, ngb ngbVar) {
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
        ofFloat.addUpdateListener(new ogb(this, (byte) 0));
        this.I.addListener(new yx(this, z, ngbVar, (byte) 13));
        this.I.setInterpolator(h63.h);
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
        mo9 mo9Var = this.L;
        if (mo9Var != null) {
            mo9Var.a(this.K);
            this.L = null;
        }
        this.J = true;
        a(false, new ngb(this, (byte) 1));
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
        j1b j1bVar = this.b;
        setContentView(j1bVar, layoutParams);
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
        j1bVar.setSystemUiVisibility(256);
        nm.o3(j1bVar, !aje.I.o());
    }

    @Override
    public final void show() {
        if (!nm.O1(getContext())) {
            return;
        }
        super.show();
        nm.n2(new mo9(this, (byte) 19), 14.0f);
        a(true, null);
    }
}
