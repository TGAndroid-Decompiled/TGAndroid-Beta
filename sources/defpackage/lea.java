package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class lea extends LinearLayout implements tqb {
    public final wqb a;
    public final n86 b;
    public final n86 c;
    public final c61 d;
    public final c61 e;

    public lea(Context context, wqb wqbVar) {
        super(context);
        this.a = wqbVar;
        setOrientation(1);
        int i = brb.G6;
        n86 a = k3f.a(context, 15.0f, i, true, wqbVar);
        this.b = a;
        a.setGravity(17);
        addView(a, dve.t(-1, -2, 55, 32, 20, 32, 0));
        n86 a2 = k3f.a(context, 13.0f, i, false, wqbVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, dve.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        c61 i2 = yqb.i(24, wqbVar, context, true);
        this.d = i2;
        c61 i3 = yqb.i(24, wqbVar, context, true);
        this.e = i3;
        linearLayout.addView(i2, dve.q(0, 42, 1.0f, 112, 0, 0, 12, 0));
        linearLayout.addView(i3, dve.q(0, 42, 1.0f, 112, 0, 0, 0, 0));
        addView(linearLayout, dve.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.G6));
    }

    @Override
    public final void updateColors() {
        int i = brb.G6;
        wqb wqbVar = this.a;
        this.b.setTextColor(brb.v0(i, wqbVar));
        this.c.setTextColor(brb.v0(i, wqbVar));
    }
}
