package defpackage;

import android.content.Context;
import android.widget.TextView;
public abstract class v5f {
    public static t96 a(Context context, float f, int i, boolean z, atb atbVar) {
        int i2 = etb.Xc;
        t96 t96Var = new t96(context, null);
        t96Var.setTextSize(1, f);
        cub.X(t96Var, i, atbVar);
        cub.G(t96Var, i2, atbVar);
        if (z) {
            t96Var.setTypeface(gl.o());
        }
        return t96Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, atb atbVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        cub.X(textView, i, atbVar);
        if (z) {
            textView.setTypeface(gl.o());
        }
        return textView;
    }
}
