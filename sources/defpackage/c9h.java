package defpackage;

import android.content.Context;
import android.widget.TextView;
public abstract class c9h {
    public static pj6 a(Context context, float f, int i, boolean z, krd krdVar) {
        int i2 = ord.Rc;
        pj6 pj6Var = new pj6(context, null);
        pj6Var.setTextSize(1, f);
        qsd.X(pj6Var, i, krdVar);
        qsd.G(pj6Var, i2, krdVar);
        if (z) {
            pj6Var.setTypeface(an.o());
        }
        return pj6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, krd krdVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        qsd.X(textView, i, krdVar);
        if (z) {
            textView.setTypeface(an.o());
        }
        return textView;
    }
}
