package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class r21 extends r11 {
    public final de0 a;
    public final s76 b;
    public final s76 c;

    public r21(Context context, kqb kqbVar) {
        super(context, kqbVar);
        int i = pqb.yj;
        getThemedColor(i);
        setBackground(getThemedColor(pqb.wj));
        de0 de0Var = new de0(context);
        this.a = de0Var;
        addView(de0Var, que.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = pqb.xj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, que.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        s76 s76Var = new s76(context, null);
        this.b = s76Var;
        s76Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        nrb.X(s76Var, i, kqbVar);
        s76Var.setTextSize(1, 14.0f);
        s76Var.setTypeface(gl.o());
        linearLayout.addView(s76Var);
        s76 s76Var2 = new s76(context, null);
        this.c = s76Var2;
        s76Var2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        nrb.X(s76Var2, i, kqbVar);
        nrb.G(s76Var2, i2, kqbVar);
        s76Var2.setTypeface(Typeface.SANS_SERIF);
        s76Var2.setTextSize(1, 13.0f);
        linearLayout.addView(s76Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}
