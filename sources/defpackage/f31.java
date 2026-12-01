package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class f31 extends b21 implements vsb {
    public final ysb a;
    public Runnable b;
    public Runnable c;
    public h31 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public f31(ysb ysbVar, Context context, boolean z, boolean z2) {
        super(context);
        int w0;
        float f;
        float f2;
        this.a = ysbVar;
        int i = ctb.xj;
        if (ysbVar != null) {
            w0 = ysbVar.i(i);
        } else {
            w0 = ctb.w0(null, i, false);
        }
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(ctb.f0((w0 & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            et2.s(textView, 1, 14.0f);
            yo8.x(textView, i, ysbVar, null, 2131743532);
            textView.setGravity(16);
            if (z2) {
                f = 34.0f;
            } else {
                f = 12.0f;
            }
            if (ve6.a0) {
                f2 = 12.0f;
            } else {
                f2 = f;
                f = 12.0f;
            }
            i8f.a(textView, f2, 8.0f, f, 8.0f);
            addView(textView, uxe.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231006);
            aub.s(imageView, i, ysbVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(ctb.f0((w0 & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            i8f.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, uxe.h(56.0f, 48.0f, 16));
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
    public final void d(h31 h31Var) {
        this.d = h31Var;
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
            h31 h31Var = this.d;
            if (h31Var != null) {
                h31Var.b();
            }
        }
    }

    @Override
    public final void updateColors() {
        int w0;
        Drawable drawable;
        try {
            int i = ctb.xj;
            ysb ysbVar = this.a;
            if (ysbVar != null) {
                w0 = ysbVar.i(i);
            } else {
                w0 = ctb.w0(null, i, false);
            }
            int i2 = (w0 & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                ctb.F1(drawable, i2, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                ctb.F1(drawable2, i2, true);
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public f31(ysb ysbVar, Context context, boolean z) {
        this(ysbVar, context, z, !z);
    }
}
