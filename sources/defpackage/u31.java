package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class u31 extends u21 {
    public final gf0 a;
    public final db6 b;
    public final db6 c;

    public u31(Context context, nvb nvbVar) {
        super(context, nvbVar);
        int i = svb.wj;
        getThemedColor(i);
        setBackground(getThemedColor(svb.uj));
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        addView(gf0Var, n0f.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = svb.vj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, n0f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        db6 db6Var = new db6(context, null);
        this.b = db6Var;
        db6Var.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
        qwb.X(db6Var, i, nvbVar);
        db6Var.setTextSize(1, 14.0f);
        db6Var.setTypeface(ul.o());
        linearLayout.addView(db6Var);
        db6 db6Var2 = new db6(context, null);
        this.c = db6Var2;
        db6Var2.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
        qwb.X(db6Var2, i, nvbVar);
        qwb.G(db6Var2, i2, nvbVar);
        db6Var2.setTypeface(Typeface.SANS_SERIF);
        db6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(db6Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}
