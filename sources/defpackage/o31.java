package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class o31 extends o21 {
    public final af0 a;
    public final na6 b;
    public final na6 c;

    public o31(Context context, stb stbVar) {
        super(context, stbVar);
        int i = xtb.yj;
        getThemedColor(i);
        setBackground(getThemedColor(xtb.wj));
        af0 af0Var = new af0(context);
        this.a = af0Var;
        addView(af0Var, tye.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = xtb.xj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, tye.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        na6 na6Var = new na6(context, null);
        this.b = na6Var;
        na6Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
        vub.X(na6Var, i, stbVar);
        na6Var.setTextSize(1, 14.0f);
        na6Var.setTypeface(ol.o());
        linearLayout.addView(na6Var);
        na6 na6Var2 = new na6(context, null);
        this.c = na6Var2;
        na6Var2.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
        vub.X(na6Var2, i, stbVar);
        vub.G(na6Var2, i2, stbVar);
        na6Var2.setTypeface(Typeface.SANS_SERIF);
        na6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(na6Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}
