package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class kz5 extends clc {
    public final TextView c0;
    public final TextView d0;

    public kz5(Context context) {
        super(context, 6, 0, true);
        LinearLayout i = qs9.i(context, 1);
        TextView textView = new TextView(context);
        this.c0 = textView;
        zu2.s(textView, eyb.A6, null, 1, 16.0f);
        i.addView(textView, j3f.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        gzb.X(textView2, eyb.t6, null);
        textView2.setTextSize(1, 13.0f);
        i.addView(textView2, j3f.t(-2, -2, 5, 0, 1, 0, 0));
        addView(i, j3f.d(-2, -2.0f, (ii6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
