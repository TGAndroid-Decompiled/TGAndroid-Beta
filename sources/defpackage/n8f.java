package defpackage;

import android.content.Context;
import android.widget.TextView;
public abstract class n8f {
    public static ya6 a(Context context, float f, int i, boolean z, hvb hvbVar) {
        int i2 = lvb.Xc;
        ya6 ya6Var = new ya6(context, null);
        ya6Var.setTextSize(1, f);
        jwb.X(ya6Var, i, hvbVar);
        jwb.G(ya6Var, i2, hvbVar);
        if (z) {
            ya6Var.setTypeface(pl.o());
        }
        return ya6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, hvb hvbVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        jwb.X(textView, i, hvbVar);
        if (z) {
            textView.setTypeface(pl.o());
        }
        return textView;
    }
}
