package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class mga extends LinearLayout implements ssb {
    public final vsb a;
    public final t96 b;
    public final t96 c;
    public final o51 d;
    public final o51 e;

    public mga(Context context, vsb vsbVar) {
        super(context);
        this.a = vsbVar;
        setOrientation(1);
        int i = zsb.G6;
        t96 a = r5f.a(context, 15.0f, i, true, vsbVar);
        this.b = a;
        a.setGravity(17);
        addView(a, rxe.t(-1, -2, 55, 32, 20, 32, 0));
        t96 a2 = r5f.a(context, 13.0f, i, false, vsbVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, rxe.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        o51 i2 = ksb.i(24, vsbVar, context, true);
        this.d = i2;
        o51 i3 = ksb.i(24, vsbVar, context, true);
        this.e = i3;
        linearLayout.addView(i2, rxe.q(0, 42, 1.0f, 112, 0, 0, 12, 0));
        linearLayout.addView(i3, rxe.q(0, 42, 1.0f, 112, 0, 0, 0, 0));
        addView(linearLayout, rxe.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.G6));
    }

    @Override
    public final void updateColors() {
        int i = zsb.G6;
        vsb vsbVar = this.a;
        this.b.setTextColor(zsb.v0(i, vsbVar));
        this.c.setTextColor(zsb.v0(i, vsbVar));
    }
}
