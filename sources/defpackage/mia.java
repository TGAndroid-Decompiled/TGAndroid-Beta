package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class mia extends LinearLayout implements evb {
    public final hvb a;
    public final ya6 b;
    public final ya6 c;
    public final b61 d;
    public final b61 e;

    public mia(Context context, hvb hvbVar) {
        super(context);
        this.a = hvbVar;
        setOrientation(1);
        int i = lvb.G6;
        ya6 a = n8f.a(context, 15.0f, i, true, hvbVar);
        this.b = a;
        a.setGravity(17);
        addView(a, j0f.t(-1, -2, 55, 32, 20, 32, 0));
        ya6 a2 = n8f.a(context, 13.0f, i, false, hvbVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, j0f.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        b61 i2 = wub.i(24, hvbVar, context, true);
        this.d = i2;
        b61 i3 = wub.i(24, hvbVar, context, true);
        this.e = i3;
        linearLayout.addView(i2, j0f.q(0, 42, 1.0f, 112, 0, 0, 12, 0));
        linearLayout.addView(i3, j0f.q(0, 42, 1.0f, 112, 0, 0, 0, 0));
        addView(linearLayout, j0f.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.G6));
    }

    @Override
    public final void updateColors() {
        int i = lvb.G6;
        hvb hvbVar = this.a;
        this.b.setTextColor(lvb.v0(i, hvbVar));
        this.c.setTextColor(lvb.v0(i, hvbVar));
    }
}
