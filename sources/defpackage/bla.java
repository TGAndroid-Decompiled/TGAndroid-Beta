package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class bla extends LinearLayout implements zxb {
    public final cyb a;
    public final id6 b;
    public final id6 c;
    public final o61 d;
    public final o61 e;

    public bla(Context context, cyb cybVar) {
        super(context);
        this.a = cybVar;
        setOrientation(1);
        int i = gyb.A6;
        id6 a = obf.a(context, 15.0f, i, true, cybVar);
        this.b = a;
        a.setGravity(17);
        addView(a, l3f.t(-1, -2, 55, 32, 20, 32, 0));
        id6 a2 = obf.a(context, 13.0f, i, false, cybVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, l3f.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        o61 i2 = n4c.i(24, cybVar, context, true);
        this.d = i2;
        o61 i3 = n4c.i(24, cybVar, context, true);
        this.e = i3;
        linearLayout.addView(i2, l3f.q(0, 42, 1.0f, 112, 0, 0, 12, 0));
        linearLayout.addView(i3, l3f.q(0, 42, 1.0f, 112, 0, 0, 0, 0));
        addView(linearLayout, l3f.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.A6));
    }

    @Override
    public final void updateColors() {
        int i = gyb.A6;
        cyb cybVar = this.a;
        this.b.setTextColor(gyb.u0(i, cybVar));
        this.c.setTextColor(gyb.u0(i, cybVar));
    }
}
