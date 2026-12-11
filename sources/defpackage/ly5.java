package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ly5 extends ajc {
    public final TextView c0;
    public final TextView d0;

    public ly5(Context context) {
        super(context, 6, 0, true);
        LinearLayout j = gp9.j(context, 1);
        TextView textView = new TextView(context);
        this.c0 = textView;
        ah4.w(textView, jwb.G6, null, 1, 16.0f);
        j.addView(textView, b1f.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        hxb.X(textView2, jwb.z6, null);
        textView2.setTextSize(1, 13.0f);
        j.addView(textView2, b1f.t(-2, -2, 5, 0, 1, 0, 0));
        addView(j, b1f.d(-2, -2.0f, (jh6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
