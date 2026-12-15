package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class hz5 extends tkc {
    public final TextView c0;
    public final TextView d0;

    public hz5(Context context) {
        super(context, 6, 0, true);
        LinearLayout i = ms9.i(context, 1);
        TextView textView = new TextView(context);
        this.c0 = textView;
        zu2.s(textView, vxb.A6, null, 1, 16.0f);
        i.addView(textView, x2f.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        xyb.X(textView2, vxb.t6, null);
        textView2.setTextSize(1, 13.0f);
        i.addView(textView2, x2f.t(-2, -2, 5, 0, 1, 0, 0));
        addView(i, x2f.d(-2, -2.0f, (fi6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
