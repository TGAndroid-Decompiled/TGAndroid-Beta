package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class fcb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public fcb(wqb wqbVar, Context context, boolean z) {
        super(context);
        int i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        te4.w(textView, brb.j5, wqbVar, 1, 20.0f);
        if (z) {
            i = 4;
        } else {
            i = 13;
        }
        addView(textView, dve.t(-1, -2, 55, 27, 16, 27, i));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        asb.X(textView2, brb.q5, wqbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, dve.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
