package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;
public abstract class f6 extends FrameLayout implements ed9 {
    public final kqb a;
    public final si4 b;
    public final fd9 c;

    public f6(Context context, kqb kqbVar, si4 si4Var) {
        super(context);
        this.c = new fd9(this, t43.h, 350L);
        this.a = kqbVar;
        this.b = si4Var;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        SpannableString spannableString;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        fd9 fd9Var = this.c;
        if (isEmpty) {
            fd9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        si4 si4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            si4Var.M(valueOf, indexOf);
            z2 = true;
            spannableString = valueOf;
        } else {
            z2 = false;
            spannableString = charSequence;
        }
        e6 e6Var = new e6(this, getContext());
        int i = pqb.Xl;
        kqb kqbVar = this.a;
        nrb.X(e6Var, i, kqbVar);
        nrb.G(e6Var, i, kqbVar);
        e6Var.setTextSize(1, 14.0f);
        e6Var.setAlpha(0.0f);
        e6Var.setText(spannableString);
        if (z2) {
            si4Var.c(e6Var);
        }
        addView(e6Var, que.c(-2.0f, -2));
        fd9Var.h(e6Var, true);
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            b86 b86Var = (b86) it.next();
            int i = pqb.Xl;
            kqb kqbVar = this.a;
            ((e6) b86Var.a).setTextColor(pqb.v0(i, kqbVar));
            ((e6) b86Var.a).setLinkTextColor(pqb.v0(i, kqbVar));
        }
    }

    public void f(fd9 fd9Var) {
        float f;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            b86 b86Var = (b86) it.next();
            float c = b86Var.c();
            Object obj = b86Var.a;
            float S1 = gl.S1(0.85f, 1.0f, c);
            e6 e6Var = (e6) obj;
            e6Var.setAlpha(c);
            e6Var.setScaleX(S1);
            e6Var.setScaleY(S1);
            if (!b86Var.h) {
                f = 9.0f;
            } else {
                f = -9.0f;
            }
            e6Var.setTranslationY(gl.V1(c, gl.M(f), 0));
        }
    }

    public float getTotalVisibility() {
        return this.c.a.d.c.a;
    }

    @Override
    public final void c() {
    }
}
