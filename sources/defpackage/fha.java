package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class fha extends LinearLayout implements ptb {
    public final stb a;
    public final oa6 b;
    public final oa6 c;
    public final b61 d;
    public final b61 e;

    public fha(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        setOrientation(1);
        int i = wtb.G6;
        oa6 a = t6f.a(context, 15.0f, i, true, stbVar);
        this.b = a;
        a.setGravity(17);
        addView(a, sye.t(-1, -2, 55, 32, 20, 32, 0));
        oa6 a2 = t6f.a(context, 13.0f, i, false, stbVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, sye.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        b61 i2 = zzb.i(24, stbVar, context, true);
        this.d = i2;
        b61 i3 = zzb.i(24, stbVar, context, true);
        this.e = i3;
        linearLayout.addView(i2, sye.q(0, 42, 1.0f, 112, 0, 0, 12, 0));
        linearLayout.addView(i3, sye.q(0, 42, 1.0f, 112, 0, 0, 0, 0));
        addView(linearLayout, sye.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.G6));
    }

    @Override
    public final void updateColors() {
        int i = wtb.G6;
        stb stbVar = this.a;
        this.b.setTextColor(wtb.v0(i, stbVar));
        this.c.setTextColor(wtb.v0(i, stbVar));
    }
}
