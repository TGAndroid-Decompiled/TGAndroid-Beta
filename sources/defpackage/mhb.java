package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class mhb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public mhb(wie wieVar, Context context, boolean z) {
        super(context);
        int i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        rh4.w(textView, aje.d5, wieVar, 1, 20.0f);
        if (z) {
            i = 4;
        } else {
            i = 13;
        }
        addView(textView, nqh.t(-1, -2, 55, 27, 16, 27, i));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        cke.X(textView2, aje.k5, wieVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, nqh.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
