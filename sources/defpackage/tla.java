package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class tla extends LinearLayout implements rle {
    public final ule a;
    public final od6 b;
    public final od6 c;
    public final w61 d;
    public final w61 e;

    public tla(Context context, ule uleVar) {
        super(context);
        this.a = uleVar;
        setOrientation(1);
        int i = yle.A6;
        od6 a = s3i.a(context, 15.0f, i, true, uleVar);
        this.b = a;
        a.setGravity(17);
        addView(a, euh.t(-1, -2, 55, 32, 20, 32, 0));
        od6 a2 = s3i.a(context, 13.0f, i, false, uleVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, euh.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        w61 h = mob.h(24, uleVar, context, true);
        this.d = h;
        w61 h2 = mob.h(24, uleVar, context, true);
        this.e = h2;
        linearLayout.addView(h, euh.q(0, 42, 1.0f, 112, 0, 0, 12, 0));
        linearLayout.addView(h2, euh.q(0, 42, 1.0f, 112, 0, 0, 0, 0));
        addView(linearLayout, euh.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.A6));
    }

    @Override
    public final void updateColors() {
        int i = yle.A6;
        ule uleVar = this.a;
        this.b.setTextColor(yle.u0(i, uleVar));
        this.c.setTextColor(yle.u0(i, uleVar));
    }
}
