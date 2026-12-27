package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;
public abstract class g6 extends FrameLayout implements hs9 {
    public final krd a;
    public final mq4 b;
    public final is9 c;

    public g6(Context context, krd krdVar, mq4 mq4Var) {
        super(context);
        this.c = new is9(this, d93.h, 350L);
        this.a = krdVar;
        this.b = mq4Var;
    }

    public final void b(CharSequence charSequence, boolean z) {
        boolean z2;
        SpannableString spannableString;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        is9 is9Var = this.c;
        if (isEmpty) {
            is9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        mq4 mq4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            mq4Var.K(valueOf, indexOf);
            z2 = true;
            spannableString = valueOf;
        } else {
            z2 = false;
            spannableString = charSequence;
        }
        f6 f6Var = new f6(this, getContext());
        int i = ord.Pl;
        krd krdVar = this.a;
        qsd.X(f6Var, i, krdVar);
        qsd.G(f6Var, i, krdVar);
        f6Var.setTextSize(1, 14.0f);
        f6Var.setAlpha(0.0f);
        f6Var.setText(spannableString);
        if (z2) {
            mq4Var.c(f6Var);
        }
        addView(f6Var, tzg.c(-2.0f, -2));
        is9Var.c(f6Var, true);
    }

    public final void c() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            yj6 yj6Var = (yj6) it.next();
            int i = ord.Pl;
            krd krdVar = this.a;
            ((f6) yj6Var.a).setTextColor(ord.u0(i, krdVar));
            ((f6) yj6Var.a).setLinkTextColor(ord.u0(i, krdVar));
        }
    }

    public void g(is9 is9Var) {
        float f;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            yj6 yj6Var = (yj6) it.next();
            float c = yj6Var.c();
            Object obj = yj6Var.a;
            float V1 = an.V1(0.85f, 1.0f, c);
            f6 f6Var = (f6) obj;
            f6Var.setAlpha(c);
            f6Var.setScaleX(V1);
            f6Var.setScaleY(V1);
            if (!yj6Var.h) {
                f = 9.0f;
            } else {
                f = -9.0f;
            }
            f6Var.setTranslationY(an.Y1(c, an.M(f), 0));
        }
    }

    public float getTotalVisibility() {
        return this.c.a.d.c.a;
    }

    @Override
    public final void a() {
    }
}
