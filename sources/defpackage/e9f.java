package defpackage;

import android.content.Context;
import android.widget.TextView;
public abstract class e9f {
    public static hc6 a(Context context, float f, int i, boolean z, ewb ewbVar) {
        int i2 = jwb.Xc;
        hc6 hc6Var = new hc6(context, null);
        hc6Var.setTextSize(1, f);
        hxb.X(hc6Var, i, ewbVar);
        hxb.G(hc6Var, i2, ewbVar);
        if (z) {
            hc6Var.setTypeface(am.o());
        }
        return hc6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, ewb ewbVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        hxb.X(textView, i, ewbVar);
        if (z) {
            textView.setTypeface(am.o());
        }
        return textView;
    }
}
