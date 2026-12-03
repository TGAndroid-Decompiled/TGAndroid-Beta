package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class o31 extends o21 {
    public final af0 a;
    public final ma6 b;
    public final ma6 c;

    public o31(Context context, rtb rtbVar) {
        super(context, rtbVar);
        int i = wtb.yj;
        getThemedColor(i);
        setBackground(getThemedColor(wtb.wj));
        af0 af0Var = new af0(context);
        this.a = af0Var;
        addView(af0Var, sye.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = wtb.xj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, sye.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        ma6 ma6Var = new ma6(context, null);
        this.b = ma6Var;
        ma6Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
        uub.X(ma6Var, i, rtbVar);
        ma6Var.setTextSize(1, 14.0f);
        ma6Var.setTypeface(ol.o());
        linearLayout.addView(ma6Var);
        ma6 ma6Var2 = new ma6(context, null);
        this.c = ma6Var2;
        ma6Var2.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
        uub.X(ma6Var2, i, rtbVar);
        uub.G(ma6Var2, i2, rtbVar);
        ma6Var2.setTypeface(Typeface.SANS_SERIF);
        ma6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(ma6Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}
