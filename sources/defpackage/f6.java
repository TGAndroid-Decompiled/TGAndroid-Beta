package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;
public abstract class f6 extends FrameLayout implements qf9 {
    public final atb a;
    public final wj4 b;
    public final rf9 c;

    public f6(Context context, atb atbVar, wj4 wj4Var) {
        super(context);
        this.c = new rf9(this, q53.h, 350L);
        this.a = atbVar;
        this.b = wj4Var;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        SpannableString spannableString;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        rf9 rf9Var = this.c;
        if (isEmpty) {
            rf9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        wj4 wj4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            wj4Var.M(valueOf, indexOf);
            z2 = true;
            spannableString = valueOf;
        } else {
            z2 = false;
            spannableString = charSequence;
        }
        e6 e6Var = new e6(this, getContext());
        int i = etb.Xl;
        atb atbVar = this.a;
        cub.X(e6Var, i, atbVar);
        cub.G(e6Var, i, atbVar);
        e6Var.setTextSize(1, 14.0f);
        e6Var.setAlpha(0.0f);
        e6Var.setText(spannableString);
        if (z2) {
            wj4Var.e(e6Var);
        }
        addView(e6Var, vxe.c(-2.0f, -2));
        rf9Var.h(e6Var, true);
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ca6 ca6Var = (ca6) it.next();
            int i = etb.Xl;
            atb atbVar = this.a;
            ((e6) ca6Var.a).setTextColor(etb.v0(i, atbVar));
            ((e6) ca6Var.a).setLinkTextColor(etb.v0(i, atbVar));
        }
    }

    public void e(rf9 rf9Var) {
        float f;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ca6 ca6Var = (ca6) it.next();
            float c = ca6Var.c();
            Object obj = ca6Var.a;
            float S1 = gl.S1(0.85f, 1.0f, c);
            e6 e6Var = (e6) obj;
            e6Var.setAlpha(c);
            e6Var.setScaleX(S1);
            e6Var.setScaleY(S1);
            if (!ca6Var.h) {
                f = 9.0f;
            } else {
                f = -9.0f;
            }
            e6Var.setTranslationY(gl.V1(c, gl.M(f), 0));
        }
    }

    public float getTotalVisibility() {
        return this.c.a.d.c.a;
    }

    @Override
    public final void d() {
    }
}
