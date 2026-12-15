package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;
public abstract class g6 extends FrameLayout implements sj9 {
    public final rxb a;
    public final tl4 b;
    public final tj9 c;

    public g6(Context context, rxb rxbVar, tl4 tl4Var) {
        super(context);
        this.c = new tj9(this, f73.h, 350L);
        this.a = rxbVar;
        this.b = tl4Var;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        SpannableString spannableString;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        tj9 tj9Var = this.c;
        if (isEmpty) {
            tj9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        tl4 tl4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            tl4Var.M(valueOf, indexOf);
            z2 = true;
            spannableString = valueOf;
        } else {
            z2 = false;
            spannableString = charSequence;
        }
        f6 f6Var = new f6(this, getContext());
        int i = vxb.Pl;
        rxb rxbVar = this.a;
        xyb.X(f6Var, i, rxbVar);
        xyb.G(f6Var, i, rxbVar);
        f6Var.setTextSize(1, 14.0f);
        f6Var.setAlpha(0.0f);
        f6Var.setText(spannableString);
        if (z2) {
            tl4Var.c(f6Var);
        }
        addView(f6Var, x2f.c(-2.0f, -2));
        tj9Var.h(f6Var, true);
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            md6 md6Var = (md6) it.next();
            int i = vxb.Pl;
            rxb rxbVar = this.a;
            ((f6) md6Var.a).setTextColor(vxb.u0(i, rxbVar));
            ((f6) md6Var.a).setLinkTextColor(vxb.u0(i, rxbVar));
        }
    }

    public void d(tj9 tj9Var) {
        float f;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            md6 md6Var = (md6) it.next();
            float c = md6Var.c();
            Object obj = md6Var.a;
            float U1 = bm.U1(0.85f, 1.0f, c);
            f6 f6Var = (f6) obj;
            f6Var.setAlpha(c);
            f6Var.setScaleX(U1);
            f6Var.setScaleY(U1);
            if (!md6Var.h) {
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
