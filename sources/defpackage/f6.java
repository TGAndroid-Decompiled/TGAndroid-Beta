package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;
public abstract class f6 extends FrameLayout implements dj9 {
    public final wie a;
    public final sm4 b;
    public final ej9 c;

    public f6(Context context, wie wieVar, sm4 sm4Var) {
        super(context);
        this.c = new ej9(this, h63.h, 350L);
        this.a = wieVar;
        this.b = sm4Var;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        SpannableString spannableString;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        ej9 ej9Var = this.c;
        if (isEmpty) {
            ej9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        sm4 sm4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            sm4Var.S(valueOf, indexOf);
            z2 = true;
            spannableString = valueOf;
        } else {
            z2 = false;
            spannableString = charSequence;
        }
        e6 e6Var = new e6(this, getContext());
        int i = aje.Pl;
        wie wieVar = this.a;
        cke.X(e6Var, i, wieVar);
        cke.G(e6Var, i, wieVar);
        e6Var.setTextSize(1, 14.0f);
        e6Var.setAlpha(0.0f);
        e6Var.setText(spannableString);
        if (z2) {
            sm4Var.c(e6Var);
        }
        addView(e6Var, nqh.c(-2.0f, -2));
        ej9Var.c(e6Var, true);
    }

    public final void c() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            td6 td6Var = (td6) it.next();
            int i = aje.Pl;
            wie wieVar = this.a;
            ((e6) td6Var.a).setTextColor(aje.u0(i, wieVar));
            ((e6) td6Var.a).setLinkTextColor(aje.u0(i, wieVar));
        }
    }

    public void g(ej9 ej9Var) {
        float f;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            td6 td6Var = (td6) it.next();
            float c = td6Var.c();
            Object obj = td6Var.a;
            float V1 = nm.V1(0.85f, 1.0f, c);
            e6 e6Var = (e6) obj;
            e6Var.setAlpha(c);
            e6Var.setScaleX(V1);
            e6Var.setScaleY(V1);
            if (!td6Var.h) {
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
