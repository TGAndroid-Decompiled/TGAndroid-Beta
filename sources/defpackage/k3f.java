package defpackage;

import android.content.Context;
import android.widget.TextView;
public abstract class k3f {
    public static n86 a(Context context, float f, int i, boolean z, wqb wqbVar) {
        int i2 = brb.Xc;
        n86 n86Var = new n86(context, null);
        n86Var.setTextSize(1, f);
        asb.X(n86Var, i, wqbVar);
        asb.G(n86Var, i2, wqbVar);
        if (z) {
            n86Var.setTypeface(hm.o());
        }
        return n86Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, wqb wqbVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        asb.X(textView, i, wqbVar);
        if (z) {
            textView.setTypeface(hm.o());
        }
        return textView;
    }
}
