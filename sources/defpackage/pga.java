package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class pga extends LinearLayout implements vsb {
    public final ysb a;
    public final t96 b;
    public final t96 c;
    public final o51 d;
    public final o51 e;

    public pga(Context context, ysb ysbVar) {
        super(context);
        this.a = ysbVar;
        setOrientation(1);
        int i = ctb.G6;
        t96 a = u5f.a(context, 15.0f, i, true, ysbVar);
        this.b = a;
        a.setGravity(17);
        addView(a, uxe.t(-1, -2, 55, 32, 20, 32, 0));
        t96 a2 = u5f.a(context, 13.0f, i, false, ysbVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, uxe.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        o51 i2 = nsb.i(24, ysbVar, context, true);
        this.d = i2;
        o51 i3 = nsb.i(24, ysbVar, context, true);
        this.e = i3;
        linearLayout.addView(i2, uxe.q(0, 42, 1.0f, 112, 0, 0, 12, 0));
        linearLayout.addView(i3, uxe.q(0, 42, 1.0f, 112, 0, 0, 0, 0));
        addView(linearLayout, uxe.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.G6));
    }

    @Override
    public final void updateColors() {
        int i = ctb.G6;
        ysb ysbVar = this.a;
        this.b.setTextColor(ctb.v0(i, ysbVar));
        this.c.setTextColor(ctb.v0(i, ysbVar));
    }
}
