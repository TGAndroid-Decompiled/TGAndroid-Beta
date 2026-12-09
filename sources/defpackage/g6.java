package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;
public abstract class g6 extends FrameLayout implements zi9 {
    public final iwb a;
    public final hl4 b;
    public final aj9 c;

    public g6(Context context, iwb iwbVar, hl4 hl4Var) {
        super(context);
        this.c = new aj9(this, t63.h, 350L);
        this.a = iwbVar;
        this.b = hl4Var;
    }

    public final void b(CharSequence charSequence, boolean z) {
        boolean z2;
        SpannableString spannableString;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        aj9 aj9Var = this.c;
        if (isEmpty) {
            aj9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        hl4 hl4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            hl4Var.M(valueOf, indexOf);
            z2 = true;
            spannableString = valueOf;
        } else {
            z2 = false;
            spannableString = charSequence;
        }
        f6 f6Var = new f6(this, getContext());
        int i = nwb.Vl;
        iwb iwbVar = this.a;
        lxb.X(f6Var, i, iwbVar);
        lxb.G(f6Var, i, iwbVar);
        f6Var.setTextSize(1, 14.0f);
        f6Var.setAlpha(0.0f);
        f6Var.setText(spannableString);
        if (z2) {
            hl4Var.c(f6Var);
        }
        addView(f6Var, k1f.c(-2.0f, -2));
        aj9Var.h(f6Var, true);
    }

    public final void c() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            rc6 rc6Var = (rc6) it.next();
            int i = nwb.Vl;
            iwb iwbVar = this.a;
            ((f6) rc6Var.a).setTextColor(nwb.w0(i, iwbVar));
            ((f6) rc6Var.a).setLinkTextColor(nwb.w0(i, iwbVar));
        }
    }

    public float getTotalVisibility() {
        return this.c.a.d.c.a;
    }

    public void h(aj9 aj9Var) {
        float f;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            rc6 rc6Var = (rc6) it.next();
            float c = rc6Var.c();
            Object obj = rc6Var.a;
            float U1 = bm.U1(0.85f, 1.0f, c);
            f6 f6Var = (f6) obj;
            f6Var.setAlpha(c);
            f6Var.setScaleX(U1);
            f6Var.setScaleY(U1);
            if (!rc6Var.h) {
                f = 9.0f;
            } else {
                f = -9.0f;
            }
            f6Var.setTranslationY(bm.X1(c, bm.M(f), 0));
        }
    }

    @Override
    public final void a() {
    }
}
