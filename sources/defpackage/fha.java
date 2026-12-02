package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class fha extends LinearLayout implements ptb {
    public final stb a;
    public final na6 b;
    public final na6 c;
    public final a61 d;
    public final a61 e;

    public fha(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        setOrientation(1);
        int i = xtb.G6;
        na6 a = u6f.a(context, 15.0f, i, true, stbVar);
        this.b = a;
        a.setGravity(17);
        addView(a, tye.t(-1, -2, 55, 32, 20, 32, 0));
        na6 a2 = u6f.a(context, 13.0f, i, false, stbVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, tye.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        a61 i2 = utb.i(24, stbVar, context, true);
        this.d = i2;
        a61 i3 = utb.i(24, stbVar, context, true);
        this.e = i3;
        linearLayout.addView(i2, tye.q(0, 42, 1.0f, 112, 0, 0, 12, 0));
        linearLayout.addView(i3, tye.q(0, 42, 1.0f, 112, 0, 0, 0, 0));
        addView(linearLayout, tye.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.G6));
    }

    @Override
    public final void updateColors() {
        int i = xtb.G6;
        stb stbVar = this.a;
        this.b.setTextColor(xtb.v0(i, stbVar));
        this.c.setTextColor(xtb.v0(i, stbVar));
    }
}
