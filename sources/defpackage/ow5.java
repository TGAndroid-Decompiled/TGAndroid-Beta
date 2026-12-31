package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ow5 extends whf {
    public final TextView f0;
    public final TextView g0;

    public ow5(Context context) {
        super(context, 6, 0, true);
        LinearLayout j = dd8.j(context, 1);
        TextView textView = new TextView(context);
        this.f0 = textView;
        of4.x(textView, ave.A6, null, 1, 16.0f);
        j.addView(textView, g2i.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.g0 = textView2;
        bwe.X(textView2, ave.t6, null);
        textView2.setTextSize(1, 13.0f);
        j.addView(textView2, g2i.t(-2, -2, 5, 0, 1, 0, 0));
        addView(j, g2i.d(-2, -2.0f, (rf6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
