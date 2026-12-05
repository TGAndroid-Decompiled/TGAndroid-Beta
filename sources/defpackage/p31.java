package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class p31 extends p21 {
    public final bf0 a;
    public final ya6 b;
    public final ya6 c;

    public p31(Context context, hvb hvbVar) {
        super(context, hvbVar);
        int i = lvb.yj;
        getThemedColor(i);
        setBackground(getThemedColor(lvb.wj));
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        addView(bf0Var, j0f.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = lvb.xj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, j0f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        ya6 ya6Var = new ya6(context, null);
        this.b = ya6Var;
        ya6Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
        jwb.X(ya6Var, i, hvbVar);
        ya6Var.setTextSize(1, 14.0f);
        ya6Var.setTypeface(pl.o());
        linearLayout.addView(ya6Var);
        ya6 ya6Var2 = new ya6(context, null);
        this.c = ya6Var2;
        ya6Var2.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
        jwb.X(ya6Var2, i, hvbVar);
        jwb.G(ya6Var2, i2, hvbVar);
        ya6Var2.setTypeface(Typeface.SANS_SERIF);
        ya6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(ya6Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}
