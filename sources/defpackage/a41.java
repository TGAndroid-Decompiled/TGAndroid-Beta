package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class a41 extends x21 implements tue {
    public final wue a;
    public Runnable b;
    public Runnable c;
    public c41 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public a41(wue wueVar, Context context, boolean z, boolean z2) {
        super(context);
        int v0;
        float f;
        float f2;
        this.a = wueVar;
        int i = ave.pj;
        if (wueVar != null) {
            v0 = wueVar.h(i);
        } else {
            v0 = ave.v0(null, i, false);
        }
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(ave.d0((v0 & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            os2.t(textView, 1, 14.0f);
            qp8.y(textView, i, wueVar, null, 2131743298);
            textView.setGravity(16);
            if (z2) {
                f = 34.0f;
            } else {
                f = 12.0f;
            }
            if (rf6.a0) {
                f2 = 12.0f;
            } else {
                f2 = f;
                f = 12.0f;
            }
            mei.a(textView, f2, 8.0f, f, 8.0f);
            addView(textView, g2i.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231007);
            bwe.s(imageView, i, wueVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(ave.d0((v0 & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            mei.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, g2i.h(56.0f, 48.0f, 16));
        }
        setOnClickListener(new j1(this, (byte) 26));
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
    public final void d(c41 c41Var) {
        this.d = c41Var;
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
            c41 c41Var = this.d;
            if (c41Var != null) {
                c41Var.b();
            }
        }
    }

    @Override
    public final void updateColors() {
        int v0;
        Drawable drawable;
        try {
            int i = ave.pj;
            wue wueVar = this.a;
            if (wueVar != null) {
                v0 = wueVar.h(i);
            } else {
                v0 = ave.v0(null, i, false);
            }
            int i2 = (v0 & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                ave.G1(drawable, i2, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                ave.G1(drawable2, i2, true);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public a41(wue wueVar, Context context, boolean z) {
        this(wueVar, context, z, !z);
    }
}
