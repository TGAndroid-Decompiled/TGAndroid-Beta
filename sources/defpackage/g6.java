package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;
public abstract class g6 extends FrameLayout implements yj9 {
    public final cyb a;
    public final wl4 b;
    public final zj9 c;

    public g6(Context context, cyb cybVar, wl4 wl4Var) {
        super(context);
        this.c = new zj9(this, f73.h, 350L);
        this.a = cybVar;
        this.b = wl4Var;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        SpannableString spannableString;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        zj9 zj9Var = this.c;
        if (isEmpty) {
            zj9Var.a.m(null, true);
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
        int i = gyb.Pl;
        cyb cybVar = this.a;
        izb.X(f6Var, i, cybVar);
        izb.G(f6Var, i, cybVar);
        f6Var.setTextSize(1, 14.0f);
        f6Var.setAlpha(0.0f);
        f6Var.setText(spannableString);
        if (z2) {
            wl4Var.c(f6Var);
        }
        addView(f6Var, l3f.c(-2.0f, -2));
        zj9Var.h(f6Var, true);
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            rd6 rd6Var = (rd6) it.next();
            int i = gyb.Pl;
            cyb cybVar = this.a;
            ((f6) rd6Var.a).setTextColor(gyb.u0(i, cybVar));
            ((f6) rd6Var.a).setLinkTextColor(gyb.u0(i, cybVar));
        }
    }

    public void d(zj9 zj9Var) {
        float f;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            rd6 rd6Var = (rd6) it.next();
            float c = rd6Var.c();
            Object obj = rd6Var.a;
            float U1 = bm.U1(0.85f, 1.0f, c);
            f6 f6Var = (f6) obj;
            f6Var.setAlpha(c);
            f6Var.setScaleX(U1);
            f6Var.setScaleY(U1);
            if (!rd6Var.h) {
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
