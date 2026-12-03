package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class afb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public afb(rtb rtbVar, Context context, boolean z) {
        super(context);
        int i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        ig4.w(textView, wtb.j5, rtbVar, 1, 20.0f);
        if (z) {
            i = 4;
        } else {
            i = 13;
        }
        addView(textView, sye.t(-1, -2, 55, 27, 16, 27, i));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        uub.X(textView2, wtb.q5, rtbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, sye.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
