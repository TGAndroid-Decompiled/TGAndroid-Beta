package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class tba extends LinearLayout {
    public final ppa a;
    public final TextView b;
    public final TextView c;

    public tba(Context context, trb trbVar) {
        super(context);
        setLayoutParams(new gb9(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = hl.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        ppa ppaVar = new ppa(context);
        this.a = ppaVar;
        addView(ppaVar, rwe.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, rwe.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = xrb.E8;
        vsb.X(textView, i2, trbVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        vsb.Y(textView2, vsb.g(i2, 102), trbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
