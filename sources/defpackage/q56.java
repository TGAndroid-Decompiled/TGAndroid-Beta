package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class q56 extends jfe {
    public final TextView f0;
    public final TextView g0;

    public q56(Context context) {
        super(context, 6, 0, true);
        LinearLayout j = de9.j(context, 1);
        TextView textView = new TextView(context);
        this.f0 = textView;
        kl4.w(textView, ord.A6, null, 1, 16.0f);
        j.addView(textView, tzg.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.g0 = textView2;
        qsd.X(textView2, ord.t6, null);
        textView2.setTextSize(1, 13.0f);
        j.addView(textView2, tzg.t(-2, -2, 5, 0, 1, 0, 0));
        addView(j, tzg.d(-2, -2.0f, (qo6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
