package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class p46 extends wtc {
    public final TextView f0;
    public final TextView g0;

    public p46(Context context) {
        super(context, 6, 0, true);
        LinearLayout k = le9.k(context, 1);
        TextView textView = new TextView(context);
        this.f0 = textView;
        nk4.w(textView, j6c.A6, null, 1, 16.0f);
        k.addView(textView, zdf.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.g0 = textView2;
        m7c.X(textView2, j6c.t6, null);
        textView2.setTextSize(1, 13.0f);
        k.addView(textView2, zdf.t(-2, -2, 5, 0, 1, 0, 0));
        addView(k, zdf.d(-2, -2.0f, (on6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
