package defpackage;

import android.content.Context;
import android.widget.TextView;
public abstract class eof {
    public static tj6 a(Context context, float f, int i, boolean z, z6c z6cVar) {
        int i2 = d7c.Rc;
        tj6 tj6Var = new tj6(context, null);
        tj6Var.setTextSize(1, f);
        f8c.X(tj6Var, i, z6cVar);
        f8c.G(tj6Var, i2, z6cVar);
        if (z) {
            tj6Var.setTypeface(cn.o());
        }
        return tj6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, z6c z6cVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        f8c.X(textView, i, z6cVar);
        if (z) {
            textView.setTypeface(cn.o());
        }
        return textView;
    }
}
