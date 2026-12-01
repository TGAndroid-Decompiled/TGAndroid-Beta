package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class bw5 extends yfc {
    public final TextView c0;
    public final TextView d0;

    public bw5(Context context) {
        super(context, 6, 0, true);
        LinearLayout i = mm9.i(context, 1);
        TextView textView = new TextView(context);
        this.c0 = textView;
        of4.x(textView, ctb.G6, null, 1, 16.0f);
        i.addView(textView, uxe.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        aub.X(textView2, ctb.z6, null);
        textView2.setTextSize(1, 13.0f);
        i.addView(textView2, uxe.t(-2, -2, 5, 0, 1, 0, 0));
        addView(i, uxe.d(-2, -2.0f, (ve6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
