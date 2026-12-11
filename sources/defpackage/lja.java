package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class lja extends LinearLayout implements bwb {
    public final ewb a;
    public final hc6 b;
    public final hc6 c;
    public final l61 d;
    public final l61 e;

    public lja(Context context, ewb ewbVar) {
        super(context);
        this.a = ewbVar;
        setOrientation(1);
        int i = jwb.G6;
        hc6 a = e9f.a(context, 15.0f, i, true, ewbVar);
        this.b = a;
        a.setGravity(17);
        addView(a, b1f.t(-1, -2, 55, 32, 20, 32, 0));
        hc6 a2 = e9f.a(context, 13.0f, i, false, ewbVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, b1f.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        l61 i2 = gwb.i(24, ewbVar, context, true);
        this.d = i2;
        l61 i3 = gwb.i(24, ewbVar, context, true);
        this.e = i3;
        linearLayout.addView(i2, b1f.q(0, 42, 1.0f, 112, 0, 0, 12, 0));
        linearLayout.addView(i3, b1f.q(0, 42, 1.0f, 112, 0, 0, 0, 0));
        addView(linearLayout, b1f.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.G6));
    }

    @Override
    public final void updateColors() {
        int i = jwb.G6;
        ewb ewbVar = this.a;
        this.b.setTextColor(jwb.w0(i, ewbVar));
        this.c.setTextColor(jwb.w0(i, ewbVar));
    }
}
