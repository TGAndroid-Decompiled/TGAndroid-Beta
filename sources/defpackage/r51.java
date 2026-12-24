package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class r51 extends r41 {
    public final yg0 a;
    public final vj6 b;
    public final vj6 c;

    public r51(Context context, h8c h8cVar) {
        super(context, h8cVar);
        int i = l8c.qj;
        getThemedColor(i);
        setBackground(getThemedColor(l8c.oj));
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        addView(yg0Var, mgf.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = l8c.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, mgf.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        vj6 vj6Var = new vj6(context, null);
        this.b = vj6Var;
        vj6Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
        n9c.X(vj6Var, i, h8cVar);
        vj6Var.setTextSize(1, 14.0f);
        vj6Var.setTypeface(cn.o());
        linearLayout.addView(vj6Var);
        vj6 vj6Var2 = new vj6(context, null);
        this.c = vj6Var2;
        vj6Var2.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
        n9c.X(vj6Var2, i, h8cVar);
        n9c.G(vj6Var2, i2, h8cVar);
        vj6Var2.setTypeface(Typeface.SANS_SERIF);
        vj6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(vj6Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}
