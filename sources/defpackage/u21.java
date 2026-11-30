package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class u21 extends q11 implements qrb {
    public final trb a;
    public Runnable b;
    public Runnable c;
    public w21 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public u21(trb trbVar, Context context, boolean z, boolean z2) {
        super(context);
        int w0;
        float f;
        float f2;
        this.a = trbVar;
        int i = xrb.xj;
        if (trbVar != null) {
            w0 = trbVar.h(i);
        } else {
            w0 = xrb.w0(null, i, false);
        }
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(xrb.f0((w0 & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            ls2.s(textView, 1, 14.0f);
            tn8.x(textView, i, trbVar, null, 2131743532);
            textView.setGravity(16);
            if (z2) {
                f = 34.0f;
            } else {
                f = 12.0f;
            }
            if (xd6.a0) {
                f2 = 12.0f;
            } else {
                f2 = f;
                f = 12.0f;
            }
            d7f.a(textView, f2, 8.0f, f, 8.0f);
            addView(textView, rwe.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231006);
            vsb.s(imageView, i, trbVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(xrb.f0((w0 & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            d7f.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, rwe.h(56.0f, 48.0f, 16));
        }
        setOnClickListener(new k1(this, (byte) 24));
    }

    @Override
    public final void c() {
        this.d = null;
        Runnable runnable = this.c;
        if (runnable != null && !this.f) {
            runnable.run();
        }
    }

    @Override
    public final void d(w21 w21Var) {
        this.d = w21Var;
    }

    public final void e(String str) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final void f() {
        if (this.d != null) {
            this.f = true;
            Runnable runnable = this.b;
            if (runnable != null) {
                runnable.run();
            }
            w21 w21Var = this.d;
            if (w21Var != null) {
                w21Var.b();
            }
        }
    }

    @Override
    public final void updateColors() {
        int w0;
        Drawable drawable;
        try {
            int i = xrb.xj;
            trb trbVar = this.a;
            if (trbVar != null) {
                w0 = trbVar.h(i);
            } else {
                w0 = xrb.w0(null, i, false);
            }
            int i2 = (w0 & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                xrb.F1(drawable, i2, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                xrb.F1(drawable2, i2, true);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public u21(trb trbVar, Context context, boolean z) {
        this(trbVar, context, z, !z);
    }
}
