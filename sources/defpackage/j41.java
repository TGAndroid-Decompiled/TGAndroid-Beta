package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class j41 extends k31 {
    public final cg0 a;
    public final od6 b;
    public final od6 c;

    public j41(Context context, ule uleVar) {
        super(context, uleVar);
        int i = yle.qj;
        getThemedColor(i);
        setBackground(getThemedColor(yle.oj));
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        addView(cg0Var, euh.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = yle.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, euh.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        od6 od6Var = new od6(context, null);
        this.b = od6Var;
        od6Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        ane.X(od6Var, i, uleVar);
        od6Var.setTextSize(1, 14.0f);
        od6Var.setTypeface(nm.o());
        linearLayout.addView(od6Var);
        od6 od6Var2 = new od6(context, null);
        this.c = od6Var2;
        od6Var2.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        ane.X(od6Var2, i, uleVar);
        ane.G(od6Var2, i2, uleVar);
        od6Var2.setTypeface(Typeface.SANS_SERIF);
        od6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(od6Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}
