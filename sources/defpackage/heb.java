package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class heb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public heb(ysb ysbVar, Context context, boolean z) {
        super(context);
        int i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        of4.x(textView, ctb.j5, ysbVar, 1, 20.0f);
        if (z) {
            i = 4;
        } else {
            i = 13;
        }
        addView(textView, uxe.t(-1, -2, 55, 27, 16, 27, i));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        aub.X(textView2, ctb.q5, ysbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, uxe.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
