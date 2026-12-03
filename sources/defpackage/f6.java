package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;
public abstract class f6 extends FrameLayout implements gg9 {
    public final stb a;
    public final qk4 b;
    public final hg9 c;

    public f6(Context context, stb stbVar, qk4 qk4Var) {
        super(context);
        this.c = new hg9(this, k63.h, 350L);
        this.a = stbVar;
        this.b = qk4Var;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        SpannableString spannableString;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        hg9 hg9Var = this.c;
        if (isEmpty) {
            hg9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        qk4 qk4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            qk4Var.M(valueOf, indexOf);
            z2 = true;
            spannableString = valueOf;
        } else {
            z2 = false;
            spannableString = charSequence;
        }
        e6 e6Var = new e6(this, getContext());
        int i = wtb.Xl;
        stb stbVar = this.a;
        uub.X(e6Var, i, stbVar);
        uub.G(e6Var, i, stbVar);
        e6Var.setTextSize(1, 14.0f);
        e6Var.setAlpha(0.0f);
        e6Var.setText(spannableString);
        if (z2) {
            qk4Var.e(e6Var);
        }
        addView(e6Var, sye.c(-2.0f, -2));
        hg9Var.h(e6Var, true);
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            xa6 xa6Var = (xa6) it.next();
            int i = wtb.Xl;
            stb stbVar = this.a;
            ((e6) xa6Var.a).setTextColor(wtb.v0(i, stbVar));
            ((e6) xa6Var.a).setLinkTextColor(wtb.v0(i, stbVar));
        }
    }

    public void e(hg9 hg9Var) {
        float f;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            xa6 xa6Var = (xa6) it.next();
            float c = xa6Var.c();
            Object obj = xa6Var.a;
            float T1 = pl.T1(0.85f, 1.0f, c);
            e6 e6Var = (e6) obj;
            e6Var.setAlpha(c);
            e6Var.setScaleX(T1);
            e6Var.setScaleY(T1);
            if (!xa6Var.h) {
                f = 9.0f;
            } else {
                f = -9.0f;
            }
            e6Var.setTranslationY(pl.W1(c, pl.M(f), 0));
        }
    }

    public float getTotalVisibility() {
        return this.c.a.d.c.a;
    }

    @Override
    public final void d() {
    }
}
