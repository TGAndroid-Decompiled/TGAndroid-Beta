package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;
public abstract class g6 extends FrameLayout implements ns9 {
    public final h8c a;
    public final vq4 b;
    public final os9 c;

    public g6(Context context, h8c h8cVar, vq4 vq4Var) {
        super(context);
        this.c = new os9(this, m93.h, 350L);
        this.a = h8cVar;
        this.b = vq4Var;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        SpannableString spannableString;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        os9 os9Var = this.c;
        if (isEmpty) {
            os9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        vq4 vq4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            vq4Var.K(valueOf, indexOf);
            z2 = true;
            spannableString = valueOf;
        } else {
            z2 = false;
            spannableString = charSequence;
        }
        f6 f6Var = new f6(this, getContext());
        int i = l8c.Pl;
        h8c h8cVar = this.a;
        n9c.X(f6Var, i, h8cVar);
        n9c.G(f6Var, i, h8cVar);
        f6Var.setTextSize(1, 14.0f);
        f6Var.setAlpha(0.0f);
        f6Var.setText(spannableString);
        if (z2) {
            vq4Var.c(f6Var);
        }
        addView(f6Var, mgf.c(-2.0f, -2));
        os9Var.c(f6Var, true);
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ek6 ek6Var = (ek6) it.next();
            int i = l8c.Pl;
            h8c h8cVar = this.a;
            ((f6) ek6Var.a).setTextColor(l8c.u0(i, h8cVar));
            ((f6) ek6Var.a).setLinkTextColor(l8c.u0(i, h8cVar));
        }
    }

    public void e(os9 os9Var) {
        float f;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ek6 ek6Var = (ek6) it.next();
            float c = ek6Var.c();
            Object obj = ek6Var.a;
            float V1 = cn.V1(0.85f, 1.0f, c);
            f6 f6Var = (f6) obj;
            f6Var.setAlpha(c);
            f6Var.setScaleX(V1);
            f6Var.setScaleY(V1);
            if (!ek6Var.h) {
                f = 9.0f;
            } else {
                f = -9.0f;
            }
            f6Var.setTranslationY(cn.Y1(c, cn.M(f), 0));
        }
    }

    public float getTotalVisibility() {
        return this.c.a.d.c.a;
    }

    @Override
    public final void c() {
    }
}
