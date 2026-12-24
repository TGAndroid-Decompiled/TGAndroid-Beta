package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;
public abstract class g6 extends FrameLayout implements tl9 {
    public final k0c a;
    public final sl4 b;
    public final ul9 c;

    public g6(Context context, k0c k0cVar, sl4 sl4Var) {
        super(context);
        this.c = new ul9(this, a73.h, 350L);
        this.a = k0cVar;
        this.b = sl4Var;
    }

    public final void b(CharSequence charSequence, boolean z) {
        boolean z2;
        SpannableString spannableString;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        ul9 ul9Var = this.c;
        if (isEmpty) {
            ul9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        sl4 sl4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            sl4Var.L(valueOf, indexOf);
            z2 = true;
            spannableString = valueOf;
        } else {
            z2 = false;
            spannableString = charSequence;
        }
        f6 f6Var = new f6(this, getContext());
        int i = p0c.Pl;
        k0c k0cVar = this.a;
        r1c.X(f6Var, i, k0cVar);
        r1c.G(f6Var, i, k0cVar);
        f6Var.setTextSize(1, 14.0f);
        f6Var.setAlpha(0.0f);
        f6Var.setText(spannableString);
        if (z2) {
            sl4Var.c(f6Var);
        }
        addView(f6Var, n6f.c(-2.0f, -2));
        ul9Var.c(f6Var, true);
    }

    public final void c() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            de6 de6Var = (de6) it.next();
            int i = p0c.Pl;
            k0c k0cVar = this.a;
            ((f6) de6Var.a).setTextColor(p0c.u0(i, k0cVar));
            ((f6) de6Var.a).setLinkTextColor(p0c.u0(i, k0cVar));
        }
    }

    public void d(ul9 ul9Var) {
        float f;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            de6 de6Var = (de6) it.next();
            float c = de6Var.c();
            Object obj = de6Var.a;
            float V1 = bm.V1(0.85f, 1.0f, c);
            f6 f6Var = (f6) obj;
            f6Var.setAlpha(c);
            f6Var.setScaleX(V1);
            f6Var.setScaleY(V1);
            if (!de6Var.h) {
                f = 9.0f;
            } else {
                f = -9.0f;
            }
            f6Var.setTranslationY(bm.Y1(c, bm.M(f), 0));
        }
    }

    public float getTotalVisibility() {
        return this.c.a.d.c.a;
    }

    @Override
    public final void a() {
    }
}
