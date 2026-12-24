package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class qua extends LinearLayout implements e8c {
    public final h8c a;
    public final vj6 b;
    public final vj6 c;
    public final f81 d;
    public final f81 e;

    public qua(Context context, h8c h8cVar) {
        super(context);
        this.a = h8cVar;
        setOrientation(1);
        int i = l8c.A6;
        vj6 a = lpf.a(context, 15.0f, i, true, h8cVar);
        this.b = a;
        a.setGravity(17);
        addView(a, mgf.t(-1, -2, 55, 32, 20, 32, 0));
        vj6 a2 = lpf.a(context, 13.0f, i, false, h8cVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, mgf.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        f81 g = xyb.g(24, h8cVar, context, true);
        this.d = g;
        f81 g2 = xyb.g(24, h8cVar, context, true);
        this.e = g2;
        linearLayout.addView(g, mgf.q(0, 42, 1.0f, 112, 0, 0, 12, 0));
        linearLayout.addView(g2, mgf.q(0, 42, 1.0f, 112, 0, 0, 0, 0));
        addView(linearLayout, mgf.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.A6));
    }

    @Override
    public final void updateColors() {
        int i = l8c.A6;
        h8c h8cVar = this.a;
        this.b.setTextColor(l8c.u0(i, h8cVar));
        this.c.setTextColor(l8c.u0(i, h8cVar));
    }
}
