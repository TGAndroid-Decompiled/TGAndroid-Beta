package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class uu5 extends xdc {
    public final TextView c0;
    public final TextView d0;

    public uu5(Context context) {
        super(context, 6, 0, true);
        LinearLayout j = mk9.j(context, 1);
        TextView textView = new TextView(context);
        this.c0 = textView;
        te4.w(textView, brb.G6, null, 1, 16.0f);
        j.addView(textView, dve.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        asb.X(textView2, brb.z6, null);
        textView2.setTextSize(1, 13.0f);
        j.addView(textView2, dve.t(-2, -2, 5, 0, 1, 0, 0));
        addView(j, dve.d(-2, -2.0f, (nd6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
