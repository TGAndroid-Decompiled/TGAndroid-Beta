package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class cv5 extends tec {
    public final TextView c0;
    public final TextView d0;

    public cv5(Context context) {
        super(context, 6, 0, true);
        LinearLayout i = jl9.i(context, 1);
        TextView textView = new TextView(context);
        this.c0 = textView;
        se4.x(textView, xrb.G6, null, 1, 16.0f);
        i.addView(textView, rwe.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        vsb.X(textView2, xrb.z6, null);
        textView2.setTextSize(1, 13.0f);
        i.addView(textView2, rwe.t(-2, -2, 5, 0, 1, 0, 0));
        addView(i, rwe.d(-2, -2.0f, (xd6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
