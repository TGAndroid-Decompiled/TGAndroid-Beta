package defpackage;

import android.content.Context;
import android.widget.TextView;
public abstract class mbf {
    public static gd6 a(Context context, float f, int i, boolean z, ayb aybVar) {
        int i2 = eyb.Rc;
        gd6 gd6Var = new gd6(context, null);
        gd6Var.setTextSize(1, f);
        gzb.X(gd6Var, i, aybVar);
        gzb.G(gd6Var, i2, aybVar);
        if (z) {
            gd6Var.setTypeface(bm.o());
        }
        return gd6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, ayb aybVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        gzb.X(textView, i, aybVar);
        if (z) {
            textView.setTypeface(bm.o());
        }
        return textView;
    }
}
