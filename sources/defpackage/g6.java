package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;
public abstract class g6 extends FrameLayout implements nr9 {
    public final z6c a;
    public final tq4 b;
    public final or9 c;

    public g6(Context context, z6c z6cVar, tq4 tq4Var) {
        super(context);
        this.c = new or9(this, k93.h, 350L);
        this.a = z6cVar;
        this.b = tq4Var;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        SpannableString spannableString;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        or9 or9Var = this.c;
        if (isEmpty) {
            or9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        tq4 tq4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            tq4Var.K(valueOf, indexOf);
            z2 = true;
            spannableString = valueOf;
        } else {
            z2 = false;
            spannableString = charSequence;
        }
        f6 f6Var = new f6(this, getContext());
        int i = d7c.Pl;
        z6c z6cVar = this.a;
        f8c.X(f6Var, i, z6cVar);
        f8c.G(f6Var, i, z6cVar);
        f6Var.setTextSize(1, 14.0f);
        f6Var.setAlpha(0.0f);
        f6Var.setText(spannableString);
        if (z2) {
            tq4Var.c(f6Var);
        }
        addView(f6Var, eff.c(-2.0f, -2));
        or9Var.c(f6Var, true);
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ck6 ck6Var = (ck6) it.next();
            int i = d7c.Pl;
            z6c z6cVar = this.a;
            ((f6) ck6Var.a).setTextColor(d7c.u0(i, z6cVar));
            ((f6) ck6Var.a).setLinkTextColor(d7c.u0(i, z6cVar));
        }
    }

    public void e(or9 or9Var) {
        float f;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ck6 ck6Var = (ck6) it.next();
            float c = ck6Var.c();
            Object obj = ck6Var.a;
            float V1 = cn.V1(0.85f, 1.0f, c);
            f6 f6Var = (f6) obj;
            f6Var.setAlpha(c);
            f6Var.setScaleX(V1);
            f6Var.setScaleY(V1);
            if (!ck6Var.h) {
                f = 9.0f;
            } else {
                f = -9.0f;
            }
            f6Var.setTranslationY(cn.Y1(c, cn.M(f), 0));
        }
    }

    public float getTotalVisibility() {
        return this.c.a.d.c.a;
    }

    @Override
    public final void c() {
    }
}
