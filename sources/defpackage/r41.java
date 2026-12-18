package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class r41 extends r31 {
    public final xf0 a;
    public final mi6 b;
    public final mi6 c;

    public r41(Context context, f6c f6cVar) {
        super(context, f6cVar);
        int i = j6c.qj;
        getThemedColor(i);
        setBackground(getThemedColor(j6c.oj));
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        addView(xf0Var, zdf.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = j6c.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, zdf.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        mi6 mi6Var = new mi6(context, null);
        this.b = mi6Var;
        mi6Var.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
        m7c.X(mi6Var, i, f6cVar);
        mi6Var.setTextSize(1, 14.0f);
        mi6Var.setTypeface(cm.o());
        linearLayout.addView(mi6Var);
        mi6 mi6Var2 = new mi6(context, null);
        this.c = mi6Var2;
        mi6Var2.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
        m7c.X(mi6Var2, i, f6cVar);
        m7c.G(mi6Var2, i2, f6cVar);
        mi6Var2.setTypeface(Typeface.SANS_SERIF);
        mi6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(mi6Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}
