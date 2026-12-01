package defpackage;

import android.content.Context;
import android.widget.TextView;
public abstract class r5f {
    public static t96 a(Context context, float f, int i, boolean z, vsb vsbVar) {
        int i2 = zsb.Xc;
        t96 t96Var = new t96(context, null);
        t96Var.setTextSize(1, f);
        xtb.X(t96Var, i, vsbVar);
        xtb.G(t96Var, i2, vsbVar);
        if (z) {
            t96Var.setTypeface(gl.o());
        }
        return t96Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, vsb vsbVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        xtb.X(textView, i, vsbVar);
        if (z) {
            textView.setTypeface(gl.o());
        }
        return textView;
    }
}
