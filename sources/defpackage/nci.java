package defpackage;

import android.content.Context;
import android.widget.TextView;
public abstract class nci {
    public static aa6 a(Context context, float f, int i, boolean z, wue wueVar) {
        int i2 = ave.Rc;
        aa6 aa6Var = new aa6(context, null);
        aa6Var.setTextSize(1, f);
        bwe.X(aa6Var, i, wueVar);
        bwe.G(aa6Var, i2, wueVar);
        if (z) {
            aa6Var.setTypeface(pm.o());
        }
        return aa6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, wue wueVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        bwe.X(textView, i, wueVar);
        if (z) {
            textView.setTypeface(pm.o());
        }
        return textView;
    }
}
