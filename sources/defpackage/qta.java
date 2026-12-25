package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class qta extends LinearLayout implements w6c {
    public final z6c a;
    public final tj6 b;
    public final tj6 c;
    public final d81 d;
    public final d81 e;

    public qta(Context context, z6c z6cVar) {
        super(context);
        this.a = z6cVar;
        setOrientation(1);
        int i = d7c.A6;
        tj6 a = eof.a(context, 15.0f, i, true, z6cVar);
        this.b = a;
        a.setGravity(17);
        addView(a, eff.t(-1, -2, 55, 32, 20, 32, 0));
        tj6 a2 = eof.a(context, 13.0f, i, false, z6cVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, eff.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        d81 g = bxb.g(24, z6cVar, context, true);
        this.d = g;
        d81 g2 = bxb.g(24, z6cVar, context, true);
        this.e = g2;
        linearLayout.addView(g, eff.q(0, 42, 1.0f, 112, 0, 0, 12, 0));
        linearLayout.addView(g2, eff.q(0, 42, 1.0f, 112, 0, 0, 0, 0));
        addView(linearLayout, eff.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.A6));
    }

    @Override
    public final void updateColors() {
        int i = d7c.A6;
        z6c z6cVar = this.a;
        this.b.setTextColor(d7c.u0(i, z6cVar));
        this.c.setTextColor(d7c.u0(i, z6cVar));
    }
}
