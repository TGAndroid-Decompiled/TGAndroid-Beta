package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ex5 extends kic {
    public final TextView c0;
    public final TextView d0;

    public ex5(Context context) {
        super(context, 6, 0, true);
        LinearLayout i = io9.i(context, 1);
        TextView textView = new TextView(context);
        this.c0 = textView;
        tg4.x(textView, lvb.G6, null, 1, 16.0f);
        i.addView(textView, j0f.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        jwb.X(textView2, lvb.z6, null);
        textView2.setTextSize(1, 13.0f);
        i.addView(textView2, j0f.t(-2, -2, 5, 0, 1, 0, 0));
        addView(i, j0f.d(-2, -2.0f, (ag6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
