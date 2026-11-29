package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class q31 extends q21 {
    public final df0 a;
    public final n86 b;
    public final n86 c;

    public q31(Context context, wqb wqbVar) {
        super(context, wqbVar);
        int i = brb.yj;
        getThemedColor(i);
        setBackground(getThemedColor(brb.wj));
        df0 df0Var = new df0(context);
        this.a = df0Var;
        addView(df0Var, dve.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = brb.xj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, dve.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        n86 n86Var = new n86(context, null);
        this.b = n86Var;
        n86Var.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
        asb.X(n86Var, i, wqbVar);
        n86Var.setTextSize(1, 14.0f);
        n86Var.setTypeface(hm.o());
        linearLayout.addView(n86Var);
        n86 n86Var2 = new n86(context, null);
        this.c = n86Var2;
        n86Var2.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
        asb.X(n86Var2, i, wqbVar);
        asb.G(n86Var2, i2, wqbVar);
        n86Var2.setTypeface(Typeface.SANS_SERIF);
        n86Var2.setTextSize(1, 13.0f);
        linearLayout.addView(n86Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}
