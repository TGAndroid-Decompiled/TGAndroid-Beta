package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;
public abstract class g6 extends FrameLayout implements vq9 {
    public final f6c a;
    public final pp4 b;
    public final wq9 c;

    public g6(Context context, f6c f6cVar, pp4 pp4Var) {
        super(context);
        this.c = new wq9(this, i83.h, 350L);
        this.a = f6cVar;
        this.b = pp4Var;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        SpannableString spannableString;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        wq9 wq9Var = this.c;
        if (isEmpty) {
            wq9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        pp4 pp4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            pp4Var.K(valueOf, indexOf);
            z2 = true;
            spannableString = valueOf;
        } else {
            z2 = false;
            spannableString = charSequence;
        }
        f6 f6Var = new f6(this, getContext());
        int i = j6c.Pl;
        f6c f6cVar = this.a;
        m7c.X(f6Var, i, f6cVar);
        m7c.G(f6Var, i, f6cVar);
        f6Var.setTextSize(1, 14.0f);
        f6Var.setAlpha(0.0f);
        f6Var.setText(spannableString);
        if (z2) {
            pp4Var.c(f6Var);
        }
        addView(f6Var, zdf.c(-2.0f, -2));
        wq9Var.f(f6Var, true);
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            vi6 vi6Var = (vi6) it.next();
            int i = j6c.Pl;
            f6c f6cVar = this.a;
            ((f6) vi6Var.a).setTextColor(j6c.u0(i, f6cVar));
            ((f6) vi6Var.a).setLinkTextColor(j6c.u0(i, f6cVar));
        }
    }

    public void e(wq9 wq9Var) {
        float f;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            vi6 vi6Var = (vi6) it.next();
            float c = vi6Var.c();
            Object obj = vi6Var.a;
            float U1 = cm.U1(0.85f, 1.0f, c);
            f6 f6Var = (f6) obj;
            f6Var.setAlpha(c);
            f6Var.setScaleX(U1);
            f6Var.setScaleY(U1);
            if (!vi6Var.h) {
                f = 9.0f;
            } else {
                f = -9.0f;
            }
            f6Var.setTranslationY(cm.X1(c, cm.M(f), 0));
        }
    }

    public float getTotalVisibility() {
        return this.c.a.d.c.a;
    }

    @Override
    public final void c() {
    }
}
