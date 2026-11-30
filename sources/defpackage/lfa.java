package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class lfa extends LinearLayout implements qrb {
    public final trb a;
    public final v86 b;
    public final v86 c;
    public final d51 d;
    public final d51 e;

    public lfa(Context context, trb trbVar) {
        super(context);
        this.a = trbVar;
        setOrientation(1);
        int i = xrb.G6;
        v86 a = r4f.a(context, 15.0f, i, true, trbVar);
        this.b = a;
        a.setGravity(17);
        addView(a, rwe.t(-1, -2, 55, 32, 20, 32, 0));
        v86 a2 = r4f.a(context, 13.0f, i, false, trbVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, rwe.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        d51 i2 = irb.i(24, trbVar, context, true);
        this.d = i2;
        d51 i3 = irb.i(24, trbVar, context, true);
        this.e = i3;
        linearLayout.addView(i2, rwe.q(0, 42, 1.0f, 112, 0, 0, 12, 0));
        linearLayout.addView(i3, rwe.q(0, 42, 1.0f, 112, 0, 0, 0, 0));
        addView(linearLayout, rwe.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.G6));
    }

    @Override
    public final void updateColors() {
        int i = xrb.G6;
        trb trbVar = this.a;
        this.b.setTextColor(xrb.v0(i, trbVar));
        this.c.setTextColor(xrb.v0(i, trbVar));
    }
}
