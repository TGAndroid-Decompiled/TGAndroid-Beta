package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class drb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public drb(f6c f6cVar, Context context, boolean z) {
        super(context);
        int i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        nk4.w(textView, j6c.d5, f6cVar, 1, 20.0f);
        if (z) {
            i = 4;
        } else {
            i = 13;
        }
        addView(textView, zdf.t(-1, -2, 55, 27, 16, 27, i));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        m7c.X(textView2, j6c.k5, f6cVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, zdf.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
