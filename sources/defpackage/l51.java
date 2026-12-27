package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class l51 extends l41 {
    public final vg0 a;
    public final pj6 b;
    public final pj6 c;

    public l51(Context context, krd krdVar) {
        super(context, krdVar);
        int i = ord.qj;
        getThemedColor(i);
        setBackground(getThemedColor(ord.oj));
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        addView(vg0Var, tzg.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = ord.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, tzg.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        pj6 pj6Var = new pj6(context, null);
        this.b = pj6Var;
        pj6Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
        qsd.X(pj6Var, i, krdVar);
        pj6Var.setTextSize(1, 14.0f);
        pj6Var.setTypeface(an.o());
        linearLayout.addView(pj6Var);
        pj6 pj6Var2 = new pj6(context, null);
        this.c = pj6Var2;
        pj6Var2.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
        qsd.X(pj6Var2, i, krdVar);
        qsd.G(pj6Var2, i2, krdVar);
        pj6Var2.setTypeface(Typeface.SANS_SERIF);
        pj6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(pj6Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}
