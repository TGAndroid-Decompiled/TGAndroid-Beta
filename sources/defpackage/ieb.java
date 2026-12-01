package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ieb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public ieb(atb atbVar, Context context, boolean z) {
        super(context);
        int i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        nf4.x(textView, etb.j5, atbVar, 1, 20.0f);
        if (z) {
            i = 4;
        } else {
            i = 13;
        }
        addView(textView, vxe.t(-1, -2, 55, 27, 16, 27, i));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        cub.X(textView2, etb.q5, atbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, vxe.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
