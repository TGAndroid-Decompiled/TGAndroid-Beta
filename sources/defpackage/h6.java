package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;
public abstract class h6 extends FrameLayout implements kf9 {
    public final wue a;
    public final gk4 b;
    public final lf9 c;

    public h6(Context context, wue wueVar, gk4 gk4Var) {
        super(context);
        this.c = new lf9(this, t43.h, 350L);
        this.a = wueVar;
        this.b = gk4Var;
    }

    public final void b(CharSequence charSequence, boolean z) {
        boolean z2;
        SpannableString spannableString;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        lf9 lf9Var = this.c;
        if (isEmpty) {
            lf9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        gk4 gk4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            gk4Var.a0(valueOf, indexOf);
            z2 = true;
            spannableString = valueOf;
        } else {
            z2 = false;
            spannableString = charSequence;
        }
        g6 g6Var = new g6(this, getContext());
        int i = ave.Pl;
        wue wueVar = this.a;
        bwe.X(g6Var, i, wueVar);
        bwe.G(g6Var, i, wueVar);
        g6Var.setTextSize(1, 14.0f);
        g6Var.setAlpha(0.0f);
        g6Var.setText(spannableString);
        if (z2) {
            gk4Var.c(g6Var);
        }
        addView(g6Var, g2i.c(-2.0f, -2));
        lf9Var.c(g6Var, true);
    }

    public final void c() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ja6 ja6Var = (ja6) it.next();
            int i = ave.Pl;
            wue wueVar = this.a;
            ((g6) ja6Var.a).setTextColor(ave.u0(i, wueVar));
            ((g6) ja6Var.a).setLinkTextColor(ave.u0(i, wueVar));
        }
    }

    public void g(lf9 lf9Var) {
        float f;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ja6 ja6Var = (ja6) it.next();
            float c = ja6Var.c();
            Object obj = ja6Var.a;
            float V1 = pm.V1(0.85f, 1.0f, c);
            g6 g6Var = (g6) obj;
            g6Var.setAlpha(c);
            g6Var.setScaleX(V1);
            g6Var.setScaleY(V1);
            if (!ja6Var.h) {
                f = 9.0f;
            } else {
                f = -9.0f;
            }
            g6Var.setTranslationY(pm.Y1(c, pm.M(f), 0));
        }
    }

    public float getTotalVisibility() {
        return this.c.a.d.c.a;
    }

    @Override
    public final void a() {
    }
}
