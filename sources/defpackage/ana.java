package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class ana extends LinearLayout implements h0c {
    public final k0c a;
    public final ud6 b;
    public final ud6 c;
    public final l61 d;
    public final l61 e;

    public ana(Context context, k0c k0cVar) {
        super(context);
        this.a = k0cVar;
        setOrientation(1);
        int i = p0c.A6;
        ud6 a = sef.a(context, 15.0f, i, true, k0cVar);
        this.b = a;
        a.setGravity(17);
        addView(a, n6f.t(-1, -2, 55, 32, 20, 32, 0));
        ud6 a2 = sef.a(context, 13.0f, i, false, k0cVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, n6f.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        l61 i2 = m0c.i(24, k0cVar, context, true);
        this.d = i2;
        l61 i3 = m0c.i(24, k0cVar, context, true);
        this.e = i3;
        linearLayout.addView(i2, n6f.q(0, 42, 1.0f, 112, 0, 0, 12, 0));
        linearLayout.addView(i3, n6f.q(0, 42, 1.0f, 112, 0, 0, 0, 0));
        addView(linearLayout, n6f.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.A6));
    }

    @Override
    public final void updateColors() {
        int i = p0c.A6;
        k0c k0cVar = this.a;
        this.b.setTextColor(p0c.u0(i, k0cVar));
        this.c.setTextColor(p0c.u0(i, k0cVar));
    }
}
