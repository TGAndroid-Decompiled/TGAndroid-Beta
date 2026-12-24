package defpackage;

import android.content.Context;
import android.widget.TextView;
public abstract class lpf {
    public static vj6 a(Context context, float f, int i, boolean z, h8c h8cVar) {
        int i2 = l8c.Rc;
        vj6 vj6Var = new vj6(context, null);
        vj6Var.setTextSize(1, f);
        n9c.X(vj6Var, i, h8cVar);
        n9c.G(vj6Var, i2, h8cVar);
        if (z) {
            vj6Var.setTypeface(cn.o());
        }
        return vj6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, h8c h8cVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        n9c.X(textView, i, h8cVar);
        if (z) {
            textView.setTypeface(cn.o());
        }
        return textView;
    }
}
