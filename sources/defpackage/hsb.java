package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class hsb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public hsb(z6c z6cVar, Context context, boolean z) {
        super(context);
        int i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        pl4.w(textView, d7c.d5, z6cVar, 1, 20.0f);
        if (z) {
            i = 4;
        } else {
            i = 13;
        }
        addView(textView, eff.t(-1, -2, 55, 27, 16, 27, i));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        f8c.X(textView2, d7c.k5, z6cVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, eff.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
