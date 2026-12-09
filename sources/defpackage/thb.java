package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class thb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public thb(iwb iwbVar, Context context, boolean z) {
        super(context);
        int i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        bh4.w(textView, nwb.j5, iwbVar, 1, 20.0f);
        if (z) {
            i = 4;
        } else {
            i = 13;
        }
        addView(textView, k1f.t(-1, -2, 55, 27, 16, 27, i));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        lxb.X(textView2, nwb.q5, iwbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, k1f.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
