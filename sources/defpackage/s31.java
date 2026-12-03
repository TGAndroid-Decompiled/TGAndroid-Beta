package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class s31 extends o21 implements ptb {
    public final stb a;
    public Runnable b;
    public Runnable c;
    public u31 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public s31(stb stbVar, Context context, boolean z, boolean z2) {
        super(context);
        int w0;
        float f;
        float f2;
        this.a = stbVar;
        int i = wtb.xj;
        if (stbVar != null) {
            w0 = stbVar.i(i);
        } else {
            w0 = wtb.w0(null, i, false);
        }
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(wtb.f0((w0 & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            zt2.s(textView, 1, 14.0f);
            op8.x(textView, i, stbVar, null, 2131743523);
            textView.setGravity(16);
            if (z2) {
                f = 34.0f;
            } else {
                f = 12.0f;
            }
            if (qf6.a0) {
                f2 = 12.0f;
            } else {
                f2 = f;
                f = 12.0f;
            }
            i9f.a(textView, f2, 8.0f, f, 8.0f);
            addView(textView, sye.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231006);
            uub.s(imageView, i, stbVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(wtb.f0((w0 & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            i9f.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, sye.h(56.0f, 48.0f, 16));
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
    public final void d(u31 u31Var) {
        this.d = u31Var;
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
            u31 u31Var = this.d;
            if (u31Var != null) {
                u31Var.b();
            }
        }
    }

    @Override
    public final void updateColors() {
        int w0;
        Drawable drawable;
        try {
            int i = wtb.xj;
            stb stbVar = this.a;
            if (stbVar != null) {
                w0 = stbVar.i(i);
            } else {
                w0 = wtb.w0(null, i, false);
            }
            int i2 = (w0 & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                wtb.F1(drawable, i2, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                wtb.F1(drawable2, i2, true);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public s31(stb stbVar, Context context, boolean z) {
        this(stbVar, context, z, !z);
    }
}
