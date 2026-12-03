package defpackage;

import android.content.Context;
import android.widget.TextView;
public abstract class t6f {
    public static ma6 a(Context context, float f, int i, boolean z, rtb rtbVar) {
        int i2 = wtb.Xc;
        ma6 ma6Var = new ma6(context, null);
        ma6Var.setTextSize(1, f);
        uub.X(ma6Var, i, rtbVar);
        uub.G(ma6Var, i2, rtbVar);
        if (z) {
            ma6Var.setTypeface(ol.o());
        }
        return ma6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, rtb rtbVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        uub.X(textView, i, rtbVar);
        if (z) {
            textView.setTypeface(ol.o());
        }
        return textView;
    }
}
