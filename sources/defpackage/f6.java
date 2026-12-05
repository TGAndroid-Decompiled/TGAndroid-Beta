package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;
public abstract class f6 extends FrameLayout implements lh9 {
    public final hvb a;
    public final bl4 b;
    public final mh9 c;

    public f6(Context context, hvb hvbVar, bl4 bl4Var) {
        super(context);
        this.c = new mh9(this, j63.h, 350L);
        this.a = hvbVar;
        this.b = bl4Var;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        SpannableString spannableString;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        mh9 mh9Var = this.c;
        if (isEmpty) {
            mh9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        bl4 bl4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            bl4Var.M(valueOf, indexOf);
            z2 = true;
            spannableString = valueOf;
        } else {
            z2 = false;
            spannableString = charSequence;
        }
        e6 e6Var = new e6(this, getContext());
        int i = lvb.Xl;
        hvb hvbVar = this.a;
        jwb.X(e6Var, i, hvbVar);
        jwb.G(e6Var, i, hvbVar);
        e6Var.setTextSize(1, 14.0f);
        e6Var.setAlpha(0.0f);
        e6Var.setText(spannableString);
        if (z2) {
            bl4Var.c(e6Var);
        }
        addView(e6Var, j0f.c(-2.0f, -2));
        mh9Var.h(e6Var, true);
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            hb6 hb6Var = (hb6) it.next();
            int i = lvb.Xl;
            hvb hvbVar = this.a;
            ((e6) hb6Var.a).setTextColor(lvb.v0(i, hvbVar));
            ((e6) hb6Var.a).setLinkTextColor(lvb.v0(i, hvbVar));
        }
    }

    public void e(mh9 mh9Var) {
        float f;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            hb6 hb6Var = (hb6) it.next();
            float c = hb6Var.c();
            Object obj = hb6Var.a;
            float T1 = pl.T1(0.85f, 1.0f, c);
            e6 e6Var = (e6) obj;
            e6Var.setAlpha(c);
            e6Var.setScaleX(T1);
            e6Var.setScaleY(T1);
            if (!hb6Var.h) {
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
