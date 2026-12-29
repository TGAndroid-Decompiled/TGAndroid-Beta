package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;
public abstract class f6 extends FrameLayout implements vk9 {
    public final ule a;
    public final tm4 b;
    public final wk9 c;

    public f6(Context context, ule uleVar, tm4 tm4Var) {
        super(context);
        this.c = new wk9(this, i63.h, 350L);
        this.a = uleVar;
        this.b = tm4Var;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        SpannableString spannableString;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        wk9 wk9Var = this.c;
        if (isEmpty) {
            wk9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        tm4 tm4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            tm4Var.S(valueOf, indexOf);
            z2 = true;
            spannableString = valueOf;
        } else {
            z2 = false;
            spannableString = charSequence;
        }
        e6 e6Var = new e6(this, getContext());
        int i = yle.Pl;
        ule uleVar = this.a;
        ane.X(e6Var, i, uleVar);
        ane.G(e6Var, i, uleVar);
        e6Var.setTextSize(1, 14.0f);
        e6Var.setAlpha(0.0f);
        e6Var.setText(spannableString);
        if (z2) {
            tm4Var.c(e6Var);
        }
        addView(e6Var, euh.c(-2.0f, -2));
        wk9Var.c(e6Var, true);
    }

    public final void c() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            xd6 xd6Var = (xd6) it.next();
            int i = yle.Pl;
            ule uleVar = this.a;
            ((e6) xd6Var.a).setTextColor(yle.u0(i, uleVar));
            ((e6) xd6Var.a).setLinkTextColor(yle.u0(i, uleVar));
        }
    }

    public void g(wk9 wk9Var) {
        float f;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            xd6 xd6Var = (xd6) it.next();
            float c = xd6Var.c();
            Object obj = xd6Var.a;
            float V1 = nm.V1(0.85f, 1.0f, c);
            e6 e6Var = (e6) obj;
            e6Var.setAlpha(c);
            e6Var.setScaleX(V1);
            e6Var.setScaleY(V1);
            if (!xd6Var.h) {
                f = 9.0f;
            } else {
                f = -9.0f;
            }
            e6Var.setTranslationY(nm.Y1(c, nm.M(f), 0));
        }
    }

    public float getTotalVisibility() {
        return this.c.a.d.c.a;
    }

    @Override
    public final void b() {
    }
}
