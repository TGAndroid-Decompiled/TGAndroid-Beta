package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class kjb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public kjb(ayb aybVar, Context context, boolean z) {
        super(context);
        int i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        zu2.s(textView, eyb.d5, aybVar, 1, 20.0f);
        if (z) {
            i = 4;
        } else {
            i = 13;
        }
        addView(textView, j3f.t(-1, -2, 55, 27, 16, 27, i));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        gzb.X(textView2, eyb.k5, aybVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, j3f.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
