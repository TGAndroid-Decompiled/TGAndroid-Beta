package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class mz5 extends elc {
    public final TextView c0;
    public final TextView d0;

    public mz5(Context context) {
        super(context, 6, 0, true);
        LinearLayout i = ss9.i(context, 1);
        TextView textView = new TextView(context);
        this.c0 = textView;
        zu2.s(textView, gyb.A6, null, 1, 16.0f);
        i.addView(textView, l3f.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        izb.X(textView2, gyb.t6, null);
        textView2.setTextSize(1, 13.0f);
        i.addView(textView2, l3f.t(-2, -2, 5, 0, 1, 0, 0));
        addView(i, l3f.d(-2, -2.0f, (ki6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
