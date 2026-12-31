package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class ifa extends LinearLayout implements tue {
    public final wue a;
    public final aa6 b;
    public final aa6 c;
    public final k61 d;
    public final k61 e;

    public ifa(Context context, wue wueVar) {
        super(context);
        this.a = wueVar;
        setOrientation(1);
        int i = ave.A6;
        aa6 a = nci.a(context, 15.0f, i, true, wueVar);
        this.b = a;
        a.setGravity(17);
        addView(a, g2i.t(-1, -2, 55, 32, 20, 32, 0));
        aa6 a2 = nci.a(context, 13.0f, i, false, wueVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, g2i.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        k61 i2 = loa.i(24, wueVar, context, true);
        this.d = i2;
        k61 i3 = loa.i(24, wueVar, context, true);
        this.e = i3;
        linearLayout.addView(i2, g2i.q(0, 42, 1.0f, 112, 0, 0, 12, 0));
        linearLayout.addView(i3, g2i.q(0, 42, 1.0f, 112, 0, 0, 0, 0));
        addView(linearLayout, g2i.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.A6));
    }

    @Override
    public final void updateColors() {
        int i = ave.A6;
        wue wueVar = this.a;
        this.b.setTextColor(ave.u0(i, wueVar));
        this.c.setTextColor(ave.u0(i, wueVar));
    }
}
