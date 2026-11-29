package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class t31 extends p21 implements tqb {
    public final wqb a;
    public Runnable b;
    public Runnable c;
    public v31 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public t31(wqb wqbVar, Context context, boolean z, boolean z2) {
        super(context);
        int w0;
        float f;
        float f2;
        this.a = wqbVar;
        int i = brb.xj;
        if (wqbVar != null) {
            w0 = wqbVar.h(i);
        } else {
            w0 = brb.w0(null, i, false);
        }
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(brb.f0((w0 & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            ht2.t(textView, 1, 14.0f);
            um8.x(textView, i, wqbVar, null, 2131743508);
            textView.setGravity(16);
            if (z2) {
                f = 34.0f;
            } else {
                f = 12.0f;
            }
            if (nd6.a0) {
                f2 = 12.0f;
            } else {
                f2 = f;
                f = 12.0f;
            }
            w5f.a(textView, f2, 8.0f, f, 8.0f);
            addView(textView, dve.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231004);
            asb.s(imageView, i, wqbVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(brb.f0((w0 & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            w5f.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, dve.h(56.0f, 48.0f, 16));
        }
        setOnClickListener(new k1(this, (byte) 25));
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
    public final void d(v31 v31Var) {
        this.d = v31Var;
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
            v31 v31Var = this.d;
            if (v31Var != null) {
                v31Var.b();
            }
        }
    }

    @Override
    public final void updateColors() {
        int w0;
        Drawable drawable;
        try {
            int i = brb.xj;
            wqb wqbVar = this.a;
            if (wqbVar != null) {
                w0 = wqbVar.h(i);
            } else {
                w0 = brb.w0(null, i, false);
            }
            int i2 = (w0 & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                brb.F1(drawable, i2, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                brb.F1(drawable2, i2, true);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public t31(wqb wqbVar, Context context, boolean z) {
        this(wqbVar, context, z, !z);
    }
}
