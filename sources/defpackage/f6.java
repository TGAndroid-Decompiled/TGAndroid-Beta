package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;
public abstract class f6 extends FrameLayout implements fg9 {
    public final rtb a;
    public final pk4 b;
    public final gg9 c;

    public f6(Context context, rtb rtbVar, pk4 pk4Var) {
        super(context);
        this.c = new gg9(this, j63.h, 350L);
        this.a = rtbVar;
        this.b = pk4Var;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        SpannableString spannableString;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        gg9 gg9Var = this.c;
        if (isEmpty) {
            gg9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        pk4 pk4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            pk4Var.M(valueOf, indexOf);
            z2 = true;
            spannableString = valueOf;
        } else {
            z2 = false;
            spannableString = charSequence;
        }
        e6 e6Var = new e6(this, getContext());
        int i = wtb.Xl;
        rtb rtbVar = this.a;
        uub.X(e6Var, i, rtbVar);
        uub.G(e6Var, i, rtbVar);
        e6Var.setTextSize(1, 14.0f);
        e6Var.setAlpha(0.0f);
        e6Var.setText(spannableString);
        if (z2) {
            pk4Var.e(e6Var);
        }
        addView(e6Var, sye.c(-2.0f, -2));
        gg9Var.h(e6Var, true);
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            va6 va6Var = (va6) it.next();
            int i = wtb.Xl;
            rtb rtbVar = this.a;
            ((e6) va6Var.a).setTextColor(wtb.v0(i, rtbVar));
            ((e6) va6Var.a).setLinkTextColor(wtb.v0(i, rtbVar));
        }
    }

    public void e(gg9 gg9Var) {
        float f;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            va6 va6Var = (va6) it.next();
            float c = va6Var.c();
            Object obj = va6Var.a;
            float S1 = ol.S1(0.85f, 1.0f, c);
            e6 e6Var = (e6) obj;
            e6Var.setAlpha(c);
            e6Var.setScaleX(S1);
            e6Var.setScaleY(S1);
            if (!va6Var.h) {
                f = 9.0f;
            } else {
                f = -9.0f;
            }
            e6Var.setTranslationY(ol.V1(c, ol.M(f), 0));
        }
    }

    public float getTotalVisibility() {
        return this.c.a.d.c.a;
    }

    @Override
    public final void d() {
    }
}
