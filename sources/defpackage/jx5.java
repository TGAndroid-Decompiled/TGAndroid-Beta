package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class jx5 extends ric {
    public final TextView c0;
    public final TextView d0;

    public jx5(Context context) {
        super(context, 6, 0, true);
        LinearLayout j = to9.j(context, 1);
        TextView textView = new TextView(context);
        this.c0 = textView;
        xg4.w(textView, svb.G6, null, 1, 16.0f);
        j.addView(textView, n0f.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        qwb.X(textView2, svb.z6, null);
        textView2.setTextSize(1, 13.0f);
        j.addView(textView2, n0f.t(-2, -2, 5, 0, 1, 0, 0));
        addView(j, n0f.d(-2, -2.0f, (fg6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
