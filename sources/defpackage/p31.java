package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class p31 extends p21 {
    public final bf0 a;
    public final oa6 b;
    public final oa6 c;

    public p31(Context context, stb stbVar) {
        super(context, stbVar);
        int i = wtb.yj;
        getThemedColor(i);
        setBackground(getThemedColor(wtb.wj));
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        addView(bf0Var, sye.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = wtb.xj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, sye.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        oa6 oa6Var = new oa6(context, null);
        this.b = oa6Var;
        oa6Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
        uub.X(oa6Var, i, stbVar);
        oa6Var.setTextSize(1, 14.0f);
        oa6Var.setTypeface(pl.o());
        linearLayout.addView(oa6Var);
        oa6 oa6Var2 = new oa6(context, null);
        this.c = oa6Var2;
        oa6Var2.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
        uub.X(oa6Var2, i, stbVar);
        uub.G(oa6Var2, i2, stbVar);
        oa6Var2.setTypeface(Typeface.SANS_SERIF);
        oa6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(oa6Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}
