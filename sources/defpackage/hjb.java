package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class hjb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public hjb(yxb yxbVar, Context context, boolean z) {
        super(context);
        int i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        zu2.s(textView, cyb.d5, yxbVar, 1, 20.0f);
        if (z) {
            i = 4;
        } else {
            i = 13;
        }
        addView(textView, h3f.t(-1, -2, 55, 27, 16, 27, i));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        ezb.X(textView2, cyb.k5, yxbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, h3f.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
