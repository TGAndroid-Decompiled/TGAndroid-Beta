package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class sja extends LinearLayout implements fwb {
    public final iwb a;
    public final ic6 b;
    public final ic6 c;
    public final l61 d;
    public final l61 e;

    public sja(Context context, iwb iwbVar) {
        super(context);
        this.a = iwbVar;
        setOrientation(1);
        int i = nwb.G6;
        ic6 a = n9f.a(context, 15.0f, i, true, iwbVar);
        this.b = a;
        a.setGravity(17);
        addView(a, k1f.t(-1, -2, 55, 32, 20, 32, 0));
        ic6 a2 = n9f.a(context, 13.0f, i, false, iwbVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, k1f.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        l61 i2 = kwb.i(24, iwbVar, context, true);
        this.d = i2;
        l61 i3 = kwb.i(24, iwbVar, context, true);
        this.e = i3;
        linearLayout.addView(i2, k1f.q(0, 42, 1.0f, 112, 0, 0, 12, 0));
        linearLayout.addView(i3, k1f.q(0, 42, 1.0f, 112, 0, 0, 0, 0));
        addView(linearLayout, k1f.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.G6));
    }

    @Override
    public final void updateColors() {
        int i = nwb.G6;
        iwb iwbVar = this.a;
        this.b.setTextColor(nwb.w0(i, iwbVar));
        this.c.setTextColor(nwb.w0(i, iwbVar));
    }
}
