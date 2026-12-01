package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class c31 extends c21 {
    public final ne0 a;
    public final t96 b;
    public final t96 c;

    public c31(Context context, vsb vsbVar) {
        super(context, vsbVar);
        int i = zsb.yj;
        getThemedColor(i);
        setBackground(getThemedColor(zsb.wj));
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        addView(ne0Var, rxe.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = zsb.xj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, rxe.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        t96 t96Var = new t96(context, null);
        this.b = t96Var;
        t96Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        xtb.X(t96Var, i, vsbVar);
        t96Var.setTextSize(1, 14.0f);
        t96Var.setTypeface(gl.o());
        linearLayout.addView(t96Var);
        t96 t96Var2 = new t96(context, null);
        this.c = t96Var2;
        t96Var2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        xtb.X(t96Var2, i, vsbVar);
        xtb.G(t96Var2, i2, vsbVar);
        t96Var2.setTypeface(Typeface.SANS_SERIF);
        t96Var2.setTextSize(1, 13.0f);
        linearLayout.addView(t96Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}
