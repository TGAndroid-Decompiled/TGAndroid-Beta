package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class pgb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public pgb(hvb hvbVar, Context context, boolean z) {
        super(context);
        int i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        tg4.x(textView, lvb.j5, hvbVar, 1, 20.0f);
        if (z) {
            i = 4;
        } else {
            i = 13;
        }
        addView(textView, j0f.t(-1, -2, 55, 27, 16, 27, i));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        jwb.X(textView2, lvb.q5, hvbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, j0f.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
