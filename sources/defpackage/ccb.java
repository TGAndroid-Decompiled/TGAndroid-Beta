package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ccb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public ccb(wue wueVar, Context context, boolean z) {
        super(context);
        int i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        of4.x(textView, ave.d5, wueVar, 1, 20.0f);
        if (z) {
            i = 4;
        } else {
            i = 13;
        }
        addView(textView, g2i.t(-1, -2, 55, 27, 16, 27, i));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        bwe.X(textView2, ave.k5, wueVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, g2i.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
