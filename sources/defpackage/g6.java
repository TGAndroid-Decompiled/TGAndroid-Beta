package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;
public abstract class g6 extends FrameLayout implements wj9 {
    public final ayb a;
    public final wl4 b;
    public final xj9 c;

    public g6(Context context, ayb aybVar, wl4 wl4Var) {
        super(context);
        this.c = new xj9(this, f73.h, 350L);
        this.a = aybVar;
        this.b = wl4Var;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        SpannableString spannableString;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        xj9 xj9Var = this.c;
        if (isEmpty) {
            xj9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        wl4 wl4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            wl4Var.M(valueOf, indexOf);
            z2 = true;
            spannableString = valueOf;
        } else {
            z2 = false;
            spannableString = charSequence;
        }
        f6 f6Var = new f6(this, getContext());
        int i = eyb.Pl;
        ayb aybVar = this.a;
        gzb.X(f6Var, i, aybVar);
        gzb.G(f6Var, i, aybVar);
        f6Var.setTextSize(1, 14.0f);
        f6Var.setAlpha(0.0f);
        f6Var.setText(spannableString);
        if (z2) {
            wl4Var.c(f6Var);
        }
        addView(f6Var, j3f.c(-2.0f, -2));
        xj9Var.h(f6Var, true);
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            pd6 pd6Var = (pd6) it.next();
            int i = eyb.Pl;
            ayb aybVar = this.a;
            ((f6) pd6Var.a).setTextColor(eyb.u0(i, aybVar));
            ((f6) pd6Var.a).setLinkTextColor(eyb.u0(i, aybVar));
        }
    }

    public void d(xj9 xj9Var) {
        float f;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            pd6 pd6Var = (pd6) it.next();
            float c = pd6Var.c();
            Object obj = pd6Var.a;
            float U1 = bm.U1(0.85f, 1.0f, c);
            f6 f6Var = (f6) obj;
            f6Var.setAlpha(c);
            f6Var.setScaleX(U1);
            f6Var.setScaleY(U1);
            if (!pd6Var.h) {
                f = 9.0f;
            } else {
                f = -9.0f;
            }
            f6Var.setTranslationY(bm.X1(c, bm.M(f), 0));
        }
    }

    public float getTotalVisibility() {
        return this.c.a.d.c.a;
    }

    @Override
    public final void e() {
    }
}
