package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class mjb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public mjb(cyb cybVar, Context context, boolean z) {
        super(context);
        int i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        zu2.s(textView, gyb.d5, cybVar, 1, 20.0f);
        if (z) {
            i = 4;
        } else {
            i = 13;
        }
        addView(textView, l3f.t(-1, -2, 55, 27, 16, 27, i));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        izb.X(textView2, gyb.k5, cybVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, l3f.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
