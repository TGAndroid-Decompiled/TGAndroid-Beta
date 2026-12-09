package defpackage;

import android.content.Context;
import android.widget.TextView;
public abstract class n9f {
    public static ic6 a(Context context, float f, int i, boolean z, iwb iwbVar) {
        int i2 = nwb.Xc;
        ic6 ic6Var = new ic6(context, null);
        ic6Var.setTextSize(1, f);
        lxb.X(ic6Var, i, iwbVar);
        lxb.G(ic6Var, i2, iwbVar);
        if (z) {
            ic6Var.setTypeface(bm.o());
        }
        return ic6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, iwb iwbVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        lxb.X(textView, i, iwbVar);
        if (z) {
            textView.setTypeface(bm.o());
        }
        return textView;
    }
}
