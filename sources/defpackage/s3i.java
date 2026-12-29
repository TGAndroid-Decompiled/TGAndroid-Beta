package defpackage;

import android.content.Context;
import android.widget.TextView;
public abstract class s3i {
    public static od6 a(Context context, float f, int i, boolean z, ule uleVar) {
        int i2 = yle.Rc;
        od6 od6Var = new od6(context, null);
        od6Var.setTextSize(1, f);
        ane.X(od6Var, i, uleVar);
        ane.G(od6Var, i2, uleVar);
        if (z) {
            od6Var.setTypeface(nm.o());
        }
        return od6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, ule uleVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        ane.X(textView, i, uleVar);
        if (z) {
            textView.setTypeface(nm.o());
        }
        return textView;
    }
}
