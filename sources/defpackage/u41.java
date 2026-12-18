package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class u41 extends q31 implements c6c {
    public final f6c a;
    public Runnable b;
    public Runnable c;
    public w41 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public u41(f6c f6cVar, Context context, boolean z, boolean z2) {
        super(context);
        int v0;
        float f;
        float f2;
        this.a = f6cVar;
        int i = j6c.pj;
        if (f6cVar != null) {
            v0 = f6cVar.i(i);
        } else {
            v0 = j6c.v0(null, i, false);
        }
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(j6c.c0((v0 & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            xv2.t(textView, 1, 14.0f);
            wz8.y(textView, i, f6cVar, null, 2131743407);
            textView.setGravity(16);
            if (z2) {
                f = 34.0f;
            } else {
                f = 12.0f;
            }
            if (on6.a0) {
                f2 = 12.0f;
            } else {
                f2 = f;
                f = 12.0f;
            }
            wof.a(textView, f2, 8.0f, f, 8.0f);
            addView(textView, zdf.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231006);
            m7c.s(imageView, i, f6cVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(j6c.c0((v0 & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            wof.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, zdf.h(56.0f, 48.0f, 16));
        }
        setOnClickListener(new j1(this, (byte) 25));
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
    public final void d(w41 w41Var) {
        this.d = w41Var;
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
            w41 w41Var = this.d;
            if (w41Var != null) {
                w41Var.b();
            }
        }
    }

    @Override
    public final void updateColors() {
        int v0;
        Drawable drawable;
        try {
            int i = j6c.pj;
            f6c f6cVar = this.a;
            if (f6cVar != null) {
                v0 = f6cVar.i(i);
            } else {
                v0 = j6c.v0(null, i, false);
            }
            int i2 = (v0 & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                j6c.F1(drawable, i2, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                j6c.F1(drawable2, i2, true);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public u41(f6c f6cVar, Context context, boolean z) {
        this(f6cVar, context, z, !z);
    }
}
