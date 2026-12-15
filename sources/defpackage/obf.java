package defpackage;

import android.content.Context;
import android.widget.TextView;
public abstract class obf {
    public static id6 a(Context context, float f, int i, boolean z, cyb cybVar) {
        int i2 = gyb.Rc;
        id6 id6Var = new id6(context, null);
        id6Var.setTextSize(1, f);
        izb.X(id6Var, i, cybVar);
        izb.G(id6Var, i2, cybVar);
        if (z) {
            id6Var.setTypeface(bm.o());
        }
        return id6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, cyb cybVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        izb.X(textView, i, cybVar);
        if (z) {
            textView.setTypeface(bm.o());
        }
        return textView;
    }
}
