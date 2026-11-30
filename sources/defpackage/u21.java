package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class u21 extends q11 implements hqb {
    public final kqb a;
    public Runnable b;
    public Runnable c;
    public w21 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public u21(kqb kqbVar, Context context, boolean z, boolean z2) {
        super(context);
        int w0;
        float f;
        float f2;
        this.a = kqbVar;
        int i = pqb.xj;
        if (kqbVar != null) {
            w0 = kqbVar.h(i);
        } else {
            w0 = pqb.w0(null, i, false);
        }
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(pqb.f0((w0 & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            ks2.t(textView, 1, 14.0f);
            km8.x(textView, i, kqbVar, null, 2131743532);
            textView.setGravity(16);
            if (z2) {
                f = 34.0f;
            } else {
                f = 12.0f;
            }
            if (sc6.a0) {
                f2 = 12.0f;
            } else {
                f2 = f;
                f = 12.0f;
            }
            k5f.a(textView, f2, 8.0f, f, 8.0f);
            addView(textView, que.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231006);
            nrb.s(imageView, i, kqbVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(pqb.f0((w0 & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            k5f.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, que.h(56.0f, 48.0f, 16));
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
            int i = pqb.xj;
            kqb kqbVar = this.a;
            if (kqbVar != null) {
                w0 = kqbVar.h(i);
            } else {
                w0 = pqb.w0(null, i, false);
            }
            int i2 = (w0 & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                pqb.F1(drawable, i2, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                pqb.F1(drawable2, i2, true);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public u21(kqb kqbVar, Context context, boolean z) {
        this(kqbVar, context, z, !z);
    }
}
