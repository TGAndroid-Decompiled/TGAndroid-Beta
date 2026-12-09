package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ny5 extends kjc {
    public final TextView c0;
    public final TextView d0;

    public ny5(Context context) {
        super(context, 6, 0, true);
        LinearLayout j = op9.j(context, 1);
        TextView textView = new TextView(context);
        this.c0 = textView;
        bh4.w(textView, nwb.G6, null, 1, 16.0f);
        j.addView(textView, k1f.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        lxb.X(textView2, nwb.z6, null);
        textView2.setTextSize(1, 13.0f);
        j.addView(textView2, k1f.t(-2, -2, 5, 0, 1, 0, 0));
        addView(j, k1f.d(-2, -2.0f, (kh6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
