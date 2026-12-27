package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class iua extends LinearLayout implements hrd {
    public final krd a;
    public final pj6 b;
    public final pj6 c;
    public final z71 d;
    public final z71 e;

    public iua(Context context, krd krdVar) {
        super(context);
        this.a = krdVar;
        setOrientation(1);
        int i = ord.A6;
        pj6 a = c9h.a(context, 15.0f, i, true, krdVar);
        this.b = a;
        a.setGravity(17);
        addView(a, tzg.t(-1, -2, 55, 32, 20, 32, 0));
        pj6 a2 = c9h.a(context, 13.0f, i, false, krdVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, tzg.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        z71 g = ayb.g(24, krdVar, context, true);
        this.d = g;
        z71 g2 = ayb.g(24, krdVar, context, true);
        this.e = g2;
        linearLayout.addView(g, tzg.q(0, 42, 1.0f, 112, 0, 0, 12, 0));
        linearLayout.addView(g2, tzg.q(0, 42, 1.0f, 112, 0, 0, 0, 0));
        addView(linearLayout, tzg.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.A6));
    }

    @Override
    public final void updateColors() {
        int i = ord.A6;
        krd krdVar = this.a;
        this.b.setTextColor(ord.u0(i, krdVar));
        this.c.setTextColor(ord.u0(i, krdVar));
    }
}
