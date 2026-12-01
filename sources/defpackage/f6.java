package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;
public abstract class f6 extends FrameLayout implements pf9 {
    public final ysb a;
    public final wj4 b;
    public final qf9 c;

    public f6(Context context, ysb ysbVar, wj4 wj4Var) {
        super(context);
        this.c = new qf9(this, q53.h, 350L);
        this.a = ysbVar;
        this.b = wj4Var;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        SpannableString spannableString;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        qf9 qf9Var = this.c;
        if (isEmpty) {
            qf9Var.a.m(null, true);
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
        int i = ctb.Xl;
        ysb ysbVar = this.a;
        aub.X(e6Var, i, ysbVar);
        aub.G(e6Var, i, ysbVar);
        e6Var.setTextSize(1, 14.0f);
        e6Var.setAlpha(0.0f);
        e6Var.setText(spannableString);
        if (z2) {
            wj4Var.e(e6Var);
        }
        addView(e6Var, uxe.c(-2.0f, -2));
        qf9Var.h(e6Var, true);
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ca6 ca6Var = (ca6) it.next();
            int i = ctb.Xl;
            ysb ysbVar = this.a;
            ((e6) ca6Var.a).setTextColor(ctb.v0(i, ysbVar));
            ((e6) ca6Var.a).setLinkTextColor(ctb.v0(i, ysbVar));
        }
    }

    public void e(qf9 qf9Var) {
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
