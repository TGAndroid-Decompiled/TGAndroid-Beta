package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class eeb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public eeb(vsb vsbVar, Context context, boolean z) {
        super(context);
        int i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        nf4.x(textView, zsb.j5, vsbVar, 1, 20.0f);
        if (z) {
            i = 4;
        } else {
            i = 13;
        }
        addView(textView, rxe.t(-1, -2, 55, 27, 16, 27, i));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        xtb.X(textView2, zsb.q5, vsbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, rxe.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
