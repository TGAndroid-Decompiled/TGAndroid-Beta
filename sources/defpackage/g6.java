package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;
public abstract class g6 extends FrameLayout implements vj9 {
    public final yxb a;
    public final vl4 b;
    public final wj9 c;

    public g6(Context context, yxb yxbVar, vl4 vl4Var) {
        super(context);
        this.c = new wj9(this, f73.h, 350L);
        this.a = yxbVar;
        this.b = vl4Var;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        SpannableString spannableString;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        wj9 wj9Var = this.c;
        if (isEmpty) {
            wj9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        vl4 vl4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            vl4Var.M(valueOf, indexOf);
            z2 = true;
            spannableString = valueOf;
        } else {
            z2 = false;
            spannableString = charSequence;
        }
        f6 f6Var = new f6(this, getContext());
        int i = cyb.Pl;
        yxb yxbVar = this.a;
        ezb.X(f6Var, i, yxbVar);
        ezb.G(f6Var, i, yxbVar);
        f6Var.setTextSize(1, 14.0f);
        f6Var.setAlpha(0.0f);
        f6Var.setText(spannableString);
        if (z2) {
            vl4Var.c(f6Var);
        }
        addView(f6Var, h3f.c(-2.0f, -2));
        wj9Var.h(f6Var, true);
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            od6 od6Var = (od6) it.next();
            int i = cyb.Pl;
            yxb yxbVar = this.a;
            ((f6) od6Var.a).setTextColor(cyb.u0(i, yxbVar));
            ((f6) od6Var.a).setLinkTextColor(cyb.u0(i, yxbVar));
        }
    }

    public void d(wj9 wj9Var) {
        float f;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            od6 od6Var = (od6) it.next();
            float c = od6Var.c();
            Object obj = od6Var.a;
            float U1 = bm.U1(0.85f, 1.0f, c);
            f6 f6Var = (f6) obj;
            f6Var.setAlpha(c);
            f6Var.setScaleX(U1);
            f6Var.setScaleY(U1);
            if (!od6Var.h) {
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
