package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class r31 extends n21 implements ptb {
    public final stb a;
    public Runnable b;
    public Runnable c;
    public t31 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public r31(stb stbVar, Context context, boolean z, boolean z2) {
        super(context);
        int w0;
        float f;
        float f2;
        this.a = stbVar;
        int i = xtb.xj;
        if (stbVar != null) {
            w0 = stbVar.i(i);
        } else {
            w0 = xtb.w0(null, i, false);
        }
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(xtb.f0((w0 & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            wt2.t(textView, 1, 14.0f);
            op8.x(textView, i, stbVar, null, 2131743526);
            textView.setGravity(16);
            if (z2) {
                f = 34.0f;
            } else {
                f = 12.0f;
            }
            if (pf6.a0) {
                f2 = 12.0f;
            } else {
                f2 = f;
                f = 12.0f;
            }
            j9f.a(textView, f2, 8.0f, f, 8.0f);
            addView(textView, tye.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231006);
            vub.s(imageView, i, stbVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(xtb.f0((w0 & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            j9f.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, tye.h(56.0f, 48.0f, 16));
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
    public final void d(t31 t31Var) {
        this.d = t31Var;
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
            t31 t31Var = this.d;
            if (t31Var != null) {
                t31Var.b();
            }
        }
    }

    @Override
    public final void updateColors() {
        int w0;
        Drawable drawable;
        try {
            int i = xtb.xj;
            stb stbVar = this.a;
            if (stbVar != null) {
                w0 = stbVar.i(i);
            } else {
                w0 = xtb.w0(null, i, false);
            }
            int i2 = (w0 & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                xtb.F1(drawable, i2, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                xtb.F1(drawable2, i2, true);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public r31(stb stbVar, Context context, boolean z) {
        this(stbVar, context, z, !z);
    }
}
