package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ohb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public ohb(ewb ewbVar, Context context, boolean z) {
        super(context);
        int i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        ah4.w(textView, jwb.j5, ewbVar, 1, 20.0f);
        if (z) {
            i = 4;
        } else {
            i = 13;
        }
        addView(textView, b1f.t(-1, -2, 55, 27, 16, 27, i));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        hxb.X(textView2, jwb.q5, ewbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, b1f.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
