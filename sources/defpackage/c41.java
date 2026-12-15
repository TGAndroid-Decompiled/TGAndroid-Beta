package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class c41 extends y21 implements zxb {
    public final cyb a;
    public Runnable b;
    public Runnable c;
    public e41 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public c41(cyb cybVar, Context context, boolean z, boolean z2) {
        super(context);
        int v0;
        float f;
        float f2;
        this.a = cybVar;
        int i = gyb.pj;
        if (cybVar != null) {
            v0 = cybVar.i(i);
        } else {
            v0 = gyb.v0(null, i, false);
        }
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(gyb.c0((v0 & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            zu2.r(textView, 1, 14.0f);
            ft8.y(textView, i, cybVar, null, 2131743443);
            textView.setGravity(16);
            if (z2) {
                f = 34.0f;
            } else {
                f = 12.0f;
            }
            if (ki6.a0) {
                f2 = 12.0f;
            } else {
                f2 = f;
                f = 12.0f;
            }
            aef.a(textView, f2, 8.0f, f, 8.0f);
            addView(textView, l3f.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231006);
            izb.s(imageView, i, cybVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(gyb.c0((v0 & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            aef.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, l3f.h(56.0f, 48.0f, 16));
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
    public final void d(e41 e41Var) {
        this.d = e41Var;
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
            e41 e41Var = this.d;
            if (e41Var != null) {
                e41Var.b();
            }
        }
    }

    @Override
    public final void updateColors() {
        int v0;
        Drawable drawable;
        try {
            int i = gyb.pj;
            cyb cybVar = this.a;
            if (cybVar != null) {
                v0 = cybVar.i(i);
            } else {
                v0 = gyb.v0(null, i, false);
            }
            int i2 = (v0 & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                gyb.F1(drawable, i2, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                gyb.F1(drawable2, i2, true);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public c41(cyb cybVar, Context context, boolean z) {
        this(cybVar, context, z, !z);
    }
}
