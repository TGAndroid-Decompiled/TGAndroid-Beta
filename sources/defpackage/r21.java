package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class r21 extends r11 {
    public final de0 a;
    public final v86 b;
    public final v86 c;

    public r21(Context context, trb trbVar) {
        super(context, trbVar);
        int i = xrb.yj;
        getThemedColor(i);
        setBackground(getThemedColor(xrb.wj));
        de0 de0Var = new de0(context);
        this.a = de0Var;
        addView(de0Var, rwe.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = xrb.xj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, rwe.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        v86 v86Var = new v86(context, null);
        this.b = v86Var;
        v86Var.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
        vsb.X(v86Var, i, trbVar);
        v86Var.setTextSize(1, 14.0f);
        v86Var.setTypeface(hl.o());
        linearLayout.addView(v86Var);
        v86 v86Var2 = new v86(context, null);
        this.c = v86Var2;
        v86Var2.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
        vsb.X(v86Var2, i, trbVar);
        vsb.G(v86Var2, i2, trbVar);
        v86Var2.setTypeface(Typeface.SANS_SERIF);
        v86Var2.setTextSize(1, 13.0f);
        linearLayout.addView(v86Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}
