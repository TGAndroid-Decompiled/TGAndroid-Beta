package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class fea extends LinearLayout implements hqb {
    public final kqb a;
    public final s76 b;
    public final s76 c;
    public final d51 d;
    public final d51 e;

    public fea(Context context, kqb kqbVar) {
        super(context);
        this.a = kqbVar;
        setOrientation(1);
        int i = pqb.G6;
        s76 a = y2f.a(context, 15.0f, i, true, kqbVar);
        this.b = a;
        a.setGravity(17);
        addView(a, que.t(-1, -2, 55, 32, 20, 32, 0));
        s76 a2 = y2f.a(context, 13.0f, i, false, kqbVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, que.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        d51 i2 = mqb.i(24, kqbVar, context, true);
        this.d = i2;
        d51 i3 = mqb.i(24, kqbVar, context, true);
        this.e = i3;
        linearLayout.addView(i2, que.q(0, 42, 1.0f, 112, 0, 0, 12, 0));
        linearLayout.addView(i3, que.q(0, 42, 1.0f, 112, 0, 0, 0, 0));
        addView(linearLayout, que.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.G6));
    }

    @Override
    public final void updateColors() {
        int i = pqb.G6;
        kqb kqbVar = this.a;
        this.b.setTextColor(pqb.v0(i, kqbVar));
        this.c.setTextColor(pqb.v0(i, kqbVar));
    }
}
