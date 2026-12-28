package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class i41 extends j31 {
    public final cg0 a;
    public final kd6 b;
    public final kd6 c;

    public i41(Context context, wie wieVar) {
        super(context, wieVar);
        int i = aje.qj;
        getThemedColor(i);
        setBackground(getThemedColor(aje.oj));
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        addView(cg0Var, nqh.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = aje.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, nqh.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        kd6 kd6Var = new kd6(context, null);
        this.b = kd6Var;
        kd6Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        cke.X(kd6Var, i, wieVar);
        kd6Var.setTextSize(1, 14.0f);
        kd6Var.setTypeface(nm.o());
        linearLayout.addView(kd6Var);
        kd6 kd6Var2 = new kd6(context, null);
        this.c = kd6Var2;
        kd6Var2.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        cke.X(kd6Var2, i, wieVar);
        cke.G(kd6Var2, i2, wieVar);
        kd6Var2.setTypeface(Typeface.SANS_SERIF);
        kd6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(kd6Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}
