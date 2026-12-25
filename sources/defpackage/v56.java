package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class v56 extends vuc {
    public final TextView f0;
    public final TextView g0;

    public v56(Context context) {
        super(context, 6, 0, true);
        LinearLayout j = hd9.j(context, 1);
        TextView textView = new TextView(context);
        this.f0 = textView;
        pl4.w(textView, d7c.A6, null, 1, 16.0f);
        j.addView(textView, eff.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.g0 = textView2;
        f8c.X(textView2, d7c.t6, null);
        textView2.setTextSize(1, 13.0f);
        j.addView(textView2, eff.t(-2, -2, 5, 0, 1, 0, 0));
        addView(j, eff.d(-2, -2.0f, (uo6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
