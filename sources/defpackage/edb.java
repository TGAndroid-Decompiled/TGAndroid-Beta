package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class edb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public edb(trb trbVar, Context context, boolean z) {
        super(context);
        int i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        se4.x(textView, xrb.j5, trbVar, 1, 20.0f);
        if (z) {
            i = 4;
        } else {
            i = 13;
        }
        addView(textView, rwe.t(-1, -2, 55, 27, 16, 27, i));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        vsb.X(textView2, xrb.q5, trbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, rwe.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
